# Полный технический отчёт и исходный код LARP для Windows (для диагностики)

## 1. Суть проблемы и симптомы

Приложение LARP для Windows — клиент на базе Compose Multiplatform (Desktop) с нативным ядром AmneziaWG (`tunnel.dll` + `wintun.dll`).
На Android-устройстве пользователя тот же самый конфиг и те же junk-параметры AmneziaWG работают стабильно.
На Windows наблюдается следующая аномалия:
1. Нажатие тумблера: служба `LARP` успешно запускается в Windows SCM.
2. В логе `tunnel.dll` фиксируется:
   ```
   [TUN] [LARP] Startup complete
   [TUN] [LARP] peer(bmXO…fgyo) - Received handshake response
   ```
   Хэндшейк успешно проходит, и в `stats.txt` (из UAPI `get=1`) записывается `rx_bytes = 92` (размер ответа handshake).
3. **Главная проблема**:
   - `rx_bytes` (входящий трафик) **намертво замирает на 92 байтах** (в UI отображается `0.1 КБ`). Ни один байт полезного трафика из туннеля назад не возвращается.
   - `tx_bytes` (исходящий трафик) лавинообразно растёт на сотни мегабайт (200–500+ МБ за несколько секунд).
   - В системе при этом установлен клиент Portal WG / AmneziaWG (на скриншотах виден интерфейс `Portal WG` с туннелями `g2961-vpn`, `STR.WARP...` и др.).
   - Выбранный на скриншоте эндпоинт: `162.159.192.1:2408`.

---

## 2. Архитектура туннеля на Windows

1. **GUI (Kotlin / Compose Desktop)**: `ru.larp.desktop` (`Main.kt`, `LarpViewModel.kt`, `MainScreen.kt`, `SettingsScreen.kt`).
2. **Менеджер туннеля (`ServiceTunnel.kt`)**:
   - Формирует скрипт `install.ps1`.
   - Запускает службу Windows `LARP` через повышенный PowerShell (`Start-Process powershell -Verb RunAs`).
   - Настраивает `sc.exe sidtype LARP unrestricted` (необходимо для WFP брандмауэра `tunnel.dll`).
   - Каждую секунду читает `C:\ProgramData\LARP\stats.txt`.
3. **Хелпер службы (`windows/helper/main.go`, Go)**:
   - Бинарник `larp-helper.exe` запускается как Windows Service (`svc.IsWindowsService()`).
   - Загружает официальный `tunnel.dll` (AmneziaWG for Windows) и вызывает экспорт:
     ```go
     procWireGuardTunnelService.Call(uintptr(unsafe.Pointer(conf16)), uintptr(unsafe.Pointer(name16)))
     ```
   - В фоне опрашивает именованный пайп UAPI:
     `\\.\pipe\ProtectedPrefix\Administrators\AmneziaWG\LARP`
     через запрос `get=1\n\n`, парсит `rx_bytes`, `tx_bytes`, `last_handshake_time_sec`, `endpoint` и пишет их в `stats.txt`.
4. **Ядро туннеля (`tunnel.dll`)**:
   - Официальная DLL AmneziaWG (`github.com/amnezia-vpn/amneziawg-windows/v3`).
   - Создаёт интерфейс через `wintun.dll`.
   - Настраивает адреса, маршруты и брандмауэр WFP.
   - Логирует в кольцевой бинарный лог `C:\Program Files\AmneziaWG\Data\log.bin`.

---

## 3. Исходный код: `windows/helper/main.go`

```go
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
)

var procWireGuardTunnelService *syscall.Proc

func main() {
	logPath := ""
	{
		args := os.Args[1:]
		for i, a := range args {
			if (a == "-log" || a == "--log") && i+1 < len(args) {
				logPath = args[i+1]
			}
		}
	}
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

	probe := flag.Bool("probe", false, "проверка загрузки DLL и диспетчера служб")
	confFile := flag.String("confFile", "", "путь к AWG-конфигу")
	tunnelName := flag.String("name", "LARP", "имя туннеля (= имя службы SCM)")
	statsPath := flag.String("stats", "", "файл для статистики (rx/tx/handshake/endpoint)")
	_ = flag.String("log", "", "файл для лога")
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
		log.Fatal("процесс должен запускаться менеджером служб")
	}

	raw, err := os.ReadFile(*confFile)
	if err != nil {
		log.Fatalf("не удалось прочитать конфиг %s: %v", *confFile, err)
	}
	log.Printf("конфиг %s прочитан (%d байт), поднимаю туннель %q через tunnel.dll", *confFile, len(raw), *tunnelName)

	if *statsPath != "" {
		go pollStats(*statsPath, *tunnelName)
	}

	conf16, err := syscall.UTF16PtrFromString(string(raw))
	if err != nil {
		log.Fatalf("конфиг: %v", err)
	}
	name16, err := syscall.UTF16PtrFromString(*tunnelName)
	if err != nil {
		log.Fatalf("имя туннеля: %v", err)
	}

	r1, _, callErr := procWireGuardTunnelService.Call(
		uintptr(unsafe.Pointer(conf16)),
		uintptr(unsafe.Pointer(name16)),
	)
	if r1 == 0 {
		log.Fatalf("tunnel.dll сообщила об ошибке запуска/остановки туннеля (lastError=%v)", callErr)
	}
	log.Printf("туннель %q остановлен штатно", *tunnelName)
}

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

func runProbe(svcName string) {
	err := svc.Run(svcName, probeHandler{})
	if err != nil {
		log.Printf("probe: svc.Run(%q) вернул ошибку: %v", svcName, err)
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

func pollStats(statsPath, tunnelName string) {
	time.Sleep(2 * time.Second)
	pipe := `\\.\pipe\ProtectedPrefix\Administrators\AmneziaWG\` + tunnelName
	tmpPath := statsPath + ".tmp"
	for {
		if dump := getDump(pipe); dump != "" {
			rx, tx, handshake, endpoint := parseDump(dump)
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
```

---

