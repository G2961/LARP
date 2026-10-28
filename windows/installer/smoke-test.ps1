param(
    [Parameter(Mandatory = $true)][string]$InstallerPath,
    [Parameter(Mandatory = $true)][string]$ExpectedVersion,
    [string]$ExpectedSignerThumbprint
)

$ErrorActionPreference = 'Stop'
if ($env:GITHUB_ACTIONS -ne 'true') { throw 'Installer smoke test is only allowed on GitHub Actions.' }
if (Get-Service LARP -ErrorAction SilentlyContinue) { throw 'Runner unexpectedly has a LARP service.' }
$installDirectory = Join-Path $env:RUNNER_TEMP 'LARP Installer Test'
$dataDirectory = Join-Path $env:ProgramData 'LARP'
$profileDirectory = Join-Path $env:APPDATA 'LARP'
New-Item -ItemType Directory -Force -Path $dataDirectory, $profileDirectory | Out-Null
$sentinel = Join-Path $dataDirectory 'installer-test.conf'
$profileSentinel = Join-Path $profileDirectory 'installer-test.json'
[IO.File]::WriteAllText($sentinel, '# synthetic data; no secrets')
[IO.File]::WriteAllText($profileSentinel, '{"synthetic":true}')
$uninstallKey = 'HKLM:\Software\Microsoft\Windows\CurrentVersion\Uninstall\{645FAEB1-C95A-426C-A716-EE69474034D4}_is1'

function AssertSignature([string]$Path) {
    if (-not $ExpectedSignerThumbprint) { return } # PR builds are unsigned and never published.
    $signature = Get-AuthenticodeSignature -LiteralPath $Path
    if ($signature.Status -ne 'Valid' -or $signature.SignerCertificate.Thumbprint -ne $ExpectedSignerThumbprint) {
        throw "Invalid signature or unexpected signer: $Path"
    }
    if (-not $signature.TimeStamperCertificate) { throw "Missing trusted timestamp: $Path" }
    & $env:LARP_SIGNTOOL verify /pa /v $Path
    if ($LASTEXITCODE -ne 0) { throw "SignTool verification failed: $Path" }
}

function AssertInstallation {
    $registration = Get-ItemProperty -LiteralPath $uninstallKey
    if ($registration.DisplayVersion -ne $ExpectedVersion) { throw 'Incorrect installed version.' }
    if ($registration.InstallLocation.TrimEnd('\') -ne $installDirectory) { throw 'Incorrect installation directory.' }
    if (Test-Path -LiteralPath (Join-Path $installDirectory 'unins001.exe')) { throw 'Reinstall created a second installation.' }
    $launcherConfig = Get-Content -LiteralPath (Join-Path $installDirectory 'app\LARP.cfg') -Raw
    if (-not $launcherConfig.Contains("-Dlarp.version=$ExpectedVersion")) { throw 'Launcher does not expose the release version.' }
    AssertSignature (Join-Path $installDirectory 'unins000.exe')
}

function InvokeInstaller([string]$Path, [string]$Arguments) {
    $process = Start-Process -FilePath $Path -ArgumentList $Arguments -Wait -PassThru
    if ($process.ExitCode -ne 0) { throw "Installer exited with code $($process.ExitCode)" }
}

AssertSignature (Resolve-Path $InstallerPath).Path
if ($ExpectedSignerThumbprint) {
    # Verify that modifying the signed payload is detected; never execute this copy.
    $tamperedPath = Join-Path $env:RUNNER_TEMP 'larp-tampered-setup.exe'
    Copy-Item -LiteralPath $InstallerPath -Destination $tamperedPath
    $stream = [IO.File]::Open($tamperedPath, [IO.FileMode]::Open, [IO.FileAccess]::ReadWrite)
    try {
        $stream.Position = [long]($stream.Length / 2)
        $byte = $stream.ReadByte()
        $stream.Position -= 1
        $stream.WriteByte($byte -bxor 1)
    } finally { $stream.Dispose() }
    if ((Get-AuthenticodeSignature -LiteralPath $tamperedPath).Status -ne 'HashMismatch') {
        throw 'Signature verification did not detect installer payload tampering.'
    }
    Remove-Item -LiteralPath $tamperedPath
    Write-Output 'Installer signature, expected publisher, timestamp and tamper detection OK (runner-only trust).'
}
InvokeInstaller (Resolve-Path $InstallerPath).Path "/VERYSILENT /SUPPRESSMSGBOXES /NORESTART /DIR=`"$installDirectory`" /LOG=`"$env:RUNNER_TEMP\larp-install.log`""
foreach ($file in @('LARP.exe', 'runtime\bin\server\jvm.dll', 'tunnel\larp-helper.exe', 'tunnel\tunnel.dll', 'tunnel\wintun.dll', 'unins000.exe')) {
    if (-not (Test-Path -LiteralPath (Join-Path $installDirectory $file))) { throw "Missing installed file: $file" }
}
Write-Output 'Installer contains the launcher, bundled Java, helper and both tunnel DLLs.'
AssertInstallation

# Same AppId must update the existing installation, not install a second copy.
InvokeInstaller (Resolve-Path $InstallerPath).Path "/VERYSILENT /SUPPRESSMSGBOXES /NORESTART /DIR=`"$installDirectory`""
AssertInstallation
InvokeInstaller (Join-Path $installDirectory 'unins000.exe') "/VERYSILENT /SUPPRESSMSGBOXES /NORESTART /LOG=`"$env:RUNNER_TEMP\larp-uninstall.log`""
if (Test-Path -LiteralPath (Join-Path $installDirectory 'LARP.exe')) { throw 'Uninstaller left the launcher behind.' }
if (Test-Path -LiteralPath $uninstallKey) { throw 'Uninstaller left its registration behind.' }
if ([IO.File]::ReadAllText($sentinel) -ne '# synthetic data; no secrets') { throw 'Uninstaller modified user data.' }
if ([IO.File]::ReadAllText($profileSentinel) -ne '{"synthetic":true}') { throw 'Uninstaller modified user profiles.' }
if (Get-Service LARP -ErrorAction SilentlyContinue) { throw 'Installer unexpectedly created a VPN service.' }
Write-Output 'Install, reinstall and uninstall OK; user data preserved; no VPN was started.'
