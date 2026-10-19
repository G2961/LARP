// LARP engine: минимальная обёртка над amneziawg-go для Windows.
//
// Поднимает wintun-адаптер из AWG-конфига (формат как у amnezia-quick:
// поддержаны junk-пакеты S1/S2, Jc/Jmin/Jmax, H1-H4, I1-I5), настраивает
// адреса, маршруты и DNS, и обслуживает локальный TCP-API на UAPI-протоколе:
//   - "get=1\n\n"  — дамп состояния (rx_bytes/tx_bytes/last_handshake_*/endpoint)
//   - "set=1\n..." — применить конфиг (зарезервировано)
//   - "quit=1\n\n" — корректно завершить движок
//
// Запускать с правами администратора: создание wintun-адаптера требует
// повышения. Требует wintun.dll рядом с исполняемым файлом.
package main

import (
	"bufio"
	"bytes"
	"context"
	"flag"
	"fmt"
	"io"
	"log"
	"net"
	"os"
	"os/signal"
	"regexp"
	"sort"
	"strings"
	"syscall"
	"time"

	"github.com/amnezia-vpn/amneziawg-go/v3/conn"
	"github.com/amnezia-vpn/amneziawg-go/v3/device"
	"github.com/amnezia-vpn/amneziawg-go/v3/tun"
	"github.com/amnezia-vpn/amneziawg-windows/v3/conf"
	"github.com/amnezia-vpn/amneziawg-windows/v3/tunnel/winipcfg"
	"golang.org/x/sys/windows"
)

func main() {
	var (
		confPath  = flag.String("conf", "", "путь к AWG-конфигу")
		ifaceName = flag.String("name", "LARP", "имя wintun-адаптера")
		apiAddr   = flag.String("api", "127.0.0.1:58700", "локальный TCP-API (UAPI-протокол)")
		logPath   = flag.String("log", "", "файл детального лога (пусто — только stderr)")
		checkOnly = flag.Bool("check", false, "только разобрать конфиг и выйти (без адаптера и сети)")
	)
	flag.Parse()
	if *confPath == "" {
		log.Fatal("-conf обязателен")
	}

	if *logPath != "" {
		if f, err := os.OpenFile(*logPath, os.O_CREATE|os.O_WRONLY|os.O_TRUNC, 0o600); err == nil {
			defer f.Close()
			log.SetOutput(io.MultiWriter(os.Stderr, f))
		}
	}

	logger := device.NewLogger(device.LogLevelError, fmt.Sprintf("(%s) ", *ifaceName))

	// Фиксированный GUID адаптера: wintun переиспользует один и тот же адаптер
	// между запусками, вместо плодления "LARP 2", "LARP 3"…
	tun.WintunStaticRequestedGUID = &windows.GUID{
		Data1: 0x6C9E1B54,
		Data2: 0x3A2D,
		Data3: 0x4E8F,
		Data4: [8]byte{0x9C, 0x01, 0x5A, 0x7B, 0x2D, 0x8E, 0x4F, 0x10},
	}

	raw, err := os.ReadFile(*confPath)
	if err != nil {
		log.Fatalf("Не удалось прочитать конфиг: %v", err)
	}
	rawStr, err := resolveEndpoints(string(raw))
	if err != nil {
		log.Fatalf("Не удалось резолвить Endpoint: %v", err)
	}
	config, err := conf.FromWgQuickWithUnknownEncoding(rawStr, *ifaceName)
	if err != nil {
		log.Fatalf("Не удалось разобрать конфиг: %v", err)
	}
	uapiConf, err := config.ToUAPI()
	if err != nil {
		log.Fatalf("Не удалось подготовить UAPI-конфиг: %v", err)
	}

	if *checkOnly {
		fmt.Printf("OK: peers=%d, addresses=%d, dns=%d, junk-параметры приняты, uapi-конфиг %d байт\n",
			len(config.Peers), len(config.Interface.Addresses), len(config.Interface.DNS), len(uapiConf))
		return
	}

	tunDevice, err := tun.CreateTUN(*ifaceName, int(config.Interface.MTU))
	if err != nil {
		log.Fatalf("Не удалось создать wintun-адаптер (нужны права администратора и wintun.dll): %v", err)
	}
	nativeTun, ok := tunDevice.(*tun.NativeTun)
	if !ok {
		log.Fatal("Неожиданный тип TUN-устройства")
	}

	dev := device.NewDevice(tunDevice, conn.NewDefaultBind(), logger)
	if err := dev.Up(); err != nil {
		log.Fatalf("Не удалось поднять устройство: %v", err)
	}

	if err := configureInterface(config, nativeTun); err != nil {
		log.Fatalf("Не удалось настроить адреса/маршруты: %v", err)
	}

	if err := dev.IpcSet(uapiConf); err != nil {
		log.Fatalf("Не удалось применить конфиг к ядру: %v", err)
	}

	listener, err := net.Listen("tcp", *apiAddr)
	if err != nil {
		log.Fatalf("Не удалось открыть TCP-API %s: %v", *apiAddr, err)
	}
	fmt.Println("READY")

	term := make(chan os.Signal, 1)
	signal.Notify(term, os.Interrupt, syscall.SIGTERM)

	go func() {
		for {
			conn, err := listener.Accept()
			if err != nil {
				return
			}
			go handleConn(dev, conn)
		}
	}()

	select {
	case <-term:
	case <-dev.Wait():
	}

	listener.Close()
	dev.Close()
	nativeTun.Close()
}

