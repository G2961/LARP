package main

import (
	"context"
	"fmt"
	"log"
	"net"
	"strings"
	"sync"
	"time"

	"golang.org/x/sys/windows"

	"github.com/amnezia-vpn/amneziawg-windows/v3/tunnel/winipcfg"
)

type endpointRoute struct {
	luid    winipcfg.LUID
	dest    net.IPNet
	nextHop net.IP
	created bool
}

type routeGuard struct {
	mu     sync.Mutex
	routes map[string]*endpointRoute
	warned map[string]bool
	closed bool
}

func newRouteGuard() *routeGuard {
	return &routeGuard{
		routes: make(map[string]*endpointRoute),
		warned: make(map[string]bool),
	}
}

func (g *routeGuard) ensureConfig(raw []byte) {
	endpoint, err := endpointFromConfig(string(raw))
	if err != nil {
		log.Printf("route guard: %v", err)
		return
	}
	g.ensureEndpoint(endpoint)
}

func endpointFromConfig(text string) (string, error) {
	for _, line := range strings.Split(text, "\n") {
		line = strings.TrimSpace(line)
		if line == "" || strings.HasPrefix(line, "#") || strings.HasPrefix(line, ";") {
			continue
		}
		idx := strings.IndexByte(line, '=')
		if idx <= 0 {
			continue
		}
		if strings.EqualFold(strings.TrimSpace(line[:idx]), "Endpoint") {
			value := strings.TrimSpace(line[idx+1:])
			if comment := strings.IndexAny(value, "#;"); comment >= 0 {
				value = strings.TrimSpace(value[:comment])
			}
			if value != "" {
				return value, nil
			}
		}
	}
	return "", fmt.Errorf("в конфиге нет Endpoint")
}

func (g *routeGuard) ensureEndpoint(endpoint string) {
	endpoint = strings.TrimSpace(endpoint)
	host, _, err := net.SplitHostPort(endpoint)
	if err != nil {
		host = strings.Trim(endpoint, "[]")
	}
	if zone := strings.IndexByte(host, '%'); zone >= 0 {
		host = host[:zone]
	}
	if ip := net.ParseIP(host); ip != nil {
		if err := g.ensureIP(ip); err != nil {
			g.warn(host, err)
		}
		return
	}
	ctx, cancel := context.WithTimeout(context.Background(), 5*time.Second)
	defer cancel()
	ips, err := net.DefaultResolver.LookupIP(ctx, "ip", host)
	if err != nil {
		g.warn(host, err)
		return
	}
	for _, ip := range ips {
		if err := g.ensureIP(ip); err != nil {
			g.warn(ip.String(), err)
		}
	}
}

func (g *routeGuard) ensureIP(ip net.IP) error {
	ip = normalizeIP(ip)
	if ip == nil || ip.IsLoopback() || ip.IsUnspecified() {
		return nil
	}

	family := winipcfg.AddressFamily(windows.AF_INET)
	bits := 32
	if ip.To4() == nil {
		family = winipcfg.AddressFamily(windows.AF_INET6)
		bits = 128
	}
	key := ip.String()

	g.mu.Lock()
	defer g.mu.Unlock()
	if g.closed {
		return nil
	}
	if route, ok := g.routes[key]; ok {
		if _, err := route.luid.Route(route.dest, route.nextHop); err == nil {
			return nil
		}
		delete(g.routes, key)
	}

	table, err := winipcfg.GetIPForwardTable2(family)
	if err != nil {
		return fmt.Errorf("GetIPForwardTable2: %w", err)
	}

	var best *winipcfg.MibIPforwardRow2
	bestPrefix := -1
	bestMetric := ^uint64(0)
	for i := range table {
		row := &table[i]
		if row.Loopback || row.InterfaceLUID == 0 || isTunnelInterface(row.InterfaceLUID) {
			continue
		}
		dest := row.DestinationPrefix.IPNet()
		if dest.IP == nil || !dest.Contains(ip) {
			continue
		}
		prefix, _ := dest.Mask.Size()
		if prefix < bestPrefix {
			continue
		}
		metric := uint64(row.Metric)
		if iface, err := row.InterfaceLUID.IPInterface(family); err == nil {
			metric += uint64(iface.Metric)
		}
		if best == nil || prefix > bestPrefix || (prefix == bestPrefix && metric < bestMetric) {
			best = row
			bestPrefix = prefix
			bestMetric = metric
		}
	}
	if best == nil {
		return fmt.Errorf("нет маршрута к %s", ip)
	}

	dest := net.IPNet{IP: append(net.IP(nil), ip...), Mask: net.CIDRMask(bits, bits)}
	nextHop := append(net.IP(nil), best.NextHop.IP()...)
	if bestPrefix == bits {
		g.routes[key] = &endpointRoute{
			luid:    best.InterfaceLUID,
			dest:    dest,
			nextHop: nextHop,
			created: false,
		}
		return nil
	}

	if err := best.InterfaceLUID.AddRoute(dest, nextHop, 0); err != nil {
		return fmt.Errorf("AddRoute(%s via %s): %w", ip, nextHop, err)
	}
	g.routes[key] = &endpointRoute{
		luid:    best.InterfaceLUID,
		dest:    dest,
		nextHop: nextHop,
		created: true,
	}
	log.Printf("route guard: %s/… через %s (prefix /%d)", ip, nextHop, bestPrefix)
	return nil
}

func (g *routeGuard) removeAll() {
	g.mu.Lock()
	defer g.mu.Unlock()
	g.closed = true
	for key, route := range g.routes {
		if !route.created {
			continue
		}
		if err := route.luid.DeleteRoute(route.dest, route.nextHop); err != nil {
			log.Printf("route guard: не удалось удалить маршрут %s: %v", key, err)
		} else {
			log.Printf("route guard: маршрут удалён: %s", key)
		}
	}
	g.routes = make(map[string]*endpointRoute)
}

func (g *routeGuard) warn(key string, err error) {
	g.mu.Lock()
	defer g.mu.Unlock()
	if g.warned[key] {
		return
	}
	g.warned[key] = true
	log.Printf("route guard: %s: %v", key, err)
}

func normalizeIP(ip net.IP) net.IP {
	if v4 := ip.To4(); v4 != nil {
		return v4
	}
	if v6 := ip.To16(); v6 != nil {
		return v6
	}
	return nil
}

func isTunnelInterface(luid winipcfg.LUID) bool {
	iface, err := luid.Interface()
	if err != nil {
		return false
	}
	if iface.OperStatus != winipcfg.IfOperStatusUp ||
		iface.MediaConnectState == winipcfg.MediaConnectStateDisconnected ||
		iface.Type == winipcfg.IfTypeTunnel {
		return true
	}
	alias := strings.ToLower(iface.Alias())
	description := strings.ToLower(iface.Description())
	return strings.Contains(alias, "larp") || strings.Contains(alias, "wintun") ||
		strings.Contains(description, "larp") || strings.Contains(description, "wintun")
}