## 4. Исходный код: `ServiceTunnel.kt`

```kotlin
package ru.larp.desktop

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean

sealed interface TunnelStatus {
    data object Down : TunnelStatus
    data object Connecting : TunnelStatus
    data object Up : TunnelStatus
    data class Failed(val error: String) : TunnelStatus
}

data class TunnelStats(
    val rxBytes: Long = 0L,
    val txBytes: Long = 0L,
    val lastHandshakeSec: Long = -1L,
    val endpoint: String = "—",
    val colo: String? = null,
)

data class EndpointProbe(
    val endpoint: String,
    val reachable: Boolean,
    val latencyMs: Long,
    val colo: String? = null,
    val error: String? = null,
)

class ServiceTunnel(private val scope: CoroutineScope) {

    private val busy = AtomicBoolean(false)

    private val _status = MutableStateFlow<TunnelStatus>(TunnelStatus.Down)
    val status: StateFlow<TunnelStatus> = _status.asStateFlow()

    private val _stats = MutableStateFlow(TunnelStats())
    val stats: StateFlow<TunnelStats> = _stats.asStateFlow()

    private var pollJob: Job? = null
    private var traceJob: Job? = null
    @Volatile
    private var detectedColo: String? = null
    @Volatile
    private var lastGoodStats = TunnelStats()

    val programData: Path = Paths.get(System.getenv("ProgramData") ?: "C:\\ProgramData", "LARP")
    private val confPath: Path = programData.resolve("larp.conf")
    private val statsPath: Path = programData.resolve("stats.txt")
    private val binDir: Path = programData.resolve("bin")
    private val installScript: Path = programData.resolve("install.ps1")
    private val installLog: Path = programData.resolve("install.log")
    private val helperLog: Path = programData.resolve("larp-helper.log")

    init {
        startPoll()
    }

    fun connect(confText: String) {
        if (!busy.compareAndSet(false, true)) return
        _status.value = TunnelStatus.Connecting
        scope.launch(Dispatchers.IO) {
            try {
                val conflicts = findConflictingTunnels()
                if (conflicts.isNotEmpty()) {
                    error("Обнаружен другой активный VPN (${conflicts.first()}). Отключите его в клиенте AmneziaWG/WireGuard перед запуском LARP, иначе они зацикливают трафик друг через друга.")
                }

                Files.createDirectories(programData)
                Files.write(confPath, confText.toByteArray(Charsets.UTF_8))

                val assets = resolveAssets()
                    ?: error("Не найдены файлы туннеля (larp-helper.exe, tunnel.dll, wintun.dll).")

                fun q(s: Any): String = s.toString().replace("'", "''")
                val script = buildString {
                    append("\$ErrorActionPreference = 'Continue'\n")
                    append("Start-Transcript -Path '").append(q(installLog)).append("' -Force | Out-Null\n")
                    append("New-Item -ItemType Directory -Force -Path '").append(q(binDir)).append("' | Out-Null\n")
                    for (f in listOf("larp-helper.exe", "tunnel.dll", "wintun.dll")) {
                        append("Copy-Item '").append(q(assets.resolve(f))).append("' '")
                            .append(q(binDir)).append("\\").append(f).append("' -Force\n")
                    }
                    append("if (-not ((Test-Path '").append(q(binDir.resolve("larp-helper.exe")))
                        .append("') -and (Test-Path '").append(q(binDir.resolve("tunnel.dll")))
                        .append("') -and (Test-Path '").append(q(binDir.resolve("wintun.dll")))
                        .append("'))) { Stop-Transcript; exit 1 }\n")
                    append("sc.exe stop LARP | Out-Null\n")
                    append("Start-Sleep -Milliseconds 600\n")
                    append("\$bin = '").append(q(binDir)).append("\\larp-helper.exe -confFile ")
                        .append(q(confPath)).append(" -name LARP -stats ")
                        .append(q(statsPath)).append(" -log ").append(q(helperLog)).append("'\n")
                    append("if (Get-Service LARP -ErrorAction SilentlyContinue) {\n")
                    append("  sc.exe config LARP binPath= \$bin | Out-Null\n")
                    append("} else {\n")
                    append("  sc.exe create LARP binPath= \$bin DisplayName= 'LARP Tunnel' start= demand | Out-Null\n")
                    append("}\n")
                    append("sc.exe sidtype LARP unrestricted | Out-Null\n")
                    append("try { Start-Service LARP -ErrorAction Stop } catch {\n")
                    append("  if (-not (Get-Service LARP | Where-Object { \$_.Status -eq 'Running' })) {\n")
                    append("    Stop-Transcript; exit 1\n")
                    append("  }\n")
                    append("}\n")
                    append("Stop-Transcript\n")
                    append("exit 0\n")
                }
                Files.writeString(installScript, script)

                val output = runElevatedScript(script, 90)
                if (output.exit != 0) {
                    error("Установка службы не удалась (exit=${output.exit}). ${output.text.take(500)}")
                }

                var running = false
                val deadline = System.currentTimeMillis() + 45_000
                while (System.currentTimeMillis() < deadline) {
                    if (queryServiceRunning()) {
                        running = true
                        break
                    }
                    delay(500)
                }
                if (!running) {
                    val tail = readTextTail(installLog, 15) + "\n" + readTextTail(helperLog, 15)
                    error("Служба LARP не перешла в Running за 45с. ${tail.take(1500)}")
                }
                busy.set(false)
                _status.value = TunnelStatus.Up
            } catch (t: Throwable) {
                busy.set(false)
                if (_status.value is TunnelStatus.Connecting) {
                    _status.value = TunnelStatus.Failed(t.message ?: "Не удалось запустить туннель")
                }
            }
        }
    }

    fun disconnect() {
        if (!busy.compareAndSet(false, true)) return
        scope.launch(Dispatchers.IO) {
            runCatching {
                runElevatedScript("Stop-Service LARP -Force -ErrorAction SilentlyContinue\nexit 0", 30)
            }
            busy.set(false)
            _status.value = TunnelStatus.Down
            lastGoodStats = TunnelStats()
            _stats.value = TunnelStats()
        }
    }

    private fun startPoll() {
        pollJob = scope.launch(Dispatchers.IO) {
            while (isActive) {
                if (!busy.get()) refreshOnce()
                delay(1_000)
            }
        }
    }

    private fun refreshOnce() {
        val running = queryServiceRunning()
        if (!busy.get()) {
            val wasUp = _status.value is TunnelStatus.Up
            _status.value = if (running) TunnelStatus.Up else TunnelStatus.Down
            if (running && !wasUp) {
                checkColoTrace()
            } else if (!running && wasUp) {
                detectedColo = null
            }
        }
        val s = readStats()
        _stats.value = s.copy(colo = detectedColo)
    }

    private fun checkColoTrace() {
        traceJob?.cancel()
        traceJob = scope.launch(Dispatchers.IO) {
            delay(1_200)
            for (attempt in 1..3) {
                val colo = fetchColo()
                if (colo != null) {
                    detectedColo = colo
                    _stats.value = _stats.value.copy(colo = colo)
                    break
                }
                delay(2_000)
            }
        }
    }

    private fun fetchColo(): String? = runCatching {
        val conn = java.net.URI("https://1.1.1.1/cdn-cgi/trace").toURL().openConnection() as java.net.HttpURLConnection
        conn.connectTimeout = 3_000
        conn.readTimeout = 3_000
        conn.requestMethod = "GET"
        if (conn.responseCode in 200..299) {
            val text = conn.inputStream.bufferedReader().use { it.readText() }
            Regex("^colo=(\\w+)$", RegexOption.MULTILINE).find(text)?.groupValues?.get(1)
        } else null
    }.getOrNull()

    suspend fun isDataChannelAlive(): Boolean = withContext(Dispatchers.IO) {
        runCatching {
            val conn = java.net.URI("https://1.1.1.1/cdn-cgi/trace").toURL().openConnection() as java.net.HttpURLConnection
            conn.connectTimeout = 3_000
            conn.readTimeout = 3_000
            conn.requestMethod = "GET"
            conn.responseCode in 200..299
        }.getOrDefault(false)
    }

    suspend fun probeCandidate(endpoint: String): EndpointProbe = withContext(Dispatchers.IO) {
        val rawHost = endpoint.substringBeforeLast(':').removeSurrounding("[", "]")
        try {
            val p = ProcessBuilder("ping", "-n", "1", "-w", "1200", rawHost)
                .redirectErrorStream(true)
                .start()
            val bytes = p.inputStream.readBytes()
            p.waitFor(2, TimeUnit.SECONDS)

            val text = listOf("CP866", "UTF-8", "windows-1251").firstNotNullOfOrNull { enc ->
                runCatching {
                    val s = String(bytes, java.nio.charset.Charset.forName(enc))
                    if (s.contains("TTL=", ignoreCase = true) || s.contains("ms", ignoreCase = true) || s.contains("мс", ignoreCase = true)) s else null
                }.getOrNull()
            } ?: String(bytes)

            val match = Regex("(?:time|время|\\b)[=<](\\d+)").find(text)
                ?: Regex("=(\\d+)\\s*(?:ms|мс|мсек)", RegexOption.IGNORE_CASE).find(text)

            val hasTtl = text.contains("TTL=", ignoreCase = true) || text.contains("TTL", ignoreCase = true)

            if (match != null || hasTtl) {
                val ms = match?.groupValues?.get(1)?.toLongOrNull() ?: 1L
                val colo = if (_status.value is TunnelStatus.Up && endpoint == _stats.value.endpoint) detectedColo else null
                EndpointProbe(endpoint, reachable = true, latencyMs = ms, colo = colo)
            } else {
                EndpointProbe(endpoint, reachable = false, latencyMs = 0L, error = "нет ответа")
            }
        } catch (t: Throwable) {
            EndpointProbe(endpoint, reachable = false, latencyMs = 0L, error = t.message ?: "ошибка сети")
        }
    }

    private fun queryServiceRunning(): Boolean {
        val state = runCatching {
            val shell = ProcessBuilder("sc.exe", "query", "LARP").redirectErrorStream(true).start()
            val text = shell.inputStream.bufferedReader().readText()
            shell.waitFor()
            text
        }.getOrDefault("")
        return state.contains("RUNNING")
    }

    private fun readStats(): TunnelStats {
        return runCatching {
            if (!Files.isRegularFile(statsPath)) return lastGoodStats
            val lines = Files.readAllLines(statsPath)
            val rx = lines.getOrNull(0)?.toLongOrNull()
            val tx = lines.getOrNull(1)?.toLongOrNull()
            if (rx != null && tx != null) {
                lastGoodStats = TunnelStats(
                    rxBytes = rx,
                    txBytes = tx,
                    lastHandshakeSec = lines.getOrNull(2)?.toLongOrNull() ?: lastGoodStats.lastHandshakeSec,
                    endpoint = lines.getOrNull(3)?.takeIf { it.isNotBlank() } ?: lastGoodStats.endpoint,
                )
            }
            lastGoodStats
        }.getOrDefault(lastGoodStats)
    }

    private fun findConflictingTunnels(): List<String> = runCatching {
        val p = ProcessBuilder(
            "powershell", "-NoProfile", "-Command",
            "Get-Service 'AmneziaWGTunnel*', 'WireGuardTunnel*' -ErrorAction SilentlyContinue | Where-Object { \$_.Status -eq 'Running' } | Select-Object -ExpandProperty DisplayName"
        ).redirectErrorStream(true).start()
        val lines = p.inputStream.bufferedReader().readLines()
            .map { it.trim() }
            .filter { it.isNotEmpty() && !it.contains("LARP") }
        p.waitFor(2, TimeUnit.SECONDS)
        lines
    }.getOrDefault(emptyList())

    private fun runElevatedScript(script: String, timeoutSec: Long): Output {
        val encoded = java.util.Base64.getEncoder()
            .encodeToString(script.toByteArray(Charsets.UTF_16LE))
        val ps = "\$p = Start-Process powershell -Verb RunAs -WindowStyle Hidden -Wait -PassThru " +
            "-ArgumentList '-NoProfile','-ExecutionPolicy','Bypass','-EncodedCommand','$encoded'; " +
            "exit \$p.ExitCode"
        val shell = ProcessBuilder(
            "powershell", "-NoProfile", "-Command",
            "[Console]::OutputEncoding=[Text.Encoding]::UTF8; " + ps,
        ).redirectErrorStream(true).start()
        val finished = shell.waitFor(timeoutSec, TimeUnit.SECONDS)
        if (!finished) {
            shell.destroyForcibly()
            return Output(-1, "Оболочка не завершилась за ${timeoutSec}с")
        }
        val text = shell.inputStream.bufferedReader().readText()
        return Output(shell.exitValue(), text)
    }

    private fun readTextTail(path: Path, lines: Int): String = runCatching {
        Files.readAllLines(path).takeLast(lines).joinToString("\n")
    }.getOrDefault("")

    private class Output(val exit: Int, val text: String)

    private fun resolveAssets(): Path? {
        val candidates = buildList {
            System.getenv("LARP_TUNNEL")?.let { add(Paths.get(it)) }
            System.getProperty("jpackage.app-dir")?.let { dir ->
                val d = Paths.get(dir)
                add(d.resolve("tunnel"))
                d.parent?.let { add(it.resolve("tunnel")) }
            }
            ProcessHandle.current().info().command().ifPresent { cmd ->
                val dir = Paths.get(cmd).toAbsolutePath().parent
                add(dir.resolve("tunnel"))
                dir.parent?.let { add(it.resolve("tunnel")) }
            }
            add(Paths.get("tunnel").toAbsolutePath())
            add(Paths.get("..").toAbsolutePath().resolve("tunnel"))
            add(Paths.get("..", "..").toAbsolutePath().resolve("tunnel"))
        }
        return candidates.firstOrNull { dir ->
            Files.isRegularFile(dir.resolve("larp-helper.exe")) &&
                Files.isRegularFile(dir.resolve("tunnel.dll")) &&
                Files.isRegularFile(dir.resolve("wintun.dll"))
        }
    }
}
```