// handleConn обслуживает одно подключение к TCP-API. Первая строка решает:
// "quit=1" — корректное завершение, иначе соединение передаётся стандартному
// UAPI-обработчику ядра (get=1 / set=1) вместе с уже прочитанной строкой.
func handleConn(dev *device.Device, conn net.Conn) {
	reader := bufio.NewReader(conn)
	first, err := reader.ReadString('\n')
	if err != nil {
		conn.Close()
		return
	}
	first = strings.TrimSpace(first)
	if first == "quit=1" {
		fmt.Fprint(conn, "ok\n\n")
		conn.Close()
		log.Println("Завершение по команде quit")
		os.Exit(0)
	}
	// Возвращаем первую строку обработчику: UAPI-запросы многострочные.
	dev.IpcHandle(&replayConn{Conn: conn, reader: reader, replayed: first + "\n"})
}

type replayConn struct {
	net.Conn
	reader   *bufio.Reader
	replayed string
	done     bool
}

func (r *replayConn) Read(p []byte) (int, error) {
	if !r.done {
		r.done = true
		return copy(p, r.replayed), nil
	}
	return r.reader.Read(p)
}

func (r *replayConn) Close() error                       { return r.Conn.Close() }
func (r *replayConn) LocalAddr() net.Addr                { return r.Conn.LocalAddr() }
func (r *replayConn) RemoteAddr() net.Addr               { return r.Conn.RemoteAddr() }
func (r *replayConn) SetDeadline(t time.Time) error      { return r.Conn.SetDeadline(t) }
func (r *replayConn) SetReadDeadline(t time.Time) error  { return r.Conn.SetReadDeadline(t) }
func (r *replayConn) SetWriteDeadline(t time.Time) error { return r.Conn.SetWriteDeadline(t) }

// configureInterface настраивает адреса, маршруты, MTU и DNS адаптера
// (портировано из amneziawg-windows/addressconfig.go).
func configureInterface(config *conf.Config, tunDevice *tun.NativeTun) error {
	if err := configureInterfaceFamily(windows.AF_INET, config, tunDevice); err != nil {
		return err
	}
	return configureInterfaceFamily(windows.AF_INET6, config, tunDevice)
}

func configureInterfaceFamily(family winipcfg.AddressFamily, config *conf.Config, tunDevice *tun.NativeTun) error {
	luid := winipcfg.LUID(tunDevice.LUID())

	estimatedRouteCount := 0
	for _, peer := range config.Peers {
		estimatedRouteCount += len(peer.AllowedIPs)
	}
	routes := make([]winipcfg.RouteData, 0, estimatedRouteCount)
	addresses := make([]net.IPNet, len(config.Interface.Addresses))
	var haveV4Address, haveV6Address bool
	for i, addr := range config.Interface.Addresses {
		addresses[i] = addr.IPNet()
		if addr.Bits() == 32 {
			haveV4Address = true
		} else if addr.Bits() == 128 {
			haveV6Address = true
		}
	}

	foundDefault4 := false
	foundDefault6 := false
	for _, peer := range config.Peers {
		for _, allowedip := range peer.AllowedIPs {
			allowedip.MaskSelf()
			if (allowedip.Bits() == 32 && !haveV4Address) || (allowedip.Bits() == 128 && !haveV6Address) {
				continue
			}
			route := winipcfg.RouteData{
				Destination: allowedip.IPNet(),
				Metric:      0,
			}
			if allowedip.Bits() == 32 {
				if allowedip.Cidr == 0 {
					foundDefault4 = true
				}
				route.NextHop = net.IPv4zero
			} else if allowedip.Bits() == 128 {
				if allowedip.Cidr == 0 {
					foundDefault6 = true
				}
				route.NextHop = net.IPv6zero
			}
			routes = append(routes, route)
		}
	}

	err := luid.SetIPAddressesForFamily(family, addresses)
	if err == windows.ERROR_OBJECT_ALREADY_EXISTS {
		cleanupAddressesOnDisconnectedInterfaces(family, addresses)
		err = luid.SetIPAddressesForFamily(family, addresses)
	}
	if err != nil {
		return err
	}

	deduplicatedRoutes := make([]*winipcfg.RouteData, 0, len(routes))
	sort.Slice(routes, func(i, j int) bool {
		if routes[i].Metric != routes[j].Metric {
			return routes[i].Metric < routes[j].Metric
		}
		if c := bytes.Compare(routes[i].NextHop, routes[j].NextHop); c != 0 {
			return c < 0
		}
		if c := bytes.Compare(routes[i].Destination.IP, routes[j].Destination.IP); c != 0 {
			return c < 0
		}
		if c := bytes.Compare(routes[i].Destination.Mask, routes[j].Destination.Mask); c != 0 {
			return c < 0
		}
		return false
	})
	for i := 0; i < len(routes); i++ {
		if i > 0 && routes[i].Metric == routes[i-1].Metric &&
			bytes.Equal(routes[i].NextHop, routes[i-1].NextHop) &&
			bytes.Equal(routes[i].Destination.IP, routes[i-1].Destination.IP) &&
			bytes.Equal(routes[i].Destination.Mask, routes[i-1].Destination.Mask) {
			continue
		}
		deduplicatedRoutes = append(deduplicatedRoutes, &routes[i])
	}
	if !config.Interface.TableOff {
		if err := luid.SetRoutesForFamily(family, deduplicatedRoutes); err != nil {
			return err
		}
	}

	ipif, err := luid.IPInterface(family)
	if err != nil {
		return err
	}
	if config.Interface.MTU > 0 {
		ipif.NLMTU = uint32(config.Interface.MTU)
		tunDevice.ForceMTU(int(ipif.NLMTU))
	}
	if family == windows.AF_INET {
		if foundDefault4 {
			ipif.UseAutomaticMetric = false
			ipif.Metric = 0
		}
	} else if family == windows.AF_INET6 {
		if foundDefault6 {
			ipif.UseAutomaticMetric = false
			ipif.Metric = 0
		}
		ipif.DadTransmits = 0
		ipif.RouterDiscoveryBehavior = winipcfg.RouterDiscoveryDisabled
	}
	if err := ipif.Set(); err != nil {
		return err
	}

	// DNS адаптера: пресеты резолверов из конфига
	if len(config.Interface.DNS) > 0 {
		var v4, v6 []net.IP
		for _, dns := range config.Interface.DNS {
			if dns.To4() != nil {
				v4 = append(v4, dns)
			} else {
				v6 = append(v6, dns)
			}
		}
		if len(v4) > 0 {
			if err := luid.SetDNS(windows.AF_INET, v4, nil); err != nil {
				return err
			}
		}
		if len(v6) > 0 {
			if err := luid.SetDNS(windows.AF_INET6, v6, nil); err != nil {
				return err
			}
		}
	}
	return nil
}

