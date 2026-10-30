param(
    [string]$PackageExe = (Join-Path $PSScriptRoot 'build\LARP-single-instance\LARP.exe'),
    [string]$AlternatePackageExe
)
$ErrorActionPreference = 'Stop'
$PackageExe = (Resolve-Path -LiteralPath $PackageExe).Path
if (Get-Process -Name LARP -ErrorAction SilentlyContinue) { throw 'Close existing LARP clients through their tray Exit command first' }
$portalName = 'AmneziaWGTunnel$g2961-vpn'
$portalBefore = Get-CimInstance Win32_Service -Filter "Name='$portalName'"
$larpBefore = Get-CimInstance Win32_Service -Filter "Name='LARP'"
if ($larpBefore -and $larpBefore.State -ne 'Stopped') { throw 'This GUI-only test requires LARP service already stopped; it never stops a VPN' }

Add-Type @'
using System;
using System.Collections.Generic;
using System.Runtime.InteropServices;
using System.Text;
public static class LarpInstanceSmokeNative {
    public delegate bool EnumProc(IntPtr h, IntPtr p);
    [DllImport("user32.dll")] public static extern bool EnumWindows(EnumProc callback, IntPtr p);
    [DllImport("user32.dll")] public static extern uint GetWindowThreadProcessId(IntPtr h, out uint pid);
    [DllImport("user32.dll", CharSet=CharSet.Unicode)] public static extern int GetWindowText(IntPtr h, StringBuilder text, int count);
    [DllImport("user32.dll", CharSet=CharSet.Unicode)] public static extern int GetClassName(IntPtr h, StringBuilder text, int count);
    [DllImport("user32.dll")] public static extern bool IsWindow(IntPtr h);
    [DllImport("user32.dll")] public static extern bool IsWindowVisible(IntPtr h);
    [DllImport("user32.dll")] public static extern bool IsIconic(IntPtr h);
    [DllImport("user32.dll")] public static extern bool IsZoomed(IntPtr h);
    [DllImport("user32.dll")] public static extern bool ShowWindow(IntPtr h, int command);
    [DllImport("user32.dll")] public static extern IntPtr GetForegroundWindow();
    [DllImport("user32.dll")] public static extern bool PostMessage(IntPtr h, uint message, IntPtr w, IntPtr l);
    [DllImport("user32.dll")] public static extern IntPtr SendMessage(IntPtr h, uint message, IntPtr w, IntPtr l);
    [DllImport("user32.dll")] public static extern int GetMenuItemCount(IntPtr menu);
    [DllImport("user32.dll", CharSet=CharSet.Unicode)] public static extern int GetMenuString(IntPtr menu, uint item, StringBuilder text, int count, uint flags);
    [StructLayout(LayoutKind.Sequential)] public struct Rect { public int left, top, right, bottom; }
    [StructLayout(LayoutKind.Sequential)] public struct Point { public int x, y; }
    [DllImport("user32.dll")] public static extern bool GetMenuItemRect(IntPtr h, IntPtr menu, uint item, out Rect rect);
    [DllImport("user32.dll")] public static extern bool GetCursorPos(out Point point);
    [DllImport("user32.dll")] public static extern bool SetCursorPos(int x, int y);
    [DllImport("user32.dll")] public static extern void mouse_event(uint flags, uint x, uint y, uint data, UIntPtr extra);
    public static IntPtr[] Windows(uint pid) {
        var result = new List<IntPtr>();
        EnumWindows((h,p) => { uint owner; GetWindowThreadProcessId(h, out owner); if (owner == pid) result.Add(h); return true; }, IntPtr.Zero);
        return result.ToArray();
    }
    public static string Title(IntPtr h) { var text = new StringBuilder(256); GetWindowText(h,text,text.Capacity); return text.ToString(); }
    public static string Class(IntPtr h) { var text = new StringBuilder(256); GetClassName(h,text,text.Capacity); return text.ToString(); }
    public static string MenuText(IntPtr menu, uint item) { var text = new StringBuilder(256); GetMenuString(menu,item,text,text.Capacity,0x400); return text.ToString(); }
    public static uint Owner(IntPtr h) { uint pid; GetWindowThreadProcessId(h, out pid); return pid; }
}
'@

function Wait-Condition([scriptblock]$Condition, [string]$Failure, [int]$TimeoutMs = 15000) {
    $clock = [Diagnostics.Stopwatch]::StartNew()
    do {
        if (& $Condition) { return }
        Start-Sleep -Milliseconds 100
    } while ($clock.ElapsedMilliseconds -lt $TimeoutMs)
    throw $Failure
}
function File-Fingerprint([string]$Path) {
    if (Test-Path -LiteralPath $Path -PathType Leaf) { return (Get-FileHash -LiteralPath $Path).Hash }
    return 'missing'
}

