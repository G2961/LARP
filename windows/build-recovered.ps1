param([string]$PackageDirectory = (Join-Path $PSScriptRoot 'build\LARP-recovered'))
$ErrorActionPreference = 'Stop'
$sha = '6bfc935a8ead8d73ff5b54c49de85e293a7798aa'
$zipHash = '3159ac9a10f1cb2c682f2d367931a5df18315af18eb46b29e20f98cdf1efc406'
$binaryHashes = @{
    'larp-helper.exe' = '6b4c43a385011b7690ecb77c8d2bc9acaa696b3430c64af8e265ce7abadd32d0'
    'tunnel.dll' = '94284f2b1718a2081fbbe4aec15f026a7e0ade69463fa76b7bb687effc0cdc56'
    'wintun.dll' = 'e5da8447dc2c320edc0fc52fa01885c103de8c118481f683643cacc3220dafce'
}
function Get-ZipEntryHash($Entry) {
    $stream = $Entry.Open()
    $algorithm = [Security.Cryptography.SHA256]::Create()
    try { return [BitConverter]::ToString($algorithm.ComputeHash($stream)).Replace('-', '') }
    finally { $stream.Dispose(); $algorithm.Dispose() }
}
if (Test-Path -LiteralPath $PackageDirectory) { throw "Choose a new output folder; refusing to overwrite $PackageDirectory" }
$cache = Join-Path $PSScriptRoot 'build\release-6bfc935'
$zip = Join-Path $cache 'LARP-windows.zip'
New-Item -ItemType Directory -Force -Path $cache | Out-Null
if (-not (Test-Path -LiteralPath $zip)) {
    gh release download v1.0 --repo G2961/LARP --pattern LARP-windows.zip --dir $cache
    if ($LASTEXITCODE -ne 0) { throw 'Could not download the known-good release' }
}
if ((Get-FileHash -LiteralPath $zip).Hash.ToLowerInvariant() -ne $zipHash) {
    throw 'Release archive has changed: re-verify Actions commit and hashes before updating the baseline'
}
$extracted = Join-Path $cache 'extracted'
if (-not (Test-Path -LiteralPath (Join-Path $extracted 'LARP\LARP.exe'))) {
    Expand-Archive -LiteralPath $zip -DestinationPath $extracted
}
$release = Join-Path $extracted 'LARP'
foreach ($name in $binaryHashes.Keys) {
    $path = Join-Path $release "tunnel\$name"
    if ((Get-FileHash -LiteralPath $path).Hash.ToLowerInvariant() -ne $binaryHashes[$name]) {
        throw "Known-good binary mismatch: $name"
    }
}
Push-Location $PSScriptRoot
try {
    # Rebuild only the application JAR. Keep release launcher, JRE, libraries,
    # helper and both DLLs exactly as shipped by the verified Actions run.
    & .\gradlew.bat :app:test :app:jar --console=plain
    if ($LASTEXITCODE -ne 0) { throw 'Application tests/build failed' }
    Copy-Item -LiteralPath $release -Destination $PackageDirectory -Recurse
    $appName = 'app-recovered-6bfc935.jar'
    Copy-Item -LiteralPath (Join-Path $PSScriptRoot 'app\build\libs\app-1.0.jar') -Destination (Join-Path $PackageDirectory "app\$appName")
    Add-Type -AssemblyName System.IO.Compression.FileSystem
    $originalJar = Get-ChildItem (Join-Path $release 'app') -Filter 'app-1.0-*.jar' | Select-Object -First 1
    $reference = [IO.Compression.ZipFile]::OpenRead($originalJar.FullName)
    $rebuilt = [IO.Compression.ZipFile]::OpenRead((Join-Path $PackageDirectory "app\$appName"))
    try {
        # Config/transport, including the restored release endpoint ordering,
        # must remain byte-for-byte identical to the verified release.
        $protected = '^ru/larp/desktop/(ProfileStore|WarpRegistrar|WarpEndpoints|WarpDns|TunnelCommandQueue)(\$|\.class$)'
        $entries = @($reference.Entries | Where-Object { $_.FullName -match $protected })
        if ($entries.Count -ne 20) { throw 'Unexpected config/transport class set in reference release' }
        foreach ($entry in $entries) {
            $current = $rebuilt.GetEntry($entry.FullName)
            if (-not $current -or (Get-ZipEntryHash $current) -ne (Get-ZipEntryHash $entry)) {
                throw "Rebuilt config/transport bytecode differs from the working release: $($entry.FullName)"
            }
        }
    } finally { $reference.Dispose(); $rebuilt.Dispose() }
    $cfgPath = Join-Path $PackageDirectory 'app\LARP.cfg'
    $cfg = [IO.File]::ReadAllText($cfgPath)
    $old = ($cfg -split "`r?`n" | Where-Object { $_ -match '^app\.classpath=\$APPDIR\\app-1\.0-[a-f0-9]+\.jar$' } | Select-Object -First 1)
    if (-not $old) { throw 'Unexpected release launcher configuration' }
    $replacement = 'app.classpath=$APPDIR\' + $appName
    [IO.File]::WriteAllText($cfgPath, $cfg.Replace($old, $replacement), [Text.UTF8Encoding]::new($false))
    Copy-Item -LiteralPath (Join-Path $PSScriptRoot 'diagnose-network.ps1') -Destination $PackageDirectory
    $info = @("Config/transport baseline: $sha", 'Actions: https://github.com/G2961/LARP/actions/runs/40818800812',
        'Startup: native SCM/UAPI, same-session handshake retry; payload-only statistics; HTTP data-proof watchdog and endpoint memory only after payload flows.',
        'Process ownership: global Win32 single-instance mutex across package paths; repeated launch activates the existing window without starting another watchdog.',
        '20 protected config/transport class files, including WarpEndpoints, are byte-for-byte identical to the reference release JAR.',
        'Launcher, runtime, dependencies and tunnel binaries are copied from the verified release ZIP.')
    foreach ($name in $binaryHashes.Keys) { $info += "$name SHA256=$($binaryHashes[$name])" }
    $info += "Application JAR SHA256=$((Get-FileHash (Join-Path $PackageDirectory "app\$appName")).Hash.ToLowerInvariant())"
    [IO.File]::WriteAllLines((Join-Path $PackageDirectory 'BUILD-INFO.txt'), $info, [Text.UTF8Encoding]::new($false))
} finally { Pop-Location }
Write-Output "Ready: $PackageDirectory\LARP.exe"