---

## 5. Исходный код: `WarpRegistrar.kt`

```kotlin
package ru.larp.desktop

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.IOException
import java.math.BigInteger
import java.net.HttpURLConnection
import java.net.URI
import java.security.KeyPairGenerator
import java.text.SimpleDateFormat
import java.util.Base64
import java.util.Date
import java.util.Locale
import java.util.TimeZone

object WarpRegistrar {

    const val AUTO_SOURCE = "larp-auto"

    private const val REGISTER_URL = "https://api.cloudflareclient.com/v0a1951/reg"
    private const val CF_CLIENT_VERSION = "a-6.30-3596"
    private const val CF_USER_AGENT = "okhttp/3.12.1"
    private const val CONNECT_TIMEOUT_MS = 15_000
    private const val READ_TIMEOUT_MS = 15_000

    private const val WARP_PEER_PUBLIC_KEY = "bmXOC+F1FxEMF9dyiK2H5/1SUtzH0JuVo51h2wPfgyo="
    const val DEFAULT_ENDPOINT = "engage.cloudflareclient.com:4500"

    private val WARP_DNS = WarpDns.DEFAULT_SERVERS.joinToString(", ")
    private const val WARP_MTU = "1280"
    private const val PERSISTENT_KEEPALIVE = "25"

    private const val SPECIAL_JUNK_I1 =
        "<b 0xc70000000108ce1bf31eec7d93360000449e227e4596ed7f75c4d35ce31880b4133107c822c6355b51f0d7c1bba96d5c210a48aca01885fed0871cfc37d59137d73b506dc013bb4a13c060ca5b04b7ae215af71e37d6e8ff1db235f9fe0c25cb8b492471054a7c8d0d6077d430d07f6e87a8699287f6e69f54263c7334a8e144a29851429bf2e350e519445172d36953e96085110ce1fb641e5efad42c0feb4711ece959b72cc4d6f3c1e83251adb572b921534f6ac4b10927167f41fe50040a75acef62f45bded67c0b45b9d655ce374589cad6f568b8475b2e8921ff98628f86ff2eb5bcce6f3ddb7dc89e37c5b5e78ddc8d93a58896e530b5f9f1448ab3b7a1d1f24a63bf981634f6183a21af310ffa52e9ddf5521561760288669de01a5f2f1a4f922e68d0592026bbe4329b654d4f5d6ace4f6a23b8560b720a5350691c0037b10acfac9726add44e7d3e880ee6f3b0d6429ff33655c297fee786bb5ac032e48d2062cd45e305e6d8d8b82bfbf0fdbc5ec09943d1ad02b0b5868ac4b24bb10255196be883562c35a713002014016b8cc5224768b3d330016cf8ed9300fe6bf39b4b19b3667cddc6e7c7ebe4437a58862606a2a66bd4184b09ab9d2cd3d3faed4d2ab71dd821422a9540c4c5fa2a9b2e6693d411a22854a8e541ed930796521f03a54254074bc4c5bca152a1723260e7d70a24d49720acc544b41359cfc252385bda7de7d05878ac0ea0343c77715e145160e6562161dfe2024846dfda3ce99068817a2418e66e4f37dea40a21251c8a034f83145071d93baadf050ca0f95dc9ce2338fb082d64fbc8faba905cec66e65c0e1f9b003c32c943381282d4ab09bef9b6813ff3ff5118623d2617867e25f0601df583c3ac51bc6303f79e68d8f8de4b8363ec9c7728b3ec5fcd5274edfca2a42f2727aa223c557afb33f5bea4f64aeb252c0150ed734d4d8eccb257824e8e090f65029a3a042a51e5cc8767408ae07d55da8507e4d009ae72c47ddb138df3cab6cc023df2532f88fb5a4c4bd917fafde0f3134be09231c389c70bc55cb95a779615e8e0a76a2b4d943aabfde0e394c985c0cb0376930f92c5b6998ef49ff4a13652b787503f55c4e3d8eebd6e1bc6db3a6d405d8405bd7a8db7cefc64d16e0d105a468f3d33d29e5744a24c4ac43ce0eb1bf6b559aed520b91108cda2de6e2c4f14bc4f4dc58712580e07d55da8507e4d009ae72c47ddb138df3cab6cc023df2532f88fb5a4c4bd917fafde0f3134be09231c389c70bc55cb95a779615e8e0a76a2b4d943aabfde0e394c985c0cb0376930f92c5b6998ef49ff4a13652b787503f55c4e3d8eebd6e1bc6db3a6d405d8405bd7a8db7cefc64d16e0d105a468f3d33d29e5744a24c4ac43ce0eb1bf6b559aed520b91108cda2de6e2c4f14bc4f4dc58712580e07d217c8cca1aaf7ac04bab3e7b1008b966f1ed4fba3fd93a0a9d3a27127e7aa587fbcc60d548300146bdc126982a58ff5342fc41a43f83a3d2722a26645bc961894e339b953e78ab395ff2fb854247ad06d446cc2944a1aefb90573115dc198f5c1efbc22bc6d7a74e41e666a643d5f85f57fde81d2979c4e677fb533d981745cceed0fe96da6cc0593c430bbb71bcbf924f70b4547b0bb4d41c94a09a9ef1147935a5c75bb2f721fbd24ea6a9f5c9331187490ffa6d4e34e6bb30c2c54a0344724f01088fb2751a486f425362741664efb287bce66c4a544c96fa8b124d3c6b9eaca170c0b530799a6e878a57f402eb0016cf2689d55c76b2a91285e2273763f3afc5bc9398273f5338a06d>"

    suspend fun registerAndBuild(): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val (privateB64, publicB64) = generateX25519KeyPair()
            val addresses = register(publicB64)
            buildConfig(
                privateKey = privateB64,
                addressV4 = addresses.addressV4,
                addressV6 = addresses.addressV6,
            )
        }
    }

    private fun generateX25519KeyPair(): Pair<String, String> {
        val kpg = KeyPairGenerator.getInstance("X25519")
        val kp = kpg.genKeyPair()
        val pub = kp.public as java.security.interfaces.XECPublicKey
        val priv = kp.private as java.security.interfaces.XECPrivateKey
        val publicBytes = u32LE(pub.u)
        val privateBytes = priv.scalar.orElse(ByteArray(32))
        val b64 = Base64.getEncoder()
        return String(b64.encode(privateBytes)) to String(b64.encode(publicBytes))
    }

    private fun u32LE(value: BigInteger): ByteArray {
        var be = value.toByteArray()
        if (be.size > 32) be = be.copyOfRange(be.size - 32, be.size)
        if (be.size < 32) be = ByteArray(32 - be.size) + be
        be.reverse()
        return be
    }

    private class RegisteredAddresses(val addressV4: String, val addressV6: String)

    private fun register(publicKeyBase64: String): RegisteredAddresses {
        val body = JSONObject().apply {
            put("key", publicKeyBase64)
            put("install_id", "")
            put("fcm_token", "")
            put("tos", isoUtcNow())
            put("type", "Android")
            put("model", "Windows")
            put("locale", "en_US")
        }

        val conn = URI(REGISTER_URL).toURL().openConnection() as HttpURLConnection
        return try {
            conn.requestMethod = "POST"
            conn.setRequestProperty("Content-Type", "application/json")
            conn.setRequestProperty("CF-Client-Version", CF_CLIENT_VERSION)
            conn.setRequestProperty("User-Agent", CF_USER_AGENT)
            conn.connectTimeout = CONNECT_TIMEOUT_MS
            conn.readTimeout = READ_TIMEOUT_MS
            conn.doOutput = true

            conn.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }

            val code = conn.responseCode
            val text = (if (code in 200..299) conn.inputStream else conn.errorStream)
                ?.bufferedReader()?.use { it.readText() }.orEmpty()
            if (code !in 200..299) {
                val message = runCatching {
                    JSONObject(text).getJSONArray("errors").getJSONObject(0).optString("message")
                }.getOrNull().takeUnless { it.isNullOrEmpty() } ?: "HTTP $code"
                throw IOException("Cloudflare отклонил регистрацию: $message")
            }

            val addresses = JSONObject(text)
                .getJSONObject("config")
                .getJSONObject("interface")
                .getJSONObject("addresses")
            RegisteredAddresses(
                addressV4 = addresses.optString("v4").ifEmpty { "172.16.0.2" },
                addressV6 = addresses.optString("v6"),
            )
        } finally {
            conn.disconnect()
        }
    }

    fun buildConfig(privateKey: String, addressV4: String, addressV6: String): String {
        return """
            # Name = LARP
            [Interface]
            PrivateKey = $privateKey
            Address = $addressV4, $addressV6
            DNS = $WARP_DNS
            MTU = $WARP_MTU

            S1 = 0
            S2 = 0
            Jc = 5
            Jmin = 100
            Jmax = 200
            H1 = 1
            H2 = 2
            H3 = 3
            H4 = 4
            I1 = $SPECIAL_JUNK_I1

            [Peer]
            PublicKey = $WARP_PEER_PUBLIC_KEY
            AllowedIPs = 0.0.0.0/1, 128.0.0.0/1, ::/1, 8000::/1
            Endpoint = $DEFAULT_ENDPOINT
            PersistentKeepalive = $PERSISTENT_KEEPALIVE
        """.trimIndent()
    }

    private fun isoUtcNow(): String {
        val format = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US)
        format.timeZone = TimeZone.getTimeZone("UTC")
        return format.format(Date())
    }
}
```