$scratch = 'C:\Temp\opencode\larp-instance-smoke-' + [Guid]::NewGuid().ToString('N')
New-Item -ItemType Directory -Path "$scratch\owner\LARP" | Out-Null
[IO.File]::WriteAllText("$scratch\owner\LARP\profiles.json", '[{"id":"smoke","name":"Smoke","source":"imported","text":"[Interface]\n[Peer]\nEndpoint = 192.0.2.1:500"}]')
[IO.File]::WriteAllText("$scratch\owner\LARP\state.properties", "active_id=smoke`n")
if (-not $AlternatePackageExe) {
    $alternateRoot = Join-Path $scratch 'alternate-package'
    Copy-Item -LiteralPath (Split-Path $PackageExe -Parent) -Destination $alternateRoot -Recurse
    $AlternatePackageExe = Join-Path $alternateRoot 'LARP.exe'
}
$AlternatePackageExe = (Resolve-Path -LiteralPath $AlternatePackageExe).Path
$watchedFiles = @{}
foreach ($path in @("$env:APPDATA\LARP\profiles.json", "$env:APPDATA\LARP\state.properties", "$env:ProgramData\LARP\larp.conf")) {
    $watchedFiles[$path] = File-Fingerprint $path
}
$launchers = New-Object 'System.Collections.Generic.List[object]'
$clients = New-Object 'System.Collections.Generic.List[object]'
$captures = New-Object 'System.Collections.Generic.List[object]'

