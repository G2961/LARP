param(
    [Parameter(Mandatory = $true)]
    [string]$SourceDirectory
)

$ErrorActionPreference = 'Stop'
$sourcePath = Join-Path $SourceDirectory 'addressconfig.go'
$source = [IO.File]::ReadAllText($sourcePath).Replace("`r`n", "`n")

# Only patch the end of configureInterface in the pinned embeddable upstream.
# Refuse unexpected source instead of silently shipping a DLL without DNS.
$before = @'
	return ipif.Set()
}

func enableFirewall(conf *conf.Config, tun *tun.NativeTun) error {
'@
$after = @'
	return applyInterfaceAndDNS(family, conf.Interface.DNS, conf.Interface.DNSSearch, ipif.Set, luid.SetDNS)
}

func enableFirewall(conf *conf.Config, tun *tun.NativeTun) error {
'@
$before = $before.Replace("`r`n", "`n")
$after = $after.Replace("`r`n", "`n")
if ([regex]::Matches($source, [regex]::Escape($before)).Count -ne 1) {
    throw 'Unexpected AmneziaWG addressconfig.go: DNS patch needs review'
}
foreach ($name in @('larp_dns.go', 'larp_dns_test.go')) {
    if (Test-Path -LiteralPath (Join-Path $SourceDirectory $name)) {
        throw "Refusing to overwrite existing upstream file: $name"
    }
}

[IO.File]::WriteAllText($sourcePath, $source.Replace($before, $after), [Text.UTF8Encoding]::new($false))
Copy-Item -LiteralPath (Join-Path $PSScriptRoot 'larp_dns.go') -Destination $SourceDirectory
Copy-Item -LiteralPath (Join-Path $PSScriptRoot 'larp_dns_test.go') -Destination $SourceDirectory
Write-Output 'Restored DNS application in embeddable configureInterface (firewall and routes unchanged).'
