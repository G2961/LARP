param([string]$OutputPath = "$env:USERPROFILE\Desktop\LARP-network.txt")
# Read-only diagnostics. Never dump profiles, private keys or change adapters.
$ErrorActionPreference = 'Continue'
Start-Transcript -Path $OutputPath -Force | Out-Null
try {
    Get-Date
    Get-Service LARP -ErrorAction SilentlyContinue | Format-Table Status, Name
    Get-NetIPInterface | Sort-Object InterfaceMetric | Format-Table InterfaceAlias, InterfaceIndex, AddressFamily, ConnectionState, NlMtu, InterfaceMetric
    Get-DnsClientServerAddress | Format-Table InterfaceAlias, AddressFamily, ServerAddresses -AutoSize
    Get-DnsClientNrptPolicy -Effective | Format-List
    Get-NetIPAddress -InterfaceAlias LARP -ErrorAction SilentlyContinue | Format-Table IPAddress, PrefixLength, AddressState
    Get-NetRoute | Where-Object {
        $_.InterfaceAlias -eq 'LARP' -or $_.DestinationPrefix -in @('0.0.0.0/0','0.0.0.0/1','128.0.0.0/1','::/0','::/1','8000::/1')
    } | Format-Table InterfaceAlias, DestinationPrefix, NextHop, RouteMetric
    ipconfig /all
    route print
    $configPath = Join-Path $env:ProgramData 'LARP\larp.conf'
    if (Test-Path $configPath) {
        # Print only non-secret network settings, not arbitrary config/comments.
        $settings = Get-Content $configPath | Where-Object { $_ -match '^\s*(Address|DNS|MTU|AllowedIPs|Endpoint)\s*=' }
        $settings
        foreach ($line in ($settings | Where-Object { $_ -match '^\s*Endpoint\s*=' })) {
            $endpoint = ($line -split '=',2)[1].Trim()
            $hostIP = if ($endpoint.StartsWith('[')) { ($endpoint -split ']')[0].TrimStart('[') } else { ($endpoint -split ':')[0] }
            Find-NetRoute -RemoteIPAddress $hostIP -ErrorAction Continue | Format-List
        }
    }
    foreach ($hostName in @('engage.cloudflareclient.com','claude.ai','chatgpt.com')) {
        "System DNS: $hostName"
        Resolve-DnsName $hostName -Type A -DnsOnly -QuickTimeout -ErrorAction Continue | Format-Table Name, Type, IPAddress
        "Direct Cloudflare DNS: $hostName"
        Resolve-DnsName $hostName -Server 1.1.1.1 -Type A -DnsOnly -QuickTimeout -ErrorAction Continue | Format-Table Name, Type, IPAddress
    }
    foreach ($url in @('https://1.1.1.1/cdn-cgi/trace','https://claude.ai/','https://chatgpt.com/')) {
        "HTTPS IPv4: $url"
        curl.exe -4 --noproxy '*' --connect-timeout 5 --max-time 12 -sS -o NUL -w 'HTTP=%{http_code} IP=%{remote_ip} connect=%{time_connect} TLS=%{time_appconnect}\n' $url
    }
    # ICMP may be filtered independently; failure alone does not imply dead VPN.
    ping.exe -4 -n 1 -w 1500 -f -l 1200 1.1.1.1
    ping.exe -4 -n 1 -w 1500 -f -l 1252 1.1.1.1
    Get-Content (Join-Path $env:ProgramData 'LARP\stats.txt') -ErrorAction SilentlyContinue
    'Client startup timeline (no private keys):'
    Get-Content (Join-Path $env:APPDATA 'LARP\logs\connection.log') -Encoding UTF8 -Tail 100 -ErrorAction SilentlyContinue
} finally {
    Stop-Transcript | Out-Null
}
Write-Output "Saved: $OutputPath"
