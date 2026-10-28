param(
    [ValidateSet('Stop', 'Remove')]
    [string]$Action = 'Stop'
)

$ErrorActionPreference = 'Stop'
try {
    $service = Get-CimInstance Win32_Service -Filter "Name='LARP'"
    if (-not $service) { exit 0 }

    # Never stop/delete an unrelated service that happens to use the same name.
    $binDirectory = Join-Path $env:ProgramData 'LARP\bin'
    $helper = Join-Path $binDirectory 'larp-helper.exe'
    $pattern = '^"?' + [regex]::Escape($helper) + '"?(?:\s|$)'
    if ($service.PathName -notmatch $pattern) {
        throw 'The LARP service does not belong to this application. No changes made.'
    }

    $process = if ($service.ProcessId) {
        Get-Process -Id $service.ProcessId -ErrorAction SilentlyContinue
    } else { $null }
    if ($process) { $null = $process.Handle }
    $controller = Get-Service LARP
    if ($controller.Status -ne 'Stopped') {
        Stop-Service LARP -ErrorAction Stop
        $controller.WaitForStatus([ServiceProcess.ServiceControllerStatus]::Stopped, [TimeSpan]::FromSeconds(45))
    }
    if ($process -and -not $process.HasExited -and -not $process.WaitForExit(15000)) {
        throw 'The LARP service process has not exited. Please close LARP and try again.'
    }

    if ($Action -eq 'Remove') {
        & "$env:SystemRoot\System32\sc.exe" delete LARP
        if ($LASTEXITCODE -ne 0) { throw 'Could not remove the LARP service.' }
        # Only the three service binaries are ours. Preserve configs, profiles and logs.
        foreach ($name in @('larp-helper.exe', 'tunnel.dll', 'wintun.dll')) {
            $path = Join-Path $binDirectory $name
            if (Test-Path -LiteralPath $path) { Remove-Item -LiteralPath $path -Force }
        }
    }
    exit 0
} catch {
    Write-Error $_ -ErrorAction Continue
    exit 1
}
