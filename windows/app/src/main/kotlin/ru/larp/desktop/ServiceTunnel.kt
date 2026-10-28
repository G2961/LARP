package ru.larp.desktop

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.util.concurrent.TimeUnit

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

/**
 * Туннель на Windows = служба LARP поверх официального tunnel.dll
 * (AmneziaWG for Windows). Служба создаётся один раз, дальше тумблер
 * только start/stop. Конфиг перечитывается службой при каждом старте.
 */
class ServiceTunnel(private val scope: CoroutineScope) {

    private val operationMutex = Mutex()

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

    /** Одна попытка подключения: свой эндпоинт (для логов/UI) и готовый конфиг. */
    data class ConnectAttempt(val endpoint: String?, val conf: String)

    /**
     * Запускает службу и ждёт РЕАЛЬНЫЙ handshake. «Up» выставляется только после
     * него; если за [handshakeTimeoutMs] ответа нет, служба перезапускается со
     * следующим конфигом (install-скрипт сам делает stop перед start, отдельный
     * disconnect не нужен). Возвращает удачную попытку или null (статус Failed).
     */
    suspend fun connectWithFallback(
        attempts: List<ConnectAttempt>,
        handshakeTimeoutMs: Long = 7_000,
        onAttempt: (Int, ConnectAttempt) -> Unit = { _, _ -> },
    ): ConnectAttempt? = withContext(Dispatchers.IO) {
        operationMutex.withLock {
            traceJob?.cancel()
            _status.value = TunnelStatus.Connecting
            // чистим устаревшую статистику прошлой сессии
            lastGoodStats = TunnelStats()
            _stats.value = TunnelStats()
            detectedColo = null
            var winner: ConnectAttempt? = null
            var failure: String? = null
            try {
                val conflicts = findConflictingTunnels()
                if (conflicts.isNotEmpty()) {
                    error("Обнаружен другой активный VPN (${conflicts.first()}). Отключите его в клиенте AmneziaWG/WireGuard перед запуском LARP, иначе они зацикливают трафик друг через друга.")
                }
                val assets = resolveAssets()
                    ?: error("Не найдены файлы туннеля (larp-helper.exe, tunnel.dll, wintun.dll) — переустанови приложение.")
                for ((i, attempt) in attempts.withIndex()) {
                    ensureActive()
                    onAttempt(i, attempt)
                    val sinceSec = System.currentTimeMillis() / 1000
                    startService(attempt.conf, assets)
                    if (waitHandshake(sinceSec, handshakeTimeoutMs)) {
                        winner = attempt
                        break
                    }
                }
                if (winner == null) {
                    stopService()
                    failure = "Нет ответа от узла WARP (handshake не пришёл ни на одном из портов). Возможно, UDP режется провайдером."
                }
            } catch (t: kotlinx.coroutines.CancellationException) {
                throw t
            } catch (t: Throwable) {
                failure = t.message ?: "Не удалось запустить туннель"
                withContext(NonCancellable) { runCatching { stopService() } }
            }
            if (winner != null) {
                _status.value = TunnelStatus.Up
            } else if (failure != null) {
                _status.value = TunnelStatus.Failed(failure)
            }
            winner
        }
    }

    /** Ждёт handshake, случившийся ПОСЛЕ [sinceSec]. Сам подталкивает трафик, т.к. WG хэндшейкится лишь при первом пакете. */
    private suspend fun waitHandshake(sinceSec: Long, timeoutMs: Long): Boolean = coroutineScope {
        val deadline = System.currentTimeMillis() + timeoutMs
        val kick = launch(Dispatchers.IO) {
            delay(800)
            val colo = fetchColo()
            ensureActive()
            colo?.let { detectedColo = it }
        }
        try {
            while (System.currentTimeMillis() < deadline) {
                if (!queryServiceRunning()) return@coroutineScope false
                val s = readStats()
                _stats.value = s.copy(colo = detectedColo)
                if (s.lastHandshakeSec >= sinceSec - 2) return@coroutineScope true
                delay(400)
            }
            false
        } finally {
            kick.cancel()
        }
    }

