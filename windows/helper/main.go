// LARP helper: процесс службы Windows для туннеля LARP.
//
// Запускается менеджером служб (sc create LARP binPath= "...").
// Как только процесс стартовал как служба — загружает официальный
// tunnel.dll из AmneziaWG for Windows и вызывает WireGuardTunnelService:
// внутри DLL весь боевой код клиента (wintun, адреса, маршруты, DNS,
// junk-параметры AWG, обработка SERVICE_CONTROL_STOP).
//
// Рядом с хелпером должны лежать tunnel.dll и wintun.dll.
package main

import (
	"flag"
	"log"
	"os"
	"syscall"
	"unsafe"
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
	confPath := flag.String("conf", "", "путь к AWG-конфигу")
	tunnelName := flag.String("name", "LARP", "имя туннеля/адаптера")
	flag.Parse()
	if *confPath == "" {
		log.Fatal("-conf обязателен")
	}

	conf16, err := syscall.UTF16PtrFromString(*confPath)
	if err != nil {
		log.Fatalf("Путь к конфигу: %v", err)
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