func cleanupAddressesOnDisconnectedInterfaces(family winipcfg.AddressFamily, addresses []net.IPNet) {
	if len(addresses) == 0 {
		return
	}
	includedInAddresses := func(a net.IPNet) bool {
		for _, addr := range addresses {
			ip := addr.IP
			if ip4 := ip.To4(); ip4 != nil {
				ip = ip4
			}
			mA, _ := addr.Mask.Size()
			mB, _ := a.Mask.Size()
			if bytes.Equal(ip, a.IP) && mA == mB {
				return true
			}
		}
		return false
	}
	interfaces, err := winipcfg.GetAdaptersAddresses(family, winipcfg.GAAFlagDefault)
	if err != nil {
		return
	}
	for _, iface := range interfaces {
		if iface.OperStatus == winipcfg.IfOperStatusUp {
			continue
		}
		for address := iface.FirstUnicastAddress; address != nil; address = address.Next {
			ip := address.Address.IP()
			ipnet := net.IPNet{IP: ip, Mask: net.CIDRMask(int(address.OnLinkPrefixLength), 8*len(ip))}
			if includedInAddresses(ipnet) {
				iface.LUID.DeleteIPAddress(ipnet)
			}
		}
	}
}

// resolveEndpoints заменяет доменные Endpoint'ы в тексте конфига на IP.
// Резолв: сначала системный резолвер, при сбое — напрямую через публичные
// DNS (1.1.1.1, 8.8.8.8), чтобы транзиентный сбой провайдерского DNS не
// ронял запуск (ToUAPI после этого остаётся без DNS-зависимости).
func resolveEndpoints(configText string) (string, error) {
	re := regexp.MustCompile(`(?m)^(Endpoint\s*=\s*)([^\s#]+)$`)
	resolvers := []*net.Resolver{net.DefaultResolver}
	for _, dns := range []string{"1.1.1.1:53", "8.8.8.8:53"} {
		server := dns
		resolvers = append(resolvers, &net.Resolver{
			PreferGo: true,
			Dial: func(ctx context.Context, network, address string) (net.Conn, error) {
				var d net.Dialer
				return d.DialContext(ctx, network, server)
			},
		})
	}

	ctx, cancel := context.WithTimeout(context.Background(), 20*time.Second)
	defer cancel()

	return re.ReplaceAllStringFunc(configText, func(line string) string {
		parts := re.FindStringSubmatch(line)
		if parts == nil {
			return line
		}
		host, port, err := net.SplitHostPort(parts[2])
		if err != nil || net.ParseIP(host) != nil {
			return line // уже IP или нераспарсимо — оставить как есть
		}
		for _, r := range resolvers {
			ips, err := r.LookupIPAddr(ctx, host)
			if err == nil && len(ips) > 0 {
				return parts[1] + net.JoinHostPort(ips[0].String(), port)
			}
		}
		return line // ни один резолвер не ответил — упадёт дальше с внятной ошибкой
	}), nil
}