    private suspend fun startService(confText: String, assets: Path) {
        Files.createDirectories(programData)
        Files.write(confPath, confText.toByteArray(Charsets.UTF_8))


        // install.ps1: идемпотентная установка и запуск службы.
        // binPath регистрируем БЕЗ кавычек — в C:\ProgramData\LARP нет
        // пробелов, а экранированные кавычки в ImagePath раньше
        // ломали регистрацию (событие 7024, ошибка 2).
        // binPath обновляем ВСЕГДА: раньше служба создавалась один раз
        // и навсегда оставалась со старыми флагами/путями.
        fun q(s: Any): String = s.toString().replace("'", "''")
        val script = buildString {
            append("\$ErrorActionPreference = 'Stop'\n")
            append("Start-Transcript -Path '").append(q(installLog)).append("' -Force | Out-Null\n")
            append("New-Item -ItemType Directory -Force -Path '").append(q(binDir)).append("' | Out-Null\n")
            append(serviceStopScript())
            append("Remove-Item '").append(q(statsPath)).append("' -Force -ErrorAction SilentlyContinue\n")
            for (f in listOf("larp-helper.exe", "tunnel.dll", "wintun.dll")) {
                append("Copy-Item '").append(q(assets.resolve(f))).append("' '")
                    .append(q(binDir)).append("\\").append(f).append("' -Force\n")
            }
            append("if (-not ((Test-Path '").append(q(binDir.resolve("larp-helper.exe")))
                .append("') -and (Test-Path '").append(q(binDir.resolve("tunnel.dll")))
                .append("') -and (Test-Path '").append(q(binDir.resolve("wintun.dll")))
                .append("'))) { Stop-Transcript; exit 1 }\n")
            append("\$bin = '").append(q(binDir)).append("\\larp-helper.exe -confFile ")
                .append(q(confPath)).append(" -name LARP -stats ")
                .append(q(statsPath)).append(" -log ").append(q(helperLog)).append("'\n")
            append("if (Get-Service LARP -ErrorAction SilentlyContinue) {\n")
            append("  sc.exe config LARP binPath= \$bin | Out-Null\n")
            append("} else {\n")
            append("  sc.exe create LARP binPath= \$bin DisplayName= 'LARP Tunnel' start= demand | Out-Null\n")
            append("}\n")
            append("if (\$LASTEXITCODE -ne 0) { Stop-Transcript; exit 1 }\n")
            append("sc.exe sidtype LARP unrestricted | Out-Null\n")
            append("if (\$LASTEXITCODE -ne 0) { Stop-Transcript; exit 1 }\n")
            append("try { Start-Service LARP -ErrorAction Stop } catch {\n")
            append("  if (-not (Get-Service LARP | Where-Object { \$_.Status -eq 'Running' })) {\n")
            append("    Stop-Transcript; exit 1\n")
            append("  }\n")
            append("}\n")
            append("Stop-Transcript\n")
            append("exit 0\n")
        }
        Files.writeString(installScript, script)

        // Выполняем ТЕКСТ скрипта напрямую через -EncodedCommand:
        // -File ломался о кавычки пути, а exit-коды вызванного через
        // "& script.ps1" файла до хоста не доезжали. "exit N" на
        // верхнем уровне -Command хост возвращает честно.
        val output = runElevatedScript(script, 90)
        if (output.exit != 0) {
            error("Установка службы не удалась (exit=${output.exit}). ${output.text.take(500)}")
        }
        kotlin.coroutines.coroutineContext.ensureActive()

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
            val query = runCatching {
                val shell = ProcessBuilder("sc.exe", "query", "LARP").redirectErrorStream(true).start()
                shell.inputStream.bufferedReader().readText().also { shell.waitFor() }
            }.getOrDefault("")
            val tail = readTextTail(installLog, 15) + "\n" +
                readTextTail(helperLog, 15) + "\n" + query
            error("Служба LARP не перешла в Running за 45с. ${tail.take(1500)}")
        }
    }

    suspend fun disconnect() = withContext(Dispatchers.IO) {
        operationMutex.withLock {
            withContext(NonCancellable) {
                traceJob?.cancel()
                try {
                    stopService()
                    detectedColo = null
                    lastGoodStats = TunnelStats()
                    _stats.value = TunnelStats()
                    _status.value = TunnelStatus.Down
                } catch (t: Throwable) {
                    _status.value = TunnelStatus.Failed(t.message ?: "Не удалось остановить туннель")
                }
            }
        }
    }

    /** SCM может сообщить Stopped раньше, чем helper удалит маршруты и освободит DLL. */
    private fun serviceStopScript(): String = """
        ${'$'}svc = Get-Service LARP -ErrorAction SilentlyContinue
        ${'$'}servicePid = (Get-CimInstance Win32_Service -Filter "Name='LARP'" -ErrorAction Stop).ProcessId
        ${'$'}serviceProcess = if (${'$'}servicePid) { Get-Process -Id ${'$'}servicePid -ErrorAction SilentlyContinue } else { ${'$'}null }
        if (${'$'}svc -and ${'$'}svc.Status -ne 'Stopped') {
            if (${'$'}serviceProcess) { ${'$'}null = ${'$'}serviceProcess.Handle }
            Stop-Service LARP -Force -ErrorAction Stop
            ${'$'}svc.WaitForStatus([System.ServiceProcess.ServiceControllerStatus]::Stopped, [TimeSpan]::FromSeconds(45))
        }
        if (${'$'}serviceProcess -and -not ${'$'}serviceProcess.HasExited -and -not ${'$'}serviceProcess.WaitForExit(15000)) {
            throw 'Процесс службы LARP не завершился после остановки'
        }
    """.trimIndent() + "\n"

    private fun stopService() {
        val script = "\$ErrorActionPreference = 'Stop'\n" + serviceStopScript() +
            "Remove-Item '${statsPath.toString().replace("'", "''")}' -Force -ErrorAction SilentlyContinue\nexit 0"
        val output = runElevatedScript(script, 90)
        if (output.exit != 0) {
            error("Остановка службы не удалась (exit=${output.exit}). ${output.text.take(500)}")
        }
    }

    private fun startPoll() {
        pollJob = scope.launch(Dispatchers.IO) {
            while (isActive) {
                // Опрос и публикация статуса тоже входят в ту же критическую секцию.
                if (operationMutex.tryLock()) {
                    try { refreshOnce() } finally { operationMutex.unlock() }
                }
                delay(1_000)
            }
        }
    }

    private fun refreshOnce() {
        val running = queryServiceRunning()
        val s = if (running) readStats() else {
            lastGoodStats = TunnelStats()
            TunnelStats()
        }
        if (_status.value !is TunnelStatus.Failed) {
            val wasUp = _status.value is TunnelStatus.Up
            _status.value = when {
                !running -> TunnelStatus.Down
                s.lastHandshakeSec > 0 -> TunnelStatus.Up
                else -> TunnelStatus.Connecting
            }
            if (_status.value is TunnelStatus.Up && !wasUp) {
                checkColoTrace()
            } else if (!running && wasUp) {
                detectedColo = null
            }
        }
        _stats.value = s.copy(colo = detectedColo)
    }

    private fun checkColoTrace() {
        traceJob?.cancel()
        traceJob = scope.launch(Dispatchers.IO) {
            delay(1_200) // даем туннелю устояться
            for (attempt in 1..3) {
                val colo = fetchColo()
                ensureActive()
                if (colo != null) {
                    operationMutex.withLock {
                        ensureActive()
                        if (_status.value is TunnelStatus.Up) {
                            detectedColo = colo
                            _stats.value = _stats.value.copy(colo = colo)
                        }
                    }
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
            "Get-Service | Where-Object { (\$_.Name -like 'AmneziaWGTunnel$*' -or \$_.Name -like 'WireGuardTunnel$*') -and \$_.Status -eq 'Running' } | Select-Object -ExpandProperty DisplayName"
        ).redirectErrorStream(true).start()
        val lines = p.inputStream.bufferedReader().readLines()
            .map { it.trim() }
            .filter { it.isNotEmpty() && !it.contains("LARP") }
        p.waitFor(2, TimeUnit.SECONDS)
        lines
    }.getOrDefault(emptyList())

    /** Элевация: скрипт выполняется в повышенном powershell через -EncodedCommand. */
    private fun runElevatedScript(script: String, timeoutSec: Long): Output {
        val encoded = java.util.Base64.getEncoder()
            .encodeToString(script.toByteArray(Charsets.UTF_16LE))
        // -Wait -PassThru + exit: без них exit-код дочернего процесса
        // терялся и установка всегда выглядела успешной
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

    private fun runElevatedText(path: String): String = runCatching {
        Files.readString(Paths.get(path))
    }.getOrDefault("")

    private fun readTextTail(path: Path, lines: Int): String = runCatching {
        Files.readAllLines(path).takeLast(lines).joinToString("\n")
    }.getOrDefault("")

    private class Output(val exit: Int, val text: String)

    /** Папка с бинарниками туннеля: рядом с exe приложения или его родителем. */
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
        val found = candidates.firstOrNull { dir ->
            Files.isRegularFile(dir.resolve("larp-helper.exe")) &&
                Files.isRegularFile(dir.resolve("tunnel.dll")) &&
                Files.isRegularFile(dir.resolve("wintun.dll"))
        }
        if (found == null) {
            println("LARP: файлы туннеля не найдены, проверял: ${candidates.joinToString(", ")}")
        }
        return found
    }
}
