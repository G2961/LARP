// Диагностика: воспроизводит ТОЧНЫЕ входы движка при создании адаптера:
// имя "LARP", GUID = первые 16 байт blake2s(fixedLabel || len || name),
// тип "WireGuard", сессия 8 МиБ. Маршруты и DNS не затрагиваются.
package main

import (
	"encoding/binary"
	"fmt"
	"os"
	"unsafe"

	"golang.org/x/crypto/blake2s"
	"golang.org/x/sys/windows"
	"golang.zx2c4.com/wintun"
)

func main() {
	const name = "LARP"
	h, _ := blake2s.New256(nil)
	h.Write([]byte("Fixed WireGuard Windows GUID v1 jason@zx2c4.com"))
	var n [4]byte
	binary.LittleEndian.PutUint32(n[:], uint32(len(name)))
	h.Write(n[:])
	h.Write([]byte(name))
	sum := h.Sum(nil)
	guid := (*windows.GUID)(unsafe.Pointer(&sum[0]))
	fmt.Printf("GUID: {%08X-%04X-%04X-%02X%02X-%02X%02X%02X%02X%02X%02X}\n",
		guid.Data1, guid.Data2, guid.Data3,
		guid.Data4[0], guid.Data4[1], guid.Data4[2], guid.Data4[3],
		guid.Data4[4], guid.Data4[5], guid.Data4[6], guid.Data4[7])

	adapter, err := wintun.CreateAdapter(name, "WireGuard", guid)
	if err != nil {
		fmt.Printf("CREATE FAIL: %v\n", err)
		os.Exit(1)
	}
	fmt.Println("CREATE OK")

	session, err := adapter.StartSession(0x800000)
	if err != nil {
		fmt.Printf("SESSION FAIL: %v\n", err)
		adapter.Close()
		os.Exit(1)
	}
	fmt.Println("SESSION OK")
	session.End()
	adapter.Close()
	fmt.Println("CLOSE OK (adapter removed)")
}
