// LARP helper: процесс службы Windows для туннеля LARP.
//
// Запускается менеджером служб (sc create LARP binPath= "...").
// Читает конфиг из файла, загружает официальный tunnel.dll из
// AmneziaWG for Windows и вызывает WireGuardTunnelService(конфиг, имя):
// внутри DLL весь боевой код клиента (wintun, адреса, маршруты, DNS,
// junk-параметры AWG, обработка SERVICE_CONTROL_STOP).
//
// Дополнительно пишет статистику (rx/tx/handshake/endpoint) из UAPI-пайпа
// движка в файл для приложения.
//
// Режим -probe проверяет загрузку DLL, наличие экспорта и
// диспетчер служб БЕЗ поднятия туннеля — безопасен для сети.
//
// Рядом с хелпером должны лежать tunnel.dll и wintun.dll.
package main

import (
	"flag"
	"fmt"
	"log"
	"os"
	"path/filepath"
	"strconv"
	"strings"
	"syscall"
	"time"
	"unsafe"

	"golang.org/x/sys/windows"
	"golang.org/x/sys/windows/svc"

	"github.com/amnezia-vpn/amneziawg-windows/v3/tunnel/winipcfg"
)

var procWireGuardTunnelService *syscall.Proc

func main() {
	// binPath службы регистрируем без кавычек (C:\ProgramData\LARP\... —
	// пробелов нет), чтобы не повторять историю с битым экранированием.
	logPath := ""
	{
		args := os.Args[1:]
		for i, a := range args {
			if (a == "-log" || a == "--log") && i+1 < len(args) {
				logPath = args[i+1]
			}
		}
	}
	// Перенаправляем stderr процесса в файл как можно раньше (до
	// flag.Parse, который тоже пишет в stderr): у службы нет консоли,
	// без файла весь лог движка и наши ошибки пропадали бы молча —
	// именно поэтому прошлые попытки не оставляли диагностики.
	if logPath != "" {
		if h, err := syscall.CreateFile(
			syscall.StringToUTF16Ptr(logPath),
			syscall.GENERIC_WRITE,
			syscall.FILE_SHARE_READ,
			nil,
			syscall.OPEN_ALWAYS,
			syscall.FILE_ATTRIBUTE_NORMAL,
			0,
		); err == nil {
			_ = windows.SetStdHandle(windows.STD_ERROR_HANDLE, windows.Handle(h))
			log.SetOutput(os.NewFile(uintptr(h), "larp-log"))
		}
	}

	probe := flag.Bool("probe", false, "проверка загрузки DLL и диспетчера служб без поднятия туннеля")
	confFile := flag.String("confFile", "", "путь к AWG-конфигу")
	tunnelName := flag.String("name", "LARP", "имя туннеля (= имя службы SCM)")
	statsPath := flag.String("stats", "", "файл для статистики (rx/tx/handshake/endpoint)")
	// значение -log уже прочитано пре-сканом выше; объявляем, чтобы
	// flag.Parse не ругался на неизвестный флаг в binPath службы
	_ = flag.String("log", "", "файл для лога (stderr движка и хелпера)")
	flag.Parse()

	log.Printf("старт хелпера: args=%v, exe=%s", os.Args[1:], os.Args[0])

	exePath, err := os.Executable()
	if err != nil {
		log.Fatalf("не удалось определить путь exe: %v", err)
	}
	if err := loadEngine(filepath.Dir(exePath)); err != nil {
		log.Fatalf("загрузка движка не удалась: %v", err)
	}

	if *probe {
		runProbe(*tunnelName)
		return
	}

	if *confFile == "" {
		log.Fatal("-confFile обязателен")
	}

	isService, err := svc.IsWindowsService()
	if err != nil {
		log.Fatalf("не удалось определить контекст службы: %v", err)
	}
	if !isService {
		log.Fatal("процесс должен запускаться менеджером служб (для ручной проверки есть -probe)")
	}

	raw, err := os.ReadFile(*confFile)
	if err != nil {
		log.Fatalf("не удалось прочитать конфиг %s: %v", *confFile, err)
	}
	log.Printf("конфиг %s прочитан (%d байт), поднимаю туннель %q через tunnel.dll", *confFile, len(raw), *tunnelName)

	guard := newRouteGuard()
	guard.ensureConfig(raw)
	defer guard.removeAll()

	if *statsPath != "" {
		go pollStats(*statsPath, *tunnelName, guard)
	}

	conf16, err := syscall.UTF16PtrFromString(string(raw))
	if err != nil {
		log.Printf("конфиг: %v", err)
		guard.removeAll()
		os.Exit(1)
	}
	name16, err := syscall.UTF16PtrFromString(*tunnelName)
	if err != nil {
		log.Printf("имя туннеля: %v", err)
		guard.removeAll()
		os.Exit(1)
	}

	// Блокирующий вызов: DLL внутри делает svc.Run, репортит Running после
	// полного поднятия туннеля и отвечает на STOP от менеджера служб.
	r1, _, callErr := procWireGuardTunnelService.Call(
		uintptr(unsafe.Pointer(conf16)),
		uintptr(unsafe.Pointer(name16)),
	)
	if r1 == 0 {
		log.Printf("tunnel.dll сообщила об ошибке запуска/остановки туннеля (lastError=%v)", callErr)
		guard.removeAll()
		os.Exit(1)
	}
	log.Printf("туннель %q остановлен штатно", *tunnelName)
}