function Start-Owned([string]$Exe, [string]$DataDirectory, [string]$Label) {
    New-Item -ItemType Directory -Force -Path $DataDirectory | Out-Null
    # Process.Start retains the native process handle. Windows PowerShell's
    # Start-Process -PassThru can lose ExitCode for a quickly exiting launcher.
    $info = New-Object System.Diagnostics.ProcessStartInfo
    $info.FileName = $Exe
    $info.WorkingDirectory = Split-Path $Exe -Parent
    $info.UseShellExecute = $false
    $info.RedirectStandardOutput = $true
    $info.RedirectStandardError = $true
    $info.EnvironmentVariables['APPDATA'] = $DataDirectory
    $process = New-Object System.Diagnostics.Process
    $process.StartInfo = $info
    if (-not $process.Start()) { $process.Dispose(); throw "Could not start $Label" }
    $launchers.Add($process)
    $captures.Add([pscustomobject]@{
        Process = $process
        Label = $Label
        Stdout = $process.StandardOutput.ReadToEndAsync()
        Stderr = $process.StandardError.ReadToEndAsync()
    })
    return $process
}
function Wait-Client($Launcher) {
    $clock = [Diagnostics.Stopwatch]::StartNew()
    do {
        if ($Launcher.HasExited) { throw "Launcher exited before its window was ready: PID $($Launcher.Id), exit $($Launcher.ExitCode)" }
        $child = Get-CimInstance Win32_Process -Filter "ParentProcessId=$($Launcher.Id) AND Name='LARP.exe'" | Select-Object -First 1
        $appPid = if ($child) { $child.ProcessId } else { $Launcher.Id }
        $main = [IntPtr]::Zero
        $tray = [IntPtr]::Zero
        foreach ($window in [LarpInstanceSmokeNative]::Windows($appPid)) {
            if ([LarpInstanceSmokeNative]::Title($window) -eq 'LARP') { $main = $window }
            if ([LarpInstanceSmokeNative]::Class($window).StartsWith('LarpTrayWnd_')) { $tray = $window }
        }
        if ($main -ne [IntPtr]::Zero -and $tray -ne [IntPtr]::Zero) {
            $client = [pscustomobject]@{ Launcher = $Launcher; AppProcess = (Get-Process -Id $appPid); Main = $main; Tray = $tray }
            $clients.Add($client)
            return $client
        }
        Start-Sleep -Milliseconds 100
    } while ($clock.ElapsedMilliseconds -lt 15000)
    throw 'Main/tray window did not become ready'
}
function Open-TrayMenu($Client) {
    [LarpInstanceSmokeNative]::PostMessage($Client.Tray, 0x8001, [IntPtr]::Zero, [IntPtr]0x1007B) | Out-Null
    $clock = [Diagnostics.Stopwatch]::StartNew()
    do {
        $popup = [LarpInstanceSmokeNative]::Windows($Client.AppProcess.Id) | Where-Object { [LarpInstanceSmokeNative]::Class($_) -eq '#32768' } | Select-Object -First 1
        if ($popup) { return $popup }
        Start-Sleep -Milliseconds 100
    } while ($clock.ElapsedMilliseconds -lt 5000)
    throw 'Native tray menu missing'
}
function Post-Key([IntPtr]$Window, [int]$Key) {
    [LarpInstanceSmokeNative]::PostMessage($Window, 0x100, [IntPtr]$Key, [IntPtr]::Zero) | Out-Null
    [LarpInstanceSmokeNative]::PostMessage($Window, 0x101, [IntPtr]$Key, [IntPtr]::Zero) | Out-Null
}
function Exit-Client($Client) {
    $popup = Open-TrayMenu $Client
    $menu = [LarpInstanceSmokeNative]::SendMessage($popup, 0x1E1, [IntPtr]::Zero, [IntPtr]::Zero)
    $rect = New-Object LarpInstanceSmokeNative+Rect
    $last = [LarpInstanceSmokeNative]::GetMenuItemCount($menu) - 1
    if (-not [LarpInstanceSmokeNative]::GetMenuItemRect([IntPtr]::Zero, $menu, $last, [ref]$rect)) { throw 'Cannot locate the tray Exit item' }
    $cursor = New-Object LarpInstanceSmokeNative+Point
    [LarpInstanceSmokeNative]::GetCursorPos([ref]$cursor) | Out-Null
    try {
        if (-not [LarpInstanceSmokeNative]::IsWindow($popup) -or [LarpInstanceSmokeNative]::Owner([LarpInstanceSmokeNative]::GetForegroundWindow()) -ne $Client.AppProcess.Id) { throw 'Tray menu lost focus; refusing to click another application' }
        [LarpInstanceSmokeNative]::SetCursorPos([int](($rect.left + $rect.right) / 2), [int](($rect.top + $rect.bottom) / 2)) | Out-Null
        [LarpInstanceSmokeNative]::mouse_event(2, 0, 0, 0, [UIntPtr]::Zero)
        [LarpInstanceSmokeNative]::mouse_event(4, 0, 0, 0, [UIntPtr]::Zero)
        Start-Sleep -Milliseconds 200
    } finally { [LarpInstanceSmokeNative]::SetCursorPos($cursor.x, $cursor.y) | Out-Null }
    if (-not $Client.Launcher.WaitForExit(10000)) { throw 'Tray Exit did not terminate the application' }
    if ($Client.Launcher.ExitCode -ne 0) { throw "Tray Exit returned $($Client.Launcher.ExitCode)" }
}
function Stop-Owned($Process) {
    if (-not $Process.HasExited) {
        Stop-Process -InputObject $Process -Force
        if (-not $Process.WaitForExit(10000)) { throw "Owned test process PID $($Process.Id) did not exit" }
    }
}
function Assert-OneOwner($Client) {
    if ($Client.Launcher.HasExited -or $Client.AppProcess.HasExited) { throw 'Original owner was replaced or terminated' }
    $allowed = @($Client.Launcher.Id, $Client.AppProcess.Id)
    $unexpected = @(Get-CimInstance Win32_Process -Filter "Name='LARP.exe'" | Where-Object { $_.ProcessId -notin $allowed })
    if ($unexpected.Count) { throw "Extra LARP GUI processes: $($unexpected.ProcessId -join ', ')" }
    $windows = [LarpInstanceSmokeNative]::Windows($Client.AppProcess.Id)
    if (@($windows | Where-Object { [LarpInstanceSmokeNative]::Title($_) -eq 'LARP' }).Count -ne 1) { throw 'Expected one main window' }
    if (@($windows | Where-Object { [LarpInstanceSmokeNative]::Class($_).StartsWith('LarpTrayWnd_') }).Count -ne 1) { throw 'Expected one tray owner' }
}
function Invoke-Duplicate([string]$Exe, [string]$Label, $Owner) {
    $data = Join-Path $scratch $Label
    $duplicate = Start-Owned $Exe $data $Label
    if (-not $duplicate.WaitForExit(10000)) { throw "Duplicate $Label did not exit" }
    if ($duplicate.ExitCode -ne 0) { throw "Duplicate $Label exited with $($duplicate.ExitCode)" }
    if (Test-Path -LiteralPath "$data\LARP") { throw 'Duplicate initialized/touched the profile store before the guard' }
    Wait-Condition { [LarpInstanceSmokeNative]::IsWindowVisible($Owner.Main) -and -not [LarpInstanceSmokeNative]::IsIconic($Owner.Main) -and [LarpInstanceSmokeNative]::IsZoomed($Owner.Main) } 'Repeated launch did not restore the existing maximized window'
    Assert-OneOwner $Owner
}

