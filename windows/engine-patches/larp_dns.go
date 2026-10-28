package main

import (
	"net"

	"github.com/amnezia-vpn/amneziawg-windows/v3/tunnel/winipcfg"
)

// Match the official client's order: commit the IP interface, then apply DNS.
// Callbacks let regression tests exercise this without changing Windows networking.
func applyInterfaceAndDNS(family winipcfg.AddressFamily, servers []net.IP, domains []string,
	setInterface func() error, setDNS func(winipcfg.AddressFamily, []net.IP, []string) error) error {
	if err := setInterface(); err != nil {
		return err
	}
	return setDNS(family, servers, domains)
}
