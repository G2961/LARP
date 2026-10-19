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
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.Socket
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.util.Base64

sealed interface TunnelStatus {
    data object Down : TunnelStatus
    data object Connecting : TunnelStatus
    data object Up : TunnelStatus
    data class Failed(val error: String) : TunnelStatus
}

data class EngineStats(
    val rxBytes: Long = 0L,
    val txBytes: Long = 0L,
    val lastHandshakeSec: Long = -1L,
    val endpoint: String = "—",
)

/**
 * Контроллер движка larp-engine.exe: запуск с повышением прав (UAC через
 * PowerShell + EncodedCommand), ожидание TCP-API, статистика через UAPI
 * "get=1", остановка через "quit=1" с эскалацией до Stop-Process.
 *
 * Важно: повышенная оболочка живёт, пока работает движок, — на её выводе
 * нельзя блокироваться, успех определяем по появлению TCP-API.
 */
class EngineController(private val scope: CoroutineScope) {

    private val apiAddr = "127.0.0.1:58700"

    private val _status = MutableStateFlow<TunnelStatus>(TunnelStatus.Down)
    val status: StateFlow<TunnelStatus> = _status.asStateFlow()

    private val _stats = MutableStateFlow(EngineStats())
    val stats: StateFlow<EngineStats> = _stats.asStateFlow()

    private var pollJob: Job? = null

    fun connect(confText: String) {
        if (_status.value !is TunnelStatus.Down && _status.value !is TunnelStatus.Failed) return
        _status.value = TunnelStatus.Connecting
        scope.launch(Dispatchers.IO) {
            try {
                Store.ensureDirs()
                Files.write(Store.confPath, confText.toByteArray(Charsets.UTF_8))

                val exe = resolveEngine()
                    ?: error("larp-engine.exe не найден. Положи его в %APPDATA%\\LARP\\engine или рядом с приложением (см. README).")

                val logPath = Paths.get(System.getenv("APPDATA") ?: ".", "LARP", "engine.log")
                runCatching { Files.deleteIfExists(logPath) }

                // UAC-элевация: команда движка уходит через -EncodedCommand
                // (base64 UTF-16LE) — вложенные кавычки не ломаются. Редирект
                // вывода в лог делает сама повышенная оболочка (*>).
                fun q(s: Any): String = s.toString().replace("'", "''")
                val inner = "& '${q(exe)}' -conf '${q(Store.confPath)}' -name LARP -api $apiAddr *> '${q(logPath)}'"
                val encoded = Base64.getEncoder().encodeToString(inner.toByteArray(Charsets.UTF_16LE))
                val ps = "Start-Process powershell -Verb RunAs -WindowStyle Hidden -ArgumentList " +
                    "'-NoProfile','-EncodedCommand','$encoded'"
                val shell = ProcessBuilder(
                    "powershell", "-NoProfile", "-Command",
                    "[Console]::OutputEncoding=[Text.Encoding]::UTF8; " + ps,
                ).redirectErrorStream(true).start()

                // Ждём появления TCP-API. Если оболочка умерла раньше — движок
                // упал (или UAC отклонили): забираем её вывод для диагностики.
                var apiUp = false
                var shellDied = false
                var shellOutput = ""
                val deadline = System.currentTimeMillis() + 20_000
                while (System.currentTimeMillis() < deadline) {
                    if (apiRequest("get=1\n\n") != null) {
                        apiUp = true
                        break
                    }
                    if (!shell.isAlive) {
                        shellDied = true
                        shellOutput = shell.inputStream.bufferedReader().readText()
                        break
                    }
                    delay(250)
                    if (_status.value !is TunnelStatus.Connecting) return@launch
                }
                if (!apiUp && _status.value is TunnelStatus.Connecting) {
                    val logTail = runCatching {
                        Files.readAllLines(logPath).takeLast(8).joinToString("\n")
                    }.getOrNull()?.takeIf { it.isNotBlank() }
                    error(
                        buildString {
                            append(if (shellDied) "Движок завершился с ошибкой." else "Движок не поднялся за 20с.")
                            shellOutput.takeIf { it.isNotBlank() }?.let { append(" Вывод: ").append(it.take(400)) }
                            logTail?.let { append(" Лог: ").append(it) }
                        },
                    )
                }

                _status.value = TunnelStatus.Up
                startStatsPoll()
            } catch (t: Throwable) {
                if (_status.value is TunnelStatus.Connecting) {
                    _status.value = TunnelStatus.Failed(t.message ?: "Не удалось запустить движок")
                }
            }
        }
    }