// loadEngine грузит tunnel.dll по АБСОЛЮТНОМУ пути: у службы CWD =
// System32, относительное имя могло бы не найтись. wintun.dll движок
// грузит через LOAD_LIBRARY_SEARCH_APPLICATION_DIR, то есть из папки exe —
// там он и лежит.
func loadEngine(exeDir string) error {
	dllPath := filepath.Join(exeDir, "tunnel.dll")
	dll, err := syscall.LoadDLL(dllPath)
	if err != nil {
		return fmt.Errorf("LoadDLL(%s): %w", dllPath, err)
	}
	proc, err := dll.FindProc("WireGuardTunnelService")
	if err != nil {
		return fmt.Errorf("в %s нет экспорта WireGuardTunnelService: %w", dllPath, err)
	}
	procWireGuardTunnelService = proc
	log.Printf("tunnel.dll загружена: %s", dllPath)
	return nil
}

// runProbe вызывает svc.Run с обработчиком-пустышкой: проверяет, что
// процесс в принципе доходит до диспетчера служб (раньше SCM отваливался
// по таймауту 7009). Туннель, маршруты и DNS не трогаются.
// Вне SCM svc.Run мгновенно вернёт ошибку подключения — это тоже успех:
// значит DLL загрузилась, экспорт найден, диспетчер доступен. Экспорт не вызывается.
func runProbe(svcName string) {
	err := svc.Run(svcName, probeHandler{})
	if err != nil {
		log.Printf("probe: svc.Run(%q) вернул ошибку (вне SCM это ожидаемо): %v", svcName, err)
		return
	}
	log.Printf("probe: svc.Run(%q) отработал штатно", svcName)
}

type probeHandler struct{}

func (probeHandler) Execute(_ []string, r <-chan svc.ChangeRequest, changes chan<- svc.Status) (bool, uint32) {
	changes <- svc.Status{State: svc.StartPending}
	changes <- svc.Status{State: svc.Running, Accepts: svc.AcceptStop | svc.AcceptShutdown}
	select {
	case <-r:
	case <-time.After(2 * time.Second):
	}
	changes <- svc.Status{State: svc.Stopped}
	return false, 0
}

// pollStats раз в секунду опрашивает UAPI-пайп движка и пишет дамп в файл атомарно.
func pollStats(statsPath, tunnelName string, guard *routeGuard) {
	time.Sleep(2 * time.Second)
	pipe := `\\.\pipe\ProtectedPrefix\Administrators\AmneziaWG\` + tunnelName
	tmpPath := statsPath + ".tmp"
	for {
		if dump := getDump(pipe); dump != "" {
			rx, tx, handshake, endpoint := parseDump(dump)
			if ifaceRx, ifaceTx, ok := tunnelInterfaceStats(tunnelName); ok {
				rx = int64(ifaceRx)
				tx = int64(ifaceTx)
			}
			if endpoint != "—" {
				guard.ensureEndpoint(endpoint)
			}
			content := fmt.Sprintf("%d\n%d\n%d\n%s\n", rx, tx, handshake, endpoint)
			if err := os.WriteFile(tmpPath, []byte(content), 0o644); err == nil {
				_ = os.Rename(tmpPath, statsPath)
			}
		}
		time.Sleep(1 * time.Second)
	}
}

func getDump(pipe string) string {
	conn, err := os.OpenFile(pipe, os.O_RDWR, 0)
	if err != nil {
		return ""
	}
	defer conn.Close()
	if _, err := conn.Write([]byte("get=1\n\n")); err != nil {
		return ""
	}
	buf := make([]byte, 65536)
	n, err := conn.Read(buf)
	if err != nil && n == 0 {
		return ""
	}
	return string(buf[:n])
}

func tunnelInterfaceStats(name string) (rx, tx uint64, ok bool) {
	name = strings.TrimSpace(name)
	if name == "" {
		return 0, 0, false
	}
	addresses, err := winipcfg.GetAdaptersAddresses(windows.AF_UNSPEC, winipcfg.GAAFlagDefault)
	if err != nil {
		return 0, 0, false
	}
	for _, addr := range addresses {
		if !strings.EqualFold(addr.FriendlyName(), name) {
			continue
		}
		row, err := addr.LUID.Interface()
		if err != nil || row.OperStatus != winipcfg.IfOperStatusUp {
			return 0, 0, false
		}
		return row.InOctets, row.OutOctets, true
	}
	return 0, 0, false
}

func parseDump(dump string) (rx, tx, handshake int64, endpoint string) {
	endpoint = "—"
	for _, line := range strings.Split(dump, "\n") {
		line = strings.TrimSpace(line)
		idx := strings.Index(line, "=")
		if idx <= 0 {
			continue
		}
		key := line[:idx]
		value := line[idx+1:]
		switch key {
		case "rx_bytes":
			if n, err := strconv.ParseInt(value, 10, 64); err == nil && n > 0 {
				rx += n
			}
		case "tx_bytes":
			if n, err := strconv.ParseInt(value, 10, 64); err == nil && n > 0 {
				tx += n
			}
		case "last_handshake_time_sec":
			if n, err := strconv.ParseInt(value, 10, 64); err == nil && n > handshake {
				handshake = n
			}
		case "endpoint":
			if endpoint == "—" && value != "" {
				endpoint = value
			}
		}
	}
	return
}
