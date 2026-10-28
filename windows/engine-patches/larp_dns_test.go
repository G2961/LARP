package main

import (
	"bytes"
	"errors"
	"go/ast"
	"go/format"
	"go/parser"
	"go/token"
	"net"
	"reflect"
	"testing"

	"golang.org/x/sys/windows"

	"github.com/amnezia-vpn/amneziawg-windows/v3/tunnel/winipcfg"
)

func TestDNSConfigurationForwarding(t *testing.T) {
	mixedServers := []net.IP{net.ParseIP("192.0.2.53"), net.ParseIP("2001:db8::53")}
	for _, tc := range []struct {
		name    string
		family  winipcfg.AddressFamily
		servers []net.IP
		domains []string
	}{
		{"IPv4", windows.AF_INET, mixedServers, []string{"example.test", "internal.test"}},
		{"IPv6", windows.AF_INET6, mixedServers, []string{"example.test"}},
		{"EmptyDNS", windows.AF_INET, []net.IP{}, []string{}},
		{"NilDNS", windows.AF_INET6, nil, nil},
	} {
		t.Run(tc.name, func(t *testing.T) {
			var events []string
			err := applyInterfaceAndDNS(tc.family, tc.servers, tc.domains,
				func() error {
					events = append(events, "interface")
					return nil
				},
				func(family winipcfg.AddressFamily, servers []net.IP, domains []string) error {
					events = append(events, "DNS")
					if family != tc.family || !reflect.DeepEqual(servers, tc.servers) || !reflect.DeepEqual(domains, tc.domains) {
						t.Fatalf("DNS arguments changed: family=%v servers=%v domains=%v", family, servers, domains)
					}
					return nil
				})
			if err != nil {
				t.Fatal(err)
			}
			if !reflect.DeepEqual(events, []string{"interface", "DNS"}) {
				t.Fatalf("incorrect call order: %v", events)
			}
		})
	}
}

func TestInterfaceErrorPreventsDNSApplication(t *testing.T) {
	want := errors.New("interface update failed")
	err := applyInterfaceAndDNS(windows.AF_INET, nil, nil,
		func() error { return want },
		func(winipcfg.AddressFamily, []net.IP, []string) error {
			t.Fatal("DNS must not be applied after an interface error")
			return nil
		})
	if err != want {
		t.Fatalf("interface error lost: got %v, want %v", err, want)
	}
}

func TestDNSErrorIsReturned(t *testing.T) {
	want := errors.New("DNS update failed")
	err := applyInterfaceAndDNS(windows.AF_INET6, nil, nil,
		func() error { return nil },
		func(winipcfg.AddressFamily, []net.IP, []string) error { return want })
	if err != want {
		t.Fatalf("DNS error lost: got %v, want %v", err, want)
	}
}

// Check the actual DLL entry point is wired to the tested code and real methods,
// not just that a standalone helper passes tests. No adapters or services start.
func TestConfigureInterfaceUsesDNSConfiguration(t *testing.T) {
	fset := token.NewFileSet()
	file, err := parser.ParseFile(fset, "addressconfig.go", nil, 0)
	if err != nil {
		t.Fatal(err)
	}
	for _, decl := range file.Decls {
		fn, ok := decl.(*ast.FuncDecl)
		if !ok || fn.Name.Name != "configureInterface" {
			continue
		}
		if fn.Body == nil || len(fn.Body.List) == 0 {
			t.Fatal("configureInterface has no body")
		}
		var got bytes.Buffer
		if err := format.Node(&got, fset, fn.Body.List[len(fn.Body.List)-1]); err != nil {
			t.Fatal(err)
		}
		const want = "return applyInterfaceAndDNS(family, conf.Interface.DNS, conf.Interface.DNSSearch, ipif.Set, luid.SetDNS)"
		if got.String() != want {
			t.Fatalf("configureInterface DNS binding changed:\n%s", got.String())
		}
		return
	}
	t.Fatal("configureInterface not found")
}