try {
    $first = Wait-Client (Start-Owned $PackageExe "$scratch\owner" 'owner')
    $popup = Open-TrayMenu $first
    $menu = [LarpInstanceSmokeNative]::SendMessage($popup, 0x1E1, [IntPtr]::Zero, [IntPtr]::Zero)
    $items = @(for ($i = 0; $i -lt [LarpInstanceSmokeNative]::GetMenuItemCount($menu); $i++) { [LarpInstanceSmokeNative]::MenuText($menu, $i) })
    if (@($items | Where-Object { $_ }).Count -ne 3) { throw 'Expected Open, Toggle and Exit tray commands' }
    Post-Key $popup 0x1B
    Wait-Condition { -not [LarpInstanceSmokeNative]::IsWindow($popup) } 'Tray menu did not dismiss'
    Write-Output 'PASS: one main window, one native tray owner, three tray commands'

    [LarpInstanceSmokeNative]::PostMessage($first.Main, 0x10, [IntPtr]::Zero, [IntPtr]::Zero) | Out-Null
    Wait-Condition { -not [LarpInstanceSmokeNative]::IsWindowVisible($first.Main) } 'Close did not hide the window in the tray'
    Invoke-Duplicate $AlternatePackageExe 'different-folder' $first
    Write-Output 'PASS: launch from another package/profile folder restores the same hidden window; duplicate exits before profile initialization'

    [LarpInstanceSmokeNative]::ShowWindow($first.Main, 6) | Out-Null
    Wait-Condition { [LarpInstanceSmokeNative]::IsIconic($first.Main) } 'Window did not minimize'
    Invoke-Duplicate $PackageExe 'minimized-duplicate' $first
    Write-Output 'PASS: repeated launch restores the same minimized window without a second controller'

    $burst = @(for ($i = 0; $i -lt 4; $i++) { Start-Owned $AlternatePackageExe "$scratch\burst-$i" "burst-$i" })
    foreach ($duplicate in $burst) {
        if (-not $duplicate.WaitForExit(10000) -or $duplicate.ExitCode -ne 0) { throw 'A burst duplicate failed to exit cleanly' }
    }
    for ($i = 0; $i -lt 4; $i++) {
        if (Test-Path -LiteralPath "$scratch\burst-$i\LARP") { throw 'A burst duplicate initialized its profile store' }
    }
    Assert-OneOwner $first
    Write-Output 'PASS: four simultaneous duplicate launches leave only the original controller/tray'

    Exit-Client $first
    $relaunch = Wait-Client (Start-Owned $PackageExe "$scratch\owner" 'relaunch')
    Assert-OneOwner $relaunch
    Write-Output 'PASS: tray Exit releases ownership and permits a clean relaunch'
    Stop-Owned $relaunch.AppProcess
    Stop-Owned $relaunch.Launcher
    $afterCrash = Wait-Client (Start-Owned $AlternatePackageExe "$scratch\owner" 'after-crash')
    Assert-OneOwner $afterCrash
    Exit-Client $afterCrash
    Write-Output 'PASS: process termination releases the mutex; relaunch from another folder works'
} finally {
    # Only processes created by this test; never a helper, SCM service or other VPN.
    foreach ($client in $clients) { Stop-Owned $client.AppProcess }
    foreach ($launcher in $launchers) {
        $children = @(Get-CimInstance Win32_Process -Filter "ParentProcessId=$($launcher.Id) AND Name='LARP.exe'")
        foreach ($child in $children) {
            $process = Get-Process -Id $child.ProcessId -ErrorAction SilentlyContinue
            if ($process) { Stop-Owned $process }
        }
        Stop-Owned $launcher
    }
    foreach ($capture in $captures) {
        if (-not $capture.Stdout.Wait(5000) -or -not $capture.Stderr.Wait(5000)) { throw "Test process streams did not close: $($capture.Label)" }
        [IO.File]::WriteAllText("$scratch\$($capture.Label).stdout.log", $capture.Stdout.GetAwaiter().GetResult())
        [IO.File]::WriteAllText("$scratch\$($capture.Label).stderr.log", $capture.Stderr.GetAwaiter().GetResult())
        $capture.Process.Dispose()
    }
    $portalAfter = Get-CimInstance Win32_Service -Filter "Name='$portalName'"
    $larpAfter = Get-CimInstance Win32_Service -Filter "Name='LARP'"
    if ($portalBefore.State -ne $portalAfter.State -or $portalBefore.ProcessId -ne $portalAfter.ProcessId) { throw 'Portal WG state/process changed during the GUI-only smoke test' }
    if ($larpBefore.State -ne $larpAfter.State -or $larpBefore.ProcessId -ne $larpAfter.ProcessId) { throw 'LARP service state/process changed during the GUI-only smoke test' }
    foreach ($path in $watchedFiles.Keys) {
        if ((File-Fingerprint $path) -ne $watchedFiles[$path]) { throw "User configuration changed: $path" }
    }
    Write-Output 'PASS: Portal WG PID/state, LARP service and user configuration unchanged; test GUIs closed'
    Write-Output "Smoke artifacts: $scratch"
}
