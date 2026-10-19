// LARP helper: процесс службы Windows для туннеля LARP.
//
// Запускается менеджером служб (sc create LARP binPath= "...").
// Как только процесс стартовал как служба — читает конфиг из файла,
// загружает официальный tunnel.dll из AmneziaWG for Windows и вызывает
// WireGuardTunnelService(конфиг-текст, имя туннеля): внутри DLL весь
// боевой код клиента (wintun, адреса, маршруты, DNS, junk-параметры AWG,
// обработка SERVICE_CONTROL_STOP).
//
// Дополнительно пишет статистику (rx/tx/handshake/endpoint) из UAPI-пайпа
// движка в файл для приложения.
//
// Рядом с хелпером должны лежать tunnel.dll и wintun.dll.
package main

import (
	"flag"
	"fmt"
	"log"
	"os"
	"strconv"
	"strings"
	"syscall"
	"time"
	"unsafe"

	"golang.org/x/sys/windows"
	"golang.org/x/sys/windows/svc"
)

var (
	tunnelDLL                  *syscall.DLL
	procWireGuardTunnelService *syscall.Proc
)

func init() {
	var err error
	tunnelDLL, err = syscall.LoadDLL("tunnel.dll")
	if err != nil {
		log.Fatalf("Не удалось загрузить tunnel.dll (положи рядом с %s): %v", os.Args[0], err)
	}
	procWireGuardTunnelService, err = tunnelDLL.FindProc("WireGuardTunnelService")
	if err != nil {
		log.Fatalf("В tunnel.dll нет экспорта WireGuardTunnelService: %v", err)
	}
}

func main() {
	confFile := flag.String("confFile", "", "путь к AWG-конфигу")
	tunnelName := flag.String("name", "LARP", "имя туннеля (= имя службы SCM)")
	statsPath := flag.String("stats", "", "файл для статистики (rx/tx/handshake/endpoint)")
	logPath := flag.String("log", "", "файл для лога (stderr движка и хелпера)")
	flag.Parse()
	if *confFile == "" {
		log.Fatal("-confFile обязателен")
	}

	// Перенаправляем stderr процесса в файл ДО загрузки DLL: у DLL свой
	// Go-рантайм, который захватывает fd 2 при загрузке — весь его log
	// (в т.ч. ошибки svc.Run) попадёт в этот файл.
	if *logPath != "" {
		if h, err := syscall.CreateFile(
			syscall.StringToUTF16Ptr(*logPath),
			syscall.GENERIC_WRITE,
			syscall.FILE_SHARE_READ,
			nil,
			syscall.OPEN_ALWAYS,
			syscall.FILE_ATTRIBUTE_NORMAL,
			0,
		); err == nil {
			_ = windows.SetStdHandle(windows.STD_ERROR_HANDLE, windows.Handle(h))
			log.SetOutput(os.NewFile(uintptr(h), "engine-stderr"))
		}
	}

	isService, err := svc.IsWindowsService()
	if err != nil {
		log.Fatalf("Не удалось определить контекст службы: %v", err)
	}
	if !isService {
		log.Fatal("Процесс должен запускаться менеджером служб: sc create LARP binPath= \"...larp-helper.exe -confFile ... -name ...\"")
	}

	raw, err := os.ReadFile(*confFile)
	if err != nil {
		log.Fatalf("Не удалось прочитать конфиг: %v", err)
	}

	if *statsPath != "" {
		go pollStats(*statsPath, *tunnelName)
	}

	conf16, err := syscall.UTF16PtrFromString(string(raw))
	if err != nil {
		log.Fatalf("Конфиг: %v", err)
	}
	name16, err := syscall.UTF16PtrFromString(*tunnelName)
	if err != nil {
		log.Fatalf("Имя туннеля: %v", err)
	}

	// Блокирующий вызов: DLL внутри делает svc.Run и отвечает на STOP
	// от менеджера служб (sc stop LARP) — корректно гася туннель.
	r1, _, callErr := procWireGuardTunnelService.Call(
		uintptr(unsafe.Pointer(conf16)),
		uintptr(unsafe.Pointer(name16)),
	)
	if r1 == 0 {
		log.Fatalf("tunnel.dll сообщила об ошибке запуска (lastError=%v)", callErr)
	}
}

// pollStats раз в секунду опрашивает UAPI-пайп движка и пишет дамп в файл.
func pollStats(statsPath, tunnelName string) {
	time.Sleep(2 * time.Second)
	pipe := `\\.\pipe\ProtectedPrefix\Administrators\AmneziaWG\` + tunnelName
	for {
		if dump := getDump(pipe); dump != "" {
			rx, tx, handshake, endpoint := parseDump(dump)
			content := fmt.Sprintf("%d\n%d\n%d\n%s\n", rx, tx, handshake, endpoint)
			_ = os.WriteFile(statsPath, []byte(content), 0o644)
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
			rx, _ = strconv.ParseInt(value, 10, 64)
		case "tx_bytes":
			tx, _ = strconv.ParseInt(value, 10, 64)
		case "last_handshake_time_sec":
			handshake, _ = strconv.ParseInt(value, 10, 64)
		case "endpoint":
			if endpoint == "—" && value != "" {
				endpoint = value
			}
		}
	}
	return
}
