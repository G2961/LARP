$ErrorActionPreference = 'Stop'
if ($env:GITHUB_ACTIONS -ne 'true' -or -not $env:RUNNER_TEMP) {
    throw 'Test certificate import is only allowed on a GitHub Actions runner.'
}
if (-not $env:SIGNING_BUNDLE) { throw 'Missing WINDOWS_TEST_SIGNING_BUNDLE Actions secret.' }

$bundle = $env:SIGNING_BUNDLE | ConvertFrom-Json
Write-Output "::add-mask::$($bundle.password)"
Write-Output "::add-mask::$($bundle.pfx)"
Remove-Item Env:\SIGNING_BUNDLE
$pfxPath = Join-Path $env:RUNNER_TEMP 'larp-test-signing.pfx'
try {
    [IO.File]::WriteAllBytes($pfxPath, [Convert]::FromBase64String($bundle.pfx))
    $password = ConvertTo-SecureString $bundle.password -AsPlainText -Force
    Write-Output 'Importing the test signing key into the disposable runner.'
    $cert = Import-PfxCertificate -FilePath $pfxPath -CertStoreLocation Cert:\CurrentUser\My -Password $password
} finally {
    if (Test-Path -LiteralPath $pfxPath) { Remove-Item -LiteralPath $pfxPath -Force }
}
if ($cert.Subject -ne 'CN=LARP Test Publisher' -or $cert.Issuer -ne $cert.Subject) {
    throw 'Unexpected certificate: only the self-signed LARP test identity is allowed here.'
}
if ($cert.NotAfter -le (Get-Date)) { throw 'The LARP test certificate has expired.' }
$sha256 = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($cert.RawData)).ToLowerInvariant()
if ($sha256 -ne $bundle.certificateSha256) { throw 'Test certificate fingerprint mismatch.' }
"LARP_SIGNING_THUMBPRINT=$($cert.Thumbprint)" | Out-File -FilePath $env:GITHUB_ENV -Encoding utf8 -Append

New-Item -ItemType Directory -Force -Path windows\dist | Out-Null
$publicPath = Join-Path (Resolve-Path windows\dist).Path 'LARP-test-signing.cer'
Export-Certificate -Cert $cert -FilePath $publicPath | Out-Null
# Trust is installed ONLY in the disposable runner to verify cryptographic integrity.
# Neither Setup nor any script installs this trust on users' computers.
# CurrentUser\Root may display a modal Windows trust dialog and hang CI.
# LocalMachine stores on the elevated disposable runner avoid that prompt.
foreach ($store in @('Root', 'TrustedPublisher')) {
    Write-Output "Adding runner-only test trust: $store"
    & "$env:SystemRoot\System32\certutil.exe" -addstore -f $store $publicPath
    if ($LASTEXITCODE -ne 0) { throw "Could not add runner-only test trust: $store" }
}

$sdkBin = Join-Path ${env:ProgramFiles(x86)} 'Windows Kits\10\bin'
Write-Output 'Locating the Windows SDK signing tool.'
$signtool = Get-ChildItem -Path $sdkBin -Filter signtool.exe -Recurse |
    Where-Object { $_.Directory.Name -eq 'x64' } |
    Sort-Object FullName -Descending | Select-Object -First 1
if (-not $signtool) { throw 'Windows SDK signtool.exe not found.' }
"LARP_SIGNTOOL=$($signtool.FullName)" | Out-File -FilePath $env:GITHUB_ENV -Encoding utf8 -Append
Write-Output "Self-signed test publisher prepared. Certificate SHA-256: $sha256"
