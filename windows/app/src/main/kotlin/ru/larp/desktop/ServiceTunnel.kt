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
import java.nio.file.StandardOpenOption
import java.time.Instant
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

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
    private var lastProtocolStats = TunnelStats()
    private var engineWarmedUp = false
    private val handshakeWaiter = HandshakeWaiter()
    private val uapiStats = NativeUapiStats()
    private val interfaceTraffic = WindowsInterfaceTraffic()
    private val payloadAccounting = PayloadTrafficAccounting()
    private val endpointAliases = ObservedEndpointAliases()
    private val logLock = Any()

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
     * Одна команда подключения: готовность UAPI, handshake, до двух проходов
     * по исходным конфигам. На холодном движке handshake получает до 15с;
     * установка/готовность службы не съедает его бюджет. HTTP не является
     * условием подключения. Возвращает удачную попытку или окончательный Failed.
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
            lastProtocolStats = TunnelStats()
            payloadAccounting.reset(interfaceTraffic.read(includeInactive = true))
            _stats.value = TunnelStats()
            detectedColo = null
            var winner: ConnectAttempt? = null
            var failure: String? = null
            var startRequested = false
            var lastResult = HandshakeResult.HANDSHAKE_TIMEOUT
            val operationStart = System.nanoTime()
            connectionLog("connect begin candidates=${attempts.size} cold=${!engineWarmedUp}")
            try {
                val conflicts = findConflictingTunnels()
                if (conflicts.isNotEmpty()) {
                    error("Обнаружен другой активный VPN (${conflicts.first()}). Отключите его в клиенте AmneziaWG/WireGuard перед запуском LARP, иначе они зацикливают трафик друг через друга.")
                }
                connectionLog("preflight finished afterMs=${TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - operationStart)}")
                val assets = resolveAssets()
                    ?: error("Не найдены файлы туннеля (larp-helper.exe, tunnel.dll, wintun.dll) — переустанови приложение.")
                winner = runConnectionAttempts(
                    attempts = attempts,
                    onAttempt = { index, attempt ->
                        val endpoint = attempt.endpoint ?: WarpEndpoints.extractEndpoint(attempt.conf) ?: "unknown"
                        connectionLog("attempt=${index + 1}/${attempts.size * 2} endpoint=$endpoint")
                        onAttempt(index, attempt)
                    },
                    startAndWait = { attempt ->
                        lastGoodStats = TunnelStats()
                        lastProtocolStats = TunnelStats()
                        payloadAccounting.reset(interfaceTraffic.read(includeInactive = true))
                        _stats.value = TunnelStats()
                        detectedColo = null
                        val sinceSec = System.currentTimeMillis() / 1000
                        startRequested = true
                        try {
                            startService(attempt.conf, assets)
                        } catch (t: RetryableTunnelStartException) {
                            connectionLog("service start failed: ${t.message}")
                            throw t
                        }
                        val cold = !engineWarmedUp
                        val budget = if (cold) maxOf(handshakeTimeoutMs, 15_000) else handshakeTimeoutMs
                        waitHandshake(sinceSec, budget, if (cold) 30_000 else 10_000, if (cold) 0 else 5_000)
                    },
                    onResult = { index, attempt, result ->
                        lastResult = result
                        endpointAliases.record(attempt.endpoint, lastProtocolStats.endpoint)
                        connectionLog("attempt=${index + 1} result=$result resolvedEndpoint=${lastProtocolStats.endpoint} handshakeSec=${lastProtocolStats.lastHandshakeSec} wireRx=${lastProtocolStats.rxBytes} wireTx=${lastProtocolStats.txBytes} payloadRx=${lastGoodStats.rxBytes} payloadTx=${lastGoodStats.txBytes} elapsedMs=${TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - operationStart)}")
                    },
                )
                if (winner == null) {
                    stopService()
                    failure = when (lastResult) {
                        HandshakeResult.ENGINE_TIMEOUT -> "Движок туннеля не подготовился после повторных попыток. Подробности в журнале connection.log."
                        HandshakeResult.START_FAILED, HandshakeResult.SERVICE_STOPPED -> "Служба туннеля не смогла запуститься после повторных попыток. Проверьте конфигурацию и журнал connection.log."
                        else -> "VPN-узел не ответил после повторных попыток (handshake не пришёл). Возможно, UDP блокируется провайдером."
                    }
                } else {
                    ensureActive()
                    _status.value = TunnelStatus.Up
                    checkColoTrace()
                }
            } catch (t: kotlinx.coroutines.CancellationException) {
                connectionLog("connect cancelled")
                if (startRequested) withContext(NonCancellable) { runCatching { stopService() } }
                _status.value = TunnelStatus.Down
                throw t
            } catch (t: Throwable) {
                winner = null
                failure = t.message ?: "Не удалось запустить туннель"
                connectionLog("connect error: $failure")
                if (startRequested) withContext(NonCancellable) { runCatching { stopService() } }
            }
            if (failure != null) {
                _status.value = TunnelStatus.Failed(failure)
            }
            connectionLog("connect finished status=${_status.value}")
            winner
        }
    }

    /** Wait for fresh UAPI before starting the handshake timer and the original traffic probe. */
    private suspend fun waitHandshake(sinceSec: Long, timeoutMs: Long, engineReadyTimeoutMs: Long, retryGraceMs: Long): HandshakeResult = coroutineScope {
        val started = System.nanoTime()
        var kick: Job? = null
        var directUapi = false
        val activeProbe = AtomicReference<java.net.HttpURLConnection?>()
        try {
            handshakeWaiter.await(
                sinceSec = sinceSec,
                handshakeTimeoutMs = timeoutMs,
                engineReadyTimeoutMs = engineReadyTimeoutMs,
                retryGraceMs = retryGraceMs,
                onSoftRetry = {
                    connectionLog("handshake delayed; soft retry same session endpoint=${lastProtocolStats.endpoint} graceMs=$retryGraceMs wireRx=${lastProtocolStats.rxBytes} wireTx=${lastProtocolStats.txBytes}")
                },
                observe = {
                    val running = queryServiceRunning()
                    val direct = if (running) uapiStats.read() else null
                    if (direct != null) directUapi = true
                    StartupObservation(running, direct ?: if (running) readCurrentStats() else null)
                },
                onStats = { stats ->
                    lastProtocolStats = stats
                    lastGoodStats = payloadStats(stats, readCurrentStats())
                    _stats.value = lastGoodStats.copy(colo = detectedColo)
                },
                onReady = {
                    engineWarmedUp = true
                    connectionLog("engine ready source=${if (directUapi) "uapi" else "stats.txt"} afterMs=${TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - started)} handshakeBudgetMs=$timeoutMs")
                    kick = launch(Dispatchers.IO) {
                        delay(800)
                        while (isActive) {
                            val colo = fetchColo(activeProbe)
                            ensureActive()
                            colo?.let { detectedColo = it }
                            delay(1_200)
                        }
                    }
                },
            )
        } finally {
            kick?.cancel()
            runCatching { activeProbe.getAndSet(null)?.disconnect() }
        }
    }

    private suspend fun startService(confText: String, assets: Path) {
        Files.createDirectories(programData)
        val command = serviceCommand()
        val reusable = WindowsTunnelService.openReusable(command, ::connectionLog)
        if (reusable != null) {
            try {
                reusable.use { session ->
                    if (installedAssetsMatch(assets, binDir)) {
                        connectionLog("start path=native-reuse (installed binaries unchanged)")
                        session.stopAndWait()
                        payloadAccounting.reset(interfaceTraffic.read(includeInactive = true))
                        Files.write(confPath, confText.toByteArray(Charsets.UTF_8))
                        Files.deleteIfExists(statsPath)
                        session.startAndWait()
                        connectionLog("service running")
                        return
                    }
                }
            } catch (t: com.sun.jna.platform.win32.Win32Exception) {
                if (t.errorCode != 5) throw t
                connectionLog("native start access denied operation=${(t as? NativeServiceFailure)?.operation ?: "unknown"} detail=${t.message}; using existing UAC path")
            }
        }
        connectionLog("start path=installer/UAC (setup, changed binaries or missing native permissions)")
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
            append("    Stop-Transcript; exit 2\n")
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
        if (output.exit == 2) {
            throw RetryableTunnelStartException("Служба не запустилась. ${readTextTail(installLog, 8)}")
        }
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
            throw RetryableTunnelStartException("Служба LARP не перешла в Running за 45с. ${tail.take(1500)}")
        }
        connectionLog("service running")
    }

    suspend fun disconnect() = withContext(Dispatchers.IO) {
        operationMutex.withLock {
            withContext(NonCancellable) {
                traceJob?.cancel()
                connectionLog("disconnect requested")
                try {
                    stopService()
                    detectedColo = null
                    lastGoodStats = TunnelStats()
                    lastProtocolStats = TunnelStats()
                    payloadAccounting.reset()
                    _stats.value = TunnelStats()
                    _status.value = TunnelStatus.Down
                    connectionLog("disconnect completed")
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

    private suspend fun stopService() {
        val reusable = WindowsTunnelService.openReusable(serviceCommand(), ::connectionLog)
        if (reusable != null) {
            try {
                reusable.use { session ->
                    session.stopAndWait()
                    Files.deleteIfExists(statsPath)
                    return
                }
            } catch (t: com.sun.jna.platform.win32.Win32Exception) {
                if (t.errorCode != 5) throw t
                connectionLog("native stop access denied operation=${(t as? NativeServiceFailure)?.operation ?: "unknown"} detail=${t.message}; using existing UAC path")
            }
        }
        val script = "\$ErrorActionPreference = 'Stop'\n" + serviceStopScript() +
            "Remove-Item '${statsPath.toString().replace("'", "''")}' -Force -ErrorAction SilentlyContinue\nexit 0"
        val output = runElevatedScript(script, 90)
        if (output.exit != 0) {
            error("Остановка службы не удалась (exit=${output.exit}). ${output.text.take(500)}")
        }
    }

    private fun startPoll() {
        pollJob = scope.launch(Dispatchers.IO) {
            pollTunnel(
                refresh = {
                    // Status and counters belong to the same lifecycle transaction.
                    if (operationMutex.tryLock()) {
                        try { refreshOnce() } finally { operationMutex.unlock() }
                    }
                },
                onFailure = { connectionLog("service poll failed; retrying: ${it.message}") },
            )
        }
    }

    private fun refreshOnce() {
        val running = queryServiceRunning()
        val s = if (running) readStats() else {
            lastGoodStats = TunnelStats()
            lastProtocolStats = TunnelStats()
            payloadAccounting.reset()
            detectedColo = null
            traceJob?.cancel()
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

    private fun fetchTrace(activeProbe: AtomicReference<java.net.HttpURLConnection?>? = null): String? = runCatching {
        val conn = java.net.URI("https://1.1.1.1/cdn-cgi/trace").toURL().openConnection() as java.net.HttpURLConnection
        activeProbe?.set(conn)
        try {
            conn.connectTimeout = 3_000
            conn.readTimeout = 3_000
            conn.requestMethod = "GET"
            if (conn.responseCode in 200..299) {
                conn.inputStream.bufferedReader().use { it.readText() }
            } else null
        } finally {
            activeProbe?.compareAndSet(conn, null)
            conn.disconnect()
        }
    }.getOrNull()

    private fun fetchColo(activeProbe: AtomicReference<java.net.HttpURLConnection?>? = null): String? = fetchTrace(activeProbe)?.let { text ->
        Regex("^colo=(\\w+)$", RegexOption.MULTILINE).find(text)?.groupValues?.get(1)
    }

    /** LIGHT: TCP reachability for idle tunnels. FULL: real application data
     * must flow — a handshake-capable endpoint may still drop payload, and a
     * TCP handshake alone cannot prove that large packets survive.
     */
    internal suspend fun isDataChannelAlive(level: ProbeLevel): Boolean = withContext(Dispatchers.IO) {
        val before = _stats.value
        val local = runCatching { tunnelProbeIpv4(Files.readString(confPath)) }.getOrNull()
        if (local == null) {
            connectionLog("data probe level=$level unavailable: no numeric tunnel IPv4 source")
            return@withContext false
        }
        val results = mutableListOf<String>()
        val targets = listOf("1.1.1.1", "1.0.0.1")
        if (level == ProbeLevel.LIGHT) {
            for (host in targets) {
                ensureActive()
                val reachable = runCatching {
                    java.net.Socket(java.net.Proxy.NO_PROXY).use { socket ->
                        socket.bind(java.net.InetSocketAddress(java.net.InetAddress.getByName(local), 0))
                        socket.connect(java.net.InetSocketAddress(java.net.InetAddress.getByName(host), 443), 1500)
                    }
                    true
                }.getOrDefault(false)
                results += "$host:443=$reachable"
                if (reachable) {
                    connectionLog("data probe level=LIGHT reachable source=$local targets=${results.joinToString(",")}")
                    return@withContext true
                }
            }
        } else {
            for (host in targets) {
                ensureActive()
                val bytes = httpGetThroughTunnel(local, host, minBytes = 2048)
                results += "$host:80bytes=$bytes"
                if (bytes >= 2048) {
                    connectionLog("data probe level=FULL reachable source=$local targets=${results.joinToString(",")} payloadRx=${before.rxBytes}->${_stats.value.rxBytes}")
                    return@withContext true
                }
            }
        }
        connectionLog("data probe level=$level failed source=$local targets=${results.joinToString(",")} payloadRx=${before.rxBytes}->${_stats.value.rxBytes} payloadTx=${before.txBytes}->${_stats.value.txBytes}")
        false
    }

    /** Plain HTTP GET bound to the tunnel address, no DNS and no proxy. Stops
     * after [minBytes] and returns whatever arrived, so the log distinguishes
     * total loss from partial (large-packet) loss.
     */
    private fun httpGetThroughTunnel(source: String, host: String, minBytes: Int): Int = runCatching {
        var total = 0
        java.net.Socket(java.net.Proxy.NO_PROXY).use { socket ->
            socket.soTimeout = 2500
            socket.bind(java.net.InetSocketAddress(java.net.InetAddress.getByName(source), 0))
            socket.connect(java.net.InetSocketAddress(java.net.InetAddress.getByName(host), 80), 1500)
            socket.getOutputStream().apply {
                write("GET / HTTP/1.1\r\nHost: $host\r\nConnection: close\r\nUser-Agent: larp-probe\r\n\r\n".toByteArray(Charsets.US_ASCII))
                flush()
            }
            val input = socket.getInputStream()
            val buffer = ByteArray(4096)
            while (total < minBytes) {
                val read = try {
                    input.read(buffer, 0, buffer.size)
                } catch (_: java.net.SocketTimeoutException) {
                    break
                }
                if (read <= 0) break
                total += read
            }
        }
        total
    }.getOrDefault(0)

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
        } catch (t: kotlinx.coroutines.CancellationException) {
            throw t
        } catch (t: Throwable) {
            EndpointProbe(endpoint, reachable = false, latencyMs = 0L, error = t.message ?: "ошибка сети")
        }
    }

    private fun queryServiceRunning(): Boolean {
        WindowsTunnelService.isRunning()?.let { return it }
        val state = runCatching {
            val shell = ProcessBuilder("sc.exe", "query", "LARP").redirectErrorStream(true).start()
            val text = shell.inputStream.bufferedReader().readText()
            shell.waitFor()
            text
        }.getOrDefault("")
        return state.contains("RUNNING")
    }

    private fun readStats(): TunnelStats {
        val file = readCurrentStats()
        val protocol = uapiStats.read() ?: file
        lastProtocolStats = mergeSessionMetadata(protocol, lastProtocolStats)
        lastGoodStats = payloadStats(lastProtocolStats, file)
        return lastGoodStats
    }

    private fun payloadStats(metadata: TunnelStats, helper: TunnelStats?): TunnelStats {
        val totals = payloadAccounting.sample(interfaceTraffic.read(), helper)
        return metadata.copy(rxBytes = totals.rxBytes, txBytes = totals.txBytes)
    }

    internal suspend fun currentPayloadSnapshot(): TunnelStats = withContext(Dispatchers.IO) {
        operationMutex.withLock {
            val snapshot = readStats().copy(colo = detectedColo)
            _stats.value = snapshot
            snapshot
        }
    }

    private fun readCurrentStats(): TunnelStats? = runCatching {
        if (!Files.isRegularFile(statsPath)) return null
        parseCurrentStats(Files.readAllLines(statsPath))
    }.getOrNull()

    private fun connectionLog(message: String) {
        runCatching {
            synchronized(logLock) {
                val directory = Store.appDir.resolve("logs")
                Files.createDirectories(directory)
                Files.writeString(directory.resolve("connection.log"), "${Instant.now()} pid=${ProcessHandle.current().pid()} ${message.replace('\n', ' ').replace('\r', ' ')}\n",
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND)
            }
        }
    }

    internal fun logWatchdogReconnect(endpoint: String?) {
        endpointAliases.record(endpoint, _stats.value.endpoint)
        connectionLog("watchdog confirmed data-channel failure; reconnect from=${endpoint ?: "unknown"} resolved=${_stats.value.endpoint} payloadRx=${_stats.value.rxBytes} payloadTx=${_stats.value.txBytes}")
    }

    internal fun recoveryEndpoints(candidates: List<String>, failed: String): List<String> {
        val ordered = endpointAliases.recoveryOrder(candidates, failed, _stats.value.endpoint)
        connectionLog("recovery exclude=$failed resolved=${_stats.value.endpoint} candidates=${ordered.joinToString(",")}")
        return ordered
    }

    internal fun logDataChannelDecision(level: ProbeLevel, failures: Int, reachable: Boolean, beforeRx: Long, afterRx: Long, reconnect: Boolean) {
        connectionLog("watchdog check level=$level failures=$failures reachable=$reachable payloadRx=$beforeRx->$afterRx reconnect=$reconnect counterSource=${payloadAccounting.sourceName()}")
    }

    internal fun logWatchdogNoAlternative(endpoint: String?) {
        connectionLog("watchdog no alternative endpoint to recover from=${endpoint ?: "unknown"} resolved=${_stats.value.endpoint}; keeping session")
    }

    internal fun logEndpointCommit(endpoint: String) {
        connectionLog("endpoint remembered after payload proof endpoint=$endpoint")
    }

    private fun findConflictingTunnels(): List<String> = runCatching {
        WindowsTunnelService.runningTunnels()?.let { return it }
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
        val native = WindowsElevation.run(script, timeoutSec)
        if (native != null) return Output(native.exit, native.message)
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

    private fun readTextTail(path: Path, lines: Int): String = runCatching {
        Files.readAllLines(path).takeLast(lines).joinToString("\n")
    }.getOrDefault("")

    private class Output(val exit: Int, val text: String)

    private fun serviceCommand(): String =
        "${binDir.resolve("larp-helper.exe")} -confFile $confPath -name LARP -stats $statsPath -log $helperLog"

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