---

## 6. Исходный код: `LarpViewModel.kt`

```kotlin
package ru.larp.desktop

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

enum class ToggleState { OFF, CHECKING, CONNECTING, ON }

data class LarpStats(
    val role: String = "—",
    val downKb: Float = 0f,
    val upKb: Float = 0f,
    val endpoint: String = "—",
    val colo: String? = null,
)

sealed interface ImportStatus {
    data class Ok(val message: String) : ImportStatus
    data class Error(val message: String) : ImportStatus
}

data class ScanState(
    val running: Boolean = false,
    val currentIndex: Int = 0,
    val totalCount: Int = 0,
    val results: Map<String, EndpointProbe> = emptyMap(),
)

class LarpViewModel(
    val scope: CoroutineScope,
    val profileStore: ProfileStore = ProfileStore(),
    val serviceTunnel: ServiceTunnel = ServiceTunnel(scope),
) {

    val profiles: StateFlow<List<Profile>> = profileStore.profilesFlow
    val activeProfileId: StateFlow<String?> = profileStore.activeIdFlow
    val warpEndpoint: StateFlow<String?> = profileStore.warpEndpointFlow
    val warpDns: StateFlow<String?> = profileStore.warpDnsFlow
    val warpDnsCustom: StateFlow<String> = profileStore.warpDnsCustomFlow

    private val _toggleState = MutableStateFlow(ToggleState.OFF)
    val toggleState: StateFlow<ToggleState> = _toggleState.asStateFlow()

    private val _stats = MutableStateFlow(LarpStats())
    val stats: StateFlow<LarpStats> = _stats.asStateFlow()

    private val _connectAttempt = MutableStateFlow(1)
    val connectAttempt: StateFlow<Int> = _connectAttempt.asStateFlow()

    private val _scanState = MutableStateFlow(ScanState())
    val scanState: StateFlow<ScanState> = _scanState.asStateFlow()

    private val _importStatus = MutableStateFlow<ImportStatus?>(null)
    val importStatus: StateFlow<ImportStatus?> = _importStatus.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun clearError() {
        _errorMessage.value = null
    }

    private var scanJob: Job? = null
    private var watchdogJob: Job? = null
    private var candidateFallbackIndex = 0
    private var currentRole: String = Roles.random()

    init {
        scope.launch {
            serviceTunnel.status.collectLatest { tunnelStatus ->
                when (tunnelStatus) {
                    is TunnelStatus.Up -> {
                        _toggleState.value = ToggleState.ON
                        _errorMessage.value = null
                        startWatchdog()
                    }
                    is TunnelStatus.Connecting -> {
                        if (_toggleState.value != ToggleState.CHECKING) {
                            _toggleState.value = ToggleState.CONNECTING
                        }
                    }
                    is TunnelStatus.Down -> {
                        _toggleState.value = ToggleState.OFF
                        watchdogJob?.cancel()
                    }
                    is TunnelStatus.Failed -> {
                        _toggleState.value = ToggleState.OFF
                        watchdogJob?.cancel()
                        _errorMessage.value = tunnelStatus.error
                        _importStatus.value = ImportStatus.Error(tunnelStatus.error)
                    }
                }
            }
        }

        scope.launch {
            serviceTunnel.stats.collectLatest { s ->
                val ep = if (s.endpoint.isNotBlank()) s.endpoint else getActiveEndpoint()
                _stats.value = LarpStats(
                    role = currentRole,
                    downKb = s.rxBytes / 1024f,
                    upKb = s.txBytes / 1024f,
                    endpoint = ep,
                    colo = s.colo,
                )
            }
        }

        scope.launch {
            if (profiles.value.isEmpty()) {
                runCatching { profileStore.ensureDefaultProfile() }
            }
        }
    }

    private fun getActiveEndpoint(): String {
        val active = profiles.value.firstOrNull { it.id == activeProfileId.value }
        if (active != null) {
            val ep = WarpEndpoints.extractEndpoint(active.text)
            if (!ep.isNullOrBlank()) return ep
        }
        return warpEndpoint.value ?: WarpRegistrar.DEFAULT_ENDPOINT
    }

    fun onToggle() {
        val current = _toggleState.value
        if (current == ToggleState.ON || current == ToggleState.CONNECTING || current == ToggleState.CHECKING) {
            _toggleState.value = ToggleState.OFF
            watchdogJob?.cancel()
            serviceTunnel.disconnect()
        } else {
            startConnection()
        }
    }

    private fun startWatchdog() {
        watchdogJob?.cancel()
        watchdogJob = scope.launch(Dispatchers.IO) {
            delay(4_000)

            var lastRx = _stats.value.downKb
            var windowStart = System.currentTimeMillis()
            var txAtWindowStart = _stats.value.upKb

            while (isActive && _toggleState.value == ToggleState.ON) {
                delay(1_000)
                val rx = _stats.value.downKb
                val tx = _stats.value.upKb
                val now = System.currentTimeMillis()

                if (rx > lastRx + 0.2f) {
                    lastRx = rx
                    windowStart = now
                    txAtWindowStart = tx
                    continue
                }

                val timePassed = now - windowStart
                val txGrown = (tx - txAtWindowStart) > 2.0f

                if (timePassed > 4_000 && txGrown) {
                    val alive = serviceTunnel.isDataChannelAlive()
                    if (alive) {
                        windowStart = now
                        txAtWindowStart = tx
                        continue
                    }

                    val active = profiles.value.firstOrNull { it.id == activeProfileId.value }
                    if (active?.source == WarpRegistrar.AUTO_SOURCE) {
                        val candidates = WarpEndpoints.CANDIDATES
                        candidateFallbackIndex = (candidateFallbackIndex + 1) % candidates.size
                        val nextEp = candidates[candidateFallbackIndex].endpoint
                        _errorMessage.value = "Узел $nextEp: переключение на живой дата-канал..."
                        selectWarpEndpoint(nextEp)
                        break
                    }
                }
            }
        }
    }

    private fun startConnection() {
        scope.launch {
            _toggleState.value = ToggleState.CHECKING
            _importStatus.value = null
            _errorMessage.value = null
            currentRole = Roles.random()

            var active = profiles.value.firstOrNull { it.id == activeProfileId.value }
            if (active == null) {
                active = runCatching { profileStore.ensureDefaultProfile() }.getOrNull()
            }
            if (active == null) {
                _toggleState.value = ToggleState.OFF
                _importStatus.value = ImportStatus.Error("Не удалось получить профиль WARP")
                return@launch
            }

            delay(350)
            _toggleState.value = ToggleState.CONNECTING

            var effectiveConf = active.text
            if (active.source == WarpRegistrar.AUTO_SOURCE) {
                val chosenEp = warpEndpoint.value
                if (!chosenEp.isNullOrBlank()) {
                    effectiveConf = WarpEndpoints.applyEndpoint(effectiveConf, chosenEp)
                }

                val chosenDns = warpDns.value
                val servers = when (chosenDns) {
                    null -> WarpDns.DEFAULT_SERVERS
                    WarpDns.CUSTOM_ID -> WarpDns.parseServers(warpDnsCustom.value) ?: WarpDns.DEFAULT_SERVERS
                    else -> WarpDns.PRESETS.firstOrNull { it.id == chosenDns }?.servers ?: WarpDns.DEFAULT_SERVERS
                }
                effectiveConf = WarpDns.applyDns(effectiveConf, servers)
            }

            _connectAttempt.value = _connectAttempt.value + 1
            serviceTunnel.connect(effectiveConf)
        }
    }

    fun setActiveProfile(id: String) {
        scope.launch {
            profileStore.setActiveId(id)
            if (_toggleState.value == ToggleState.ON) {
                serviceTunnel.disconnect()
                delay(300)
                startConnection()
            }
        }
    }

    fun renameProfile(id: String, newName: String) {
        scope.launch {
            profileStore.renameProfile(id, newName.trim())
        }
    }

    fun removeProfile(id: String) {
        scope.launch {
            val wasActive = activeProfileId.value == id
            profileStore.removeProfile(id)
            if (wasActive && _toggleState.value == ToggleState.ON) {
                serviceTunnel.disconnect()
            }
        }
    }

    fun selectWarpEndpoint(endpoint: String?) {
        scope.launch {
            profileStore.setWarpEndpoint(endpoint)
            val active = profiles.value.firstOrNull { it.id == activeProfileId.value }
            if (active?.source == WarpRegistrar.AUTO_SOURCE && _toggleState.value == ToggleState.ON) {
                serviceTunnel.disconnect()
                delay(300)
                startConnection()
            }
        }
    }

    fun selectWarpDns(id: String?) {
        scope.launch {
            profileStore.setWarpDns(id)
            val active = profiles.value.firstOrNull { it.id == activeProfileId.value }
            if (active?.source == WarpRegistrar.AUTO_SOURCE && _toggleState.value == ToggleState.ON) {
                serviceTunnel.disconnect()
                delay(300)
                startConnection()
            }
        }
    }

    fun setWarpDnsCustom(servers: String) {
        scope.launch {
            profileStore.setWarpDnsCustom(servers)
            if (warpDns.value == WarpDns.CUSTOM_ID && _toggleState.value == ToggleState.ON) {
                serviceTunnel.disconnect()
                delay(300)
                startConnection()
            }
        }
    }

    fun importConfig(rawText: String, sourceName: String): Boolean {
        val text = rawText.trim()
        if (text.isEmpty()) {
            _importStatus.value = ImportStatus.Error("Конфигурация пуста")
            return false
        }
        val hasInterface = text.contains("[Interface]", ignoreCase = true)
        val hasPeer = text.contains("[Peer]", ignoreCase = true)
        if (!hasInterface || !hasPeer) {
            _importStatus.value = ImportStatus.Error("Неверный формат: отсутствуют секции [Interface] или [Peer]")
            return false
        }

        val commentName = Regex("^[#;]\\s*Name\\s*=\\s*([^\\n]+)", RegexOption.MULTILINE)
            .find(text)?.groupValues?.get(1)?.trim()
        val name = when {
            !commentName.isNullOrBlank() -> commentName
            sourceName.isNotBlank() && !sourceName.contains("буфер") && !sourceName.contains("вручную") -> {
                sourceName.removeSuffix(".conf").removeSuffix(".conf.txt")
            }
            else -> "Туннель #${profiles.value.size + 1}"
        }

        scope.launch {
            val p = profileStore.addProfile(name = name, source = sourceName, text = text)
            profileStore.setActiveId(p.id)
            _importStatus.value = ImportStatus.Ok("Туннель «$name» добавлен")
        }
        return true
    }

    fun startEndpointScan() {
        scanJob?.cancel()
        scanJob = scope.launch(Dispatchers.IO) {
            val candidates = WarpEndpoints.CANDIDATES
            _scanState.value = ScanState(
                running = true,
                currentIndex = 0,
                totalCount = candidates.size,
                results = emptyMap(),
            )
            val res = mutableMapOf<String, EndpointProbe>()
            for ((index, candidate) in candidates.withIndex()) {
                if (!isActive) break
                _scanState.value = _scanState.value.copy(currentIndex = index + 1)
                val probe = serviceTunnel.probeCandidate(candidate.endpoint)
                res[candidate.endpoint] = probe
                _scanState.value = _scanState.value.copy(results = res.toMap())
            }
            _scanState.value = _scanState.value.copy(running = false)
        }
    }

    fun cancelEndpointScan() {
        scanJob?.cancel()
        _scanState.value = _scanState.value.copy(running = false)
    }
}
```