    fun disconnect() {
        scope.launch(Dispatchers.IO) {
            apiRequest("quit=1\n\n")
            // Если движок не ответил (завис) — добиваем процессом с повышением.
            delay(500)
            if (apiRequest("get=1\n\n") != null) {
                val stop = "Stop-Process -Name larp-engine -Force -ErrorAction SilentlyContinue"
                val encoded = Base64.getEncoder().encodeToString(stop.toByteArray(Charsets.UTF_16LE))
                val ps = "Start-Process powershell -Verb RunAs -WindowStyle Hidden -ArgumentList " +
                    "'-NoProfile','-EncodedCommand','$encoded'"
                runCatching {
                    ProcessBuilder("powershell", "-NoProfile", "-Command", ps)
                        .redirectErrorStream(true)
                        .start()
                        .waitFor()
                }
            }
            stopStatsPoll()
            _status.value = TunnelStatus.Down
            _stats.value = EngineStats()
        }
    }

    /** Синхронная остановка при закрытии окна приложения. */
    fun shutdownSync() {
        runCatching { apiRequest("quit=1\n\n") }
    }

    private fun startStatsPoll() {
        stopStatsPoll()
        pollJob = scope.launch(Dispatchers.IO) {
            var failures = 0
            while (isActive && _status.value is TunnelStatus.Up) {
                val dump = apiRequest("get=1\n\n")
                if (dump != null) {
                    failures = 0
                    _stats.value = parseDump(dump)
                } else {
                    failures++
                    if (failures >= 5) {
                        stopStatsPoll()
                        _status.value = TunnelStatus.Failed("Движок перестал отвечать — туннель отключён.")
                        _stats.value = EngineStats()
                        return@launch
                    }
                }
                delay(1_000)
            }
        }
    }

    private fun stopStatsPoll() {
        pollJob?.cancel()
        pollJob = null
    }

    /** Запрос к TCP-API движка. null — движок не ответил. */
    private fun apiRequest(request: String): String? = runCatching {
        val loopback = InetAddress.getByAddress(byteArrayOf(127, 0, 0, 1))
        Socket().use { socket ->
            socket.connect(InetSocketAddress(loopback, apiAddr.substringAfter(':').toInt()), 1_500)
            socket.soTimeout = 2_000
            socket.getOutputStream().write(request.toByteArray(Charsets.US_ASCII))
            socket.getOutputStream().flush()
            val text = socket.getInputStream().bufferedReader().readText()
            text.ifEmpty { null }
        }
    }.getOrNull()

    private fun parseDump(dump: String): EngineStats {
        var rx = 0L
        var tx = 0L
        var handshake = -1L
        var endpoint = "—"
        for (line in dump.lines()) {
            val idx = line.indexOf('=')
            if (idx <= 0) continue
            val key = line.substring(0, idx)
            val value = line.substring(idx + 1)
            when (key) {
                "rx_bytes" -> rx = value.toLongOrNull() ?: rx
                "tx_bytes" -> tx = value.toLongOrNull() ?: tx
                "last_handshake_time_sec" -> handshake = value.toLongOrNull() ?: handshake
                "endpoint" -> if (value.isNotBlank() && endpoint == "—") endpoint = value
            }
        }
        return EngineStats(rx, tx, handshake, endpoint)
    }

    /** Где искать движок: env, %APPDATA%, рядом с собственным exe, папка разработки. */
    private fun resolveEngine(): Path? {
        val candidates = buildList {
            System.getenv("LARP_ENGINE")?.let { add(Paths.get(it)) }
            System.getenv("APPDATA")?.let { add(Paths.get(it, "LARP", "engine", "larp-engine.exe")) }
            ProcessHandle.current().info().command().ifPresent { cmd ->
                val dir = Paths.get(cmd).toAbsolutePath().parent
                add(dir.resolve("engine").resolve("larp-engine.exe"))
                dir.parent?.let { add(it.resolve("engine").resolve("larp-engine.exe")) }
            }
            System.getProperty("jpackage.app-dir")?.let { add(Paths.get(it, "engine", "larp-engine.exe")) }
            add(Paths.get("..", "engine", "larp-engine.exe").toAbsolutePath().normalize())
            add(Paths.get("engine", "larp-engine.exe").toAbsolutePath().normalize())
        }
        return candidates.firstOrNull { Files.isRegularFile(it) }
    }
}