---

## 7. Конфигурационный файл туннеля (`C:\ProgramData\LARP\larp.conf`)

```ini
# Name = LARP
[Interface]
PrivateKey = <X25519_PRIVATE_KEY>
Address = 172.16.0.2, 2606:4700:110:8d22:8883:d9ff:dde:a054
DNS = 1.1.1.1, 8.8.8.8, 2606:4700:4700::1111, 2001:4860:4860::8888
MTU = 1280

S1 = 0
S2 = 0
Jc = 5
Jmin = 100
Jmax = 200
H1 = 1
H2 = 2
H3 = 3
H4 = 4
I1 = <b 0xc70000000108ce1bf31eec7d93360000449e227e4596ed7f75c4d35ce31880b4133107c822c6355b51f0d7c1bba96d5c210a48aca01885fed0871cfc37d59137d73b506dc013bb4a13c060ca5b04b7ae215af71e37d6e8ff1db235f9fe0c25cb8b492471054a7c8d0d6077d430d07f6e87a8699287f6e69f54263c7334a8e144a29851429bf2e350e519445172d36953e96085110ce1fb641e5efad42c0feb4711ece959b72cc4d6f3c1e83251adb572b921534f6ac4b10927167f41fe50040a75acef62f45bded67c0b45b9d655ce374589cad6f568b8475b2e8921ff98628f86ff2eb5bcce6f3ddb7dc89e37c5b5e78ddc8d93a58896e530b5f9f1448ab3b7a1d1f24a63bf981634f6183a21af310ffa52e9ddf5521561760288669de01a5f2f1a4f922e68d0592026bbe4329b654d4f5d6ace4f6a23b8560b720a5350691c0037b10acfac9726add44e7d3e880ee6f3b0d6429ff33655c297fee786bb5ac032e48d2062cd45e305e6d8d8b82bfbf0fdbc5ec09943d1ad02b0b5868ac4b24bb10255196be883562c35a713002014016b8cc5224768b3d330016cf8ed9300fe6bf39b4b19b3667cddc6e7c7ebe4437a58862606a2a66bd4184b09ab9d2cd3d3faed4d2ab71dd821422a9540c4c5fa2a9b2e6693d411a22854a8e541ed930796521f03a54254074bc4c5bca152a1723260e7d70a24d49720acc544b41359cfc252385bda7de7d05878ac0ea0343c77715e145160e6562161dfe2024846dfda3ce99068817a2418e66e4f37dea40a21251c8a034f83145071d93baadf050ca0f95dc9ce2338fb082d64fbc8faba905cec66e65c0e1f9b003c32c943381282d4ab09bef9b6813ff3ff5118623d2617867e25f0601df583c3ac51bc6303f79e68d8f8de4b8363ec9c7728b3ec5fcd5274edfca2a42f2727aa223c557afb33f5bea4f64aeb252c0150ed734d4d8eccb257824e8e090f65029a3a042a51e5cc8767408ae07d55da8507e4d009ae72c47ddb138df3cab6cc023df2532f88fb5a4c4bd917fafde0f3134be09231c389c70bc55cb95a779615e8e0a76a2b4d943aabfde0e394c985c0cb0376930f92c5b6998ef49ff4a13652b787503f55c4e3d8eebd6e1bc6db3a6d405d8405bd7a8db7cefc64d16e0d105a468f3d33d29e5744a24c4ac43ce0eb1bf6b559aed520b91108cda2de6e2c4f14bc4f4dc58712580e07d55da8507e4d009ae72c47ddb138df3cab6cc023df2532f88fb5a4c4bd917fafde0f3134be09231c389c70bc55cb95a779615e8e0a76a2b4d943aabfde0e394c985c0cb0376930f92c5b6998ef49ff4a13652b787503f55c4e3d8eebd6e1bc6db3a6d405d8405bd7a8db7cefc64d16e0d105a468f3d33d29e5744a24c4ac43ce0eb1bf6b559aed520b91108cda2de6e2c4f14bc4f4dc58712580e07d217c8cca1aaf7ac04bab3e7b1008b966f1ed4fba3fd93a0a9d3a27127e7aa587fbcc60d548300146bdc126982a58ff5342fc41a43f83a3d2722a26645bc961894e339b953e78ab395ff2fb854247ad06d446cc2944a1aefb90573115dc198f5c1efbc22bc6d7a74e41e666a643d5f85f57fde81d2979c4e677fb533d981745cceed0fe96da6cc0593c430bbb71bcbf924f70b4547b0bb4d41c94a09a9ef1147935a5c75bb2f721fbd24ea6a9f5c9331187490ffa6d4e34e6bb30c2c54a0344724f01088fb2751a486f425362741664efb287bce66c4a544c96fa8b124d3c6b9eaca170c0b530799a6e878a57f402eb0016cf2689d55c76b2a91285e2273763f3afc5bc9398273f5338a06d>

[Peer]
PublicKey = bmXOC+F1FxEMF9dyiK2H5/1SUtzH0JuVo51h2wPfgyo=
AllowedIPs = 0.0.0.0/1, 128.0.0.0/1, ::/1, 8000::/1
Endpoint = 162.159.192.1:2408
PersistentKeepalive = 25
```

---

## 8. Лог `log.bin` (ядро AmneziaWG / Wintun)

```log
[TUN] [LARP] Starting WireGuard/0.3.15 (Windows 10.0.19045; amd64)
[TUN] [LARP] Watching network interfaces
[TUN] [LARP] Resolving DNS names
[TUN] [LARP] Creating Wintun interface
[TUN] [LARP] Using existing driver 0.14
[TUN] [LARP] Creating adapter
[TUN] [LARP] Using Wintun/0.14
[TUN] [LARP] Enabling firewall rules
[TUN] [LARP] Setting device v6 addresses
[TUN] [LARP] MTU updated: 1280
[TUN] [LARP] Setting device v4 addresses
[TUN] [LARP] Listening for UAPI requests
[TUN] [LARP] Startup complete
[TUN] [LARP] peer(bmXO…fgyo) - Received handshake response
```
Кольцевой лог ядра подтверждает:
- Инициализация драйвера Wintun 0.14 прошла успешно.
- Брандмауэр WFP включён без ошибок.
- Ответ handshake от пира (`bmXO…fgyo`) получен.
- Но далее полезный трафик не проходит: `rx` остаётся на 92 байтах, а `tx` продолжает расти.
