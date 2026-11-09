package ru.larp.warp.tunnel

import android.content.Context
import android.net.VpnService
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.larp.warp.data.WarpEndpoints
import ru.larp.warp.util.Diagnostics
import org.amnezia.awg.backend.GoBackend
import org.amnezia.awg.backend.Tunnel
import org.amnezia.awg.config.Config
import java.io.BufferedReader
import java.io.StringReader

/** Owns the process-wide backend and serializes all tunnel lifecycle changes. */
class LarpTunnelManager private constructor(private val context: Context) {

    private val tag = "LarpTunnelManager"
    private val scope = CoroutineScope(Dispatchers.Default + SupervisorJob())
    private val commands = TunnelCommandQueue(scope)

    private val backend: GoBackend by lazy { GoBackend(context.applicationContext) }
    private val lifecycle by lazy { GoBackendLifecycle(context.applicationContext, backend) }
    private val tunnel = LarpTunnel("larp0")
    private val statsReader by lazy { TunnelStatsReader(backend, tunnel) }

    private val _status = MutableStateFlow<TunnelStatus>(TunnelStatus.Down)
    val status: StateFlow<TunnelStatus> = _status.asStateFlow()

    private val _stats = MutableStateFlow(RealStats())
    val stats: StateFlow<RealStats> = _stats.asStateFlow()

    private var monitorJob: Job? = null
    private var coloJob: Job? = null

    @Volatile
    private var lastColo: String? = null

    // Параметры последнего запуска — нужны вотчдогу для ретрая
    private var lastConfigText: String? = null
    private var lastExitHost: String? = null
    private var lastAutoProfile = false
    private var lastPrimaryDns: java.net.InetAddress? = null

    // Ограниченное восстановление: повтор, WARP fallback, затем окончательная ошибка.
    private val recoveryBudget = RecoveryBudget()

    // Смена физической сети (Wi-Fi <-> LTE): сокет WG привязан к умершей сети
    private var networkSwitchJob: Job? = null
    @Volatile
    private var lastDefaultRoute: String? = null
    private var defaultNetworkCallback: android.net.ConnectivityManager.NetworkCallback? = null

    companion object {
        private const val CONNECT_ATTEMPTS = 3
        private const val CONNECT_ATTEMPT_TIMEOUT_MS = 12_000L
        private const val PROBE_ATTEMPT_TIMEOUT_MS = 6_000L
        private const val PROBE_TRACE_TIMEOUT_MS = 3_000
        private const val CONNECTION_DEADLINE_MS = 180_000L
        private const val FALLBACK_BUDGET_MS = 120_000L

        /**
         * Синглтон процесса. Живой туннель должен переживать переоткрытие
         * приложения: ViewModel пересоздаётся при каждом запуске Activity,
         * а GoBackend держит сессию в полях инстанса — новый менеджер слеп
         * к живому туннелю и пересоздавал TUN-сессию (сброс статистики,
         * повторный handshake, холодный старт дата-канала). Единый инстанс
         * делает переоткрытие бесшовным: статус Up и счётчики продолжаются.
         */
        @Volatile
        private var sharedInstance: LarpTunnelManager? = null

        fun getInstance(context: Context): LarpTunnelManager =
            sharedInstance ?: synchronized(this) {
                sharedInstance
                    ?: LarpTunnelManager(context.applicationContext).also { sharedInstance = it }
            }
    }

    init {
        // Только фактический default route, не появление любой INTERNET-сети.
        registerDefaultNetworkWatcher()
    }

    /** Смена физической сети под поднятым туннелем: перезапуск на новом маршруте. */
    private fun registerDefaultNetworkWatcher() {
        if (defaultNetworkCallback != null) return
        val cm = context.getSystemService(android.net.ConnectivityManager::class.java) ?: return
        val callback = object : android.net.ConnectivityManager.NetworkCallback() {
            override fun onCapabilitiesChanged(network: android.net.Network, caps: android.net.NetworkCapabilities) {
                // VPN capabilities inherit transports from the actual underlying default
                // network, including on Android 7-11 (no public underlyingNetworks API).
                val route = listOf(
                    android.net.NetworkCapabilities.TRANSPORT_WIFI,
                    android.net.NetworkCapabilities.TRANSPORT_CELLULAR,
                    android.net.NetworkCapabilities.TRANSPORT_ETHERNET,
                ).filter { caps.hasTransport(it) }.joinToString(",")
                if (route.isEmpty()) return
                val prev = lastDefaultRoute
                lastDefaultRoute = route
                if (prev == null || prev == route) return
                if (_status.value !is TunnelStatus.Up) return
                val token = commands.generation()
                networkSwitchJob?.cancel()
                networkSwitchJob = scope.launch {
                    delay(1_500)
                    if (!commands.isCurrent(token) || _status.value !is TunnelStatus.Up) return@launch
                    requestRecovery(token, "сменилась сеть")
                }
            }
        }
        runCatching { cm.registerDefaultNetworkCallback(callback) }
            .onSuccess { defaultNetworkCallback = callback }
            .onFailure { Log.w(tag, "registerDefaultNetworkCallback failed", it) }
    }

    /**
     * Проверяет, требуется ли запрос разрешения пользователя на создание VPN.
     * Если возвращает не-null Intent — нужно запустить его через ActivityResult.
     */
    fun checkVpnPermission(): android.content.Intent? {
        return VpnService.prepare(context)
    }


    /**
     * Запуск туннеля с переданным текстом конфигурации WG/AWG.
     *
     * @param expectedExitHost хост/IP из Endpoint конфига. Для кастомных конфигов
     * (не WARP) коло от cdn-cgi/trace засчитывается только если exit-IP совпадает
     * с сервером: при частичном AllowedIPs запрос может утечь мимо туннеля,
     * и trace покажет коло провайдера, а не реальную точку обработки трафика.
     */
    suspend fun start(configText: String, expectedExitHost: String? = null): Result<Unit> =
        commands.run { connectionAction { lastAutoProfile = false; startInternal(configText, expectedExitHost) } }

    /** No nested queue submissions: fallback/retry belong to the same cancellable command. */
    private suspend fun <T> connectionAction(action: suspend () -> Result<T>): Result<T> = withContext(Dispatchers.IO) {
        try {
            _status.value = TunnelStatus.Preparing
            stopMonitoring()
            _stats.value = RealStats()
            lifecycle.down(tunnel)
            val result = withTimeoutOrNull(CONNECTION_DEADLINE_MS) { action() }
                ?: Result.failure(IllegalStateException("Подключение превысило лимит ожидания. VPN отключён."))
            if (result.isFailure) {
                stopMonitoring()
                lifecycle.down(tunnel)
                _stats.value = RealStats()
                _status.value = TunnelStatus.Failed(result.exceptionOrNull()?.message ?: "Не удалось подключиться")
            }
            result
        } catch (e: CancellationException) {
            withContext(NonCancellable) {
                stopMonitoring()
                try { lifecycle.down(tunnel) }
                catch (cleanup: Exception) { Log.w(tag, "Cancellation cleanup failed", cleanup) }
                finally {
                    _status.value = TunnelStatus.Down
                    _stats.value = RealStats()
                }
            }
            throw e
        } catch (e: Exception) {
            withContext(NonCancellable) {
                stopMonitoring()
                try { lifecycle.down(tunnel) } catch (cleanup: Exception) { Log.w(tag, "Cleanup failed", cleanup) }
                _status.value = TunnelStatus.Failed(e.localizedMessage ?: "Ошибка VPN")
                _stats.value = RealStats()
            }
            Result.failure(e)
        }
    }

    private suspend fun stopMonitoring() {
        val jobs = listOfNotNull(monitorJob, coloJob, networkSwitchJob)
        monitorJob = null
        coloJob = null
        networkSwitchJob = null
        jobs.forEach { it.cancel() }
        jobs.forEach { it.join() }
        lastColo = null
    }

    private suspend fun startInternal(
        configText: String,
        expectedExitHost: String? = null,
        attempts: Int = CONNECT_ATTEMPTS,
        quietFailure: Boolean = false,
        resetRecovery: Boolean = true,
    ): Result<Unit> = withContext(Dispatchers.IO) {
        var succeeded = false
        try {
            if (resetRecovery) {
                recoveryBudget.reset()
            }
            _status.value = TunnelStatus.Preparing

            // Валидация и парсинг конфига через парсер AmneziaWG
            val config = try {
                Config.parse(BufferedReader(StringReader(configText)))
            } catch (e: Exception) {
                val msg = "Ошибка в конфиге: ${e.localizedMessage ?: e.javaClass.simpleName}"
                if (!quietFailure) {
                    _status.value = TunnelStatus.Failed(msg)
                }
                return@withContext Result.failure(e)
            }

            // Извлечение точки выхода (endpoint первого пира) для честного отображения в UI
            val primaryEndpoint = config.peers.firstOrNull()?.endpoint?.orElse(null)?.let { ep ->
                "${ep.host}:${ep.port}"
            } ?: "Точка выхода не указана"

            _status.value = TunnelStatus.Connecting(primaryEndpoint, 1)

            // WireGuard повторяет handshake примерно через 5 секунд: не убиваем
            // первую попытку раньше штатной повторной отправки ядра.
            var connected = false
            for (attempt in 1..attempts.coerceAtLeast(1)) {
                _status.value = TunnelStatus.Connecting(primaryEndpoint, attempt)
                Log.i(tag, "Connect attempt $attempt/$CONNECT_ATTEMPTS to $primaryEndpoint")
                backend.setState(tunnel, Tunnel.State.UP, config)

                if (waitForHandshake(CONNECT_ATTEMPT_TIMEOUT_MS)) {
                    connected = true
                    break
                }
                Log.w(tag, "Attempt $attempt/$CONNECT_ATTEMPTS: no handshake in ${CONNECT_ATTEMPT_TIMEOUT_MS}ms")
                Diagnostics.event("WG: попытка $attempt не прошла")
                lifecycle.down(tunnel)
            }
            if (!connected) {
                val msg = "Сервер $primaryEndpoint не ответил. Проверьте доступность узла или блокировку протокола."
                if (!quietFailure) {
                    _status.value = TunnelStatus.Failed(msg)
                }
                return@withContext Result.failure(IllegalStateException(msg))
            }

            // Do not publish Up or start monitoring until application data works.
            val readyTrace = if (lastAutoProfile) {
                awaitWarpData(
                    fetch = { CloudflareTrace.fetchSingle(PROBE_TRACE_TIMEOUT_MS) },
                    dnsAlive = { WarpDnsProbe.check(config.`interface`.dnsServers.firstOrNull()) },
                )
                    ?: return@withContext Result.failure<Unit>(IllegalStateException(
                        "WARP: handshake есть, но HTTPS или DNS через туннель не отвечает",
                    )).also {
                        Diagnostics.event("WG: $primaryEndpoint — handshake есть, HTTPS/DNS через WARP не прошли")
                    }
            } else null

            // Запоминаем параметры запуска для вотчдога (ретрай тем же конфигом)
            lastConfigText = configText
            lastPrimaryDns = config.`interface`.dnsServers.firstOrNull()
            lastExitHost = if (lastAutoProfile) null else expectedExitHost
                ?: config.peers.firstOrNull()?.endpoint?.orElse(null)?.host

            _status.value = TunnelStatus.Up(primaryEndpoint)
            Diagnostics.event("WG: туннель поднят ($primaryEndpoint)${if (readyTrace != null) ", HTTPS и DNS WARP подтверждены, colo=${readyTrace.colo}, dns=${lastPrimaryDns?.hostAddress}" else ""}")
            lastColo = readyTrace?.colo
            startMonitoring(primaryEndpoint)

            // Коло узнаём постфактум через cdn-cgi/trace (см. refreshColo)
            val token = commands.generation()
            coloJob = scope.launch { refreshColo(token) }

            Log.i(tag, "VPN tunnel UP and handshake confirmed, endpoint=$primaryEndpoint")
            succeeded = true
            Result.success(Unit)
        } catch (t: CancellationException) {
            throw t
        } catch (t: Exception) {
            Log.e(tag, "Failed to start tunnel", t)
            val errorMsg = t.localizedMessage ?: "Не удалось поднять VPN-туннель"
            if (!quietFailure) {
                _status.value = TunnelStatus.Failed(errorMsg)
            }
            Result.failure(t)
        } finally {
            if (!succeeded) lifecycle.down(tunnel)
        }
    }

    /**
     * Запуск автосгенерированного WARP-профиля с автофоллбэком по эндпоинтам.
     * Сначала одна попытка на сохранённом Endpoint; если не взлетел — пробируем
     * кандидатов по очереди. Приоритет — эндпоинты с подтверждённым дата-каналом
     * (HTTPS через туннель реально вернул ответ): handshake отвечают вообще все
     * anycast-IP, в том числе с мёртвым дата-каналом, такой эндпоинт даёт
     * «полумёртвый» VPN (tx растёт, rx замер на handshake-байтах). Эндпоинты
     * с handshake без дата-канала успешным подключением не считаем.
     * Вызывать только для WARP-конфига (кастомные серверы перебирать нельзя).
     */
    suspend fun startWithAutoFallback(configText: String, candidates: List<String>): Result<String> =
        commands.run { connectionAction { lastAutoProfile = true; startWithAutoFallbackInternal(configText, candidates) } }

    private suspend fun startWithAutoFallbackInternal(
        configText: String,
        candidates: List<String>,
        resetRecovery: Boolean = true,
        skipCurrent: Boolean = false,
    ): Result<String> = withContext(Dispatchers.IO) {
        val fallbackDeadline = android.os.SystemClock.elapsedRealtime() + FALLBACK_BUDGET_MS
        val current = WarpEndpoints.extractEndpoint(configText)
        val direct = if (skipCurrent) Result.failure<Unit>(IllegalStateException("Текущий дата-канал не отвечает")) else startInternal(
            configText,
            expectedExitHost = null,
            attempts = 1,
            quietFailure = true,
            resetRecovery = resetRecovery,
        )
        if (direct.isSuccess) {
            return@withContext Result.success(current ?: "—")
        }
        Log.w(tag, "Direct connect failed — auto fallback over ${candidates.size} endpoints")
        Diagnostics.event("WG: прямой коннект не прошёл, автофоллбэк по эндпоинтам")
        for ((index, endpoint) in candidates.withIndex()) {
            currentCoroutineContext().ensureActive()
            // Текущий эндпоинт только что не ответил — не тратим на него ещё одну пробу
            if (endpoint == current) continue
            if (android.os.SystemClock.elapsedRealtime() >= fallbackDeadline) {
                Diagnostics.event("WG: бюджет перебора эндпоинтов исчерпан")
                break
            }
            _status.value = TunnelStatus.Connecting(endpoint, index + 1)
            val probe = probeEndpointInternal(configText, endpoint)
            if (!probe.reachable) continue
            if (probe.colo == null) {
                // Дата-канал не подтверждён — ищем дальше.
                continue
            }
            val result = startInternal(
                WarpEndpoints.applyEndpoint(configText, endpoint),
                null,
                attempts = 1,
                quietFailure = true,
                resetRecovery = false,
            )
            if (result.isSuccess) {
                return@withContext Result.success(endpoint)
            }
        }
        val msg = "Не найден WARP-узел с работающей передачей данных. Проверь интернет или блокировку протокола."
        Result.failure(IllegalStateException(msg))
    }

    /**
     * Остановка туннеля.
     */
    suspend fun stop() = commands.run { withContext(NonCancellable + Dispatchers.IO) {
        stopMonitoring()
        try {
            lifecycle.down(tunnel)
        } catch (t: Exception) {
            Log.w(tag, "Error while stopping tunnel", t)
        } finally {
            lastColo = null
            lastConfigText = null
            lastExitHost = null
            lastAutoProfile = false
            _status.value = TunnelStatus.Down
            _stats.value = RealStats()
        }
    } }

    private fun startMonitoring(endpoint: String) {
        val token = commands.generation()
        recoveryBudget.connected(android.os.SystemClock.elapsedRealtime())
        monitorJob = scope.launch(Dispatchers.IO) {
            TunnelMonitor(
                nowMs = android.os.SystemClock::elapsedRealtime,
                read = statsReader::read,
                isCurrent = { commands.isCurrent(token) && _status.value is TunnelStatus.Up },
                publish = { sample ->
                    _stats.value = RealStats(
                        sample.rxBytes, sample.txBytes, sample.lastHandshakeSec, endpoint, lastColo,
                    )
                },
                probeAlive = { tunnelAliveProbe() },
                recover = { reason -> requestRecovery(token, reason) },
                healthy = recoveryBudget::healthy,
                unhealthy = recoveryBudget::unhealthy,
                missingStats = { count -> Diagnostics.event("WG: нет статистики $count секунд, session=$token") },
                periodicProbeMs = if (lastAutoProfile) 30_000L else null,
                trustIncomingTraffic = !lastAutoProfile,
            ).run()
        }
    }

    private fun requestRecovery(token: Long, reason: String): Boolean = commands.recover(token) {
        connectionAction {
            if (checkVpnPermission() != null) return@connectionAction Result.failure<Unit>(
                IllegalStateException("Разрешение на VPN отозвано. Включите туннель заново."),
            )
            val cfg = lastConfigText ?: return@connectionAction Result.failure<Unit>(
                IllegalStateException("Конфигурация для восстановления потеряна. VPN отключён."),
            )
            val exitHost = lastExitHost
            while (true) {
                val stage = recoveryBudget.nextStage() ?: break
                Diagnostics.event("WG: восстановление stage=$stage, причина=$reason, session=${commands.generation()}")
                val result = if (stage == 1 && lastAutoProfile) {
                    startWithAutoFallbackInternal(
                        cfg, WarpEndpoints.CANDIDATES.map { it.endpoint }, resetRecovery = false, skipCurrent = true,
                    )
                } else {
                    startInternal(cfg, exitHost, attempts = 1, quietFailure = true, resetRecovery = false)
                }
                if (result.isSuccess) return@connectionAction Result.success(Unit)
                currentCoroutineContext().ensureActive()
            }
            Result.failure(IllegalStateException("Туннель не отвечает даже после переподключения. VPN отключён."))
        }
    } != null

    /**
     * Проба одного эндпоинта для сканера: поднимает туннель с подменённым
     * Endpoint, ждёт handshake, узнаёт коло через trace и гасит туннель.
     * Вызывать только при выключенном VPN — метод крушит состояние бэкенда.
     */
    suspend fun probeEndpoint(
        configText: String,
        endpoint: String,
        handshakeTimeoutMs: Long = PROBE_ATTEMPT_TIMEOUT_MS,
    ): EndpointProbe = commands.run { withContext(Dispatchers.IO) {
        stopMonitoring()
        _status.value = TunnelStatus.Preparing
        try {
            lifecycle.down(tunnel)
            probeEndpointInternal(configText, endpoint, handshakeTimeoutMs)
        } finally {
            withContext(NonCancellable) {
                _status.value = TunnelStatus.Down
                _stats.value = RealStats()
            }
        }
    } }

    private suspend fun probeEndpointInternal(
        configText: String,
        endpoint: String,
        handshakeTimeoutMs: Long = PROBE_ATTEMPT_TIMEOUT_MS,
    ): EndpointProbe = withContext(Dispatchers.IO) {
        try {
            val adjusted = WarpEndpoints.applyEndpoint(configText, endpoint)
            val config = Config.parse(BufferedReader(StringReader(adjusted)))
            backend.setState(tunnel, Tunnel.State.UP, config)

            val started = android.os.SystemClock.elapsedRealtime()
            val confirmed = waitForHandshake(handshakeTimeoutMs)
            val latency = android.os.SystemClock.elapsedRealtime() - started

            if (!confirmed) {
                EndpointProbe(endpoint, reachable = false, latencyMs = 0L, colo = null, error = "нет handshake")
            } else {
                // Один URL (1.1.1.1 — без DNS) и короткий таймаут: handshake есть,
                // но дата-канал битый — иначе trace висит до ~16-32с и стопорит скан.
                // Один ретрай: на свежеподнятом туннеле первый TLS+HTTP роундтрип
                // иногда не успевает — без ретрая коло теряется, остаётся голый пинг.
                val colo = try {
                    CloudflareTrace.probeColo(PROBE_TRACE_TIMEOUT_MS)
                        ?: let {
                            delay(200)
                            CloudflareTrace.probeColo(PROBE_TRACE_TIMEOUT_MS)
                        }
                } catch (t: CancellationException) {
                    throw t
                } catch (t: Exception) {
                    Log.w(tag, "Probe trace failed for $endpoint", t)
                    null
                }
                EndpointProbe(endpoint, reachable = true, latencyMs = latency, colo = colo, error = null)
            }
        } catch (t: CancellationException) {
            throw t
        } catch (t: Exception) {
            Log.w(tag, "Probe $endpoint failed", t)
            EndpointProbe(endpoint, reachable = false, latencyMs = 0L, colo = null, error = t.message ?: "ошибка")
        } finally {
            lifecycle.down(tunnel)
        }
    }

    /** Активная проба живости туннеля: HTTP-запрос через туннель. */
    private suspend fun tunnelAliveProbe(): Boolean = withContext(Dispatchers.IO) {
        // Один URL и короткий таймаут: проба нужна быстро, долгий зависший
        // запрос на мёртвом дата-канале растягивает цикл вотчдога на ~30с
        val host = lastExitHost
        val trace = if (lastAutoProfile) {
            awaitWarpData(
                fetch = { CloudflareTrace.fetchSingle(timeoutMs = 4_000) },
                dnsAlive = { WarpDnsProbe.check(lastPrimaryDns) },
            )
        } else CloudflareTrace.fetchSingle(timeoutMs = 4_000)
        val alive = trace != null && if (lastAutoProfile) trace.confirmsWarp
            else host == null || CloudflareTrace.exitMatchesServer(host, trace.exitIp)
        if (!alive) Diagnostics.event("WG: проверка HTTPS не прошла, rx=${_stats.value.rxBytes}, tx=${_stats.value.txBytes}")
        alive
    }

    /**
     * Обновление коло для поднятого туннеля. Для кастомных конфигов
     * (lastExitHost != null) значение засчитывается только при совпадении
     * exit-IP с сервером из Endpoint.
     */
    private suspend fun refreshColo(token: Long) {
        val expectedHost = lastExitHost
        val trace = CloudflareTrace.fetch()
        currentCoroutineContext().ensureActive()
        if (!commands.isCurrent(token) || _status.value !is TunnelStatus.Up) return
        if (trace == null) {
            Log.w(tag, "Colo trace unavailable")
            return
        }
        val (colo, exitIp) = trace
        val trusted = if (expectedHost == null) {
            trace.confirmsWarp
        } else {
            val matches = CloudflareTrace.exitMatchesServer(expectedHost, exitIp)
            if (!matches) {
                Log.w(tag, "Colo untrusted: trace exit $exitIp != server $expectedHost, traffic leaks past tunnel")
            }
            matches
        }
        if (trusted) {
            Log.i(tag, "Exit colo detected: $colo (exit=$exitIp)")
            lastColo = colo
            _stats.value = _stats.value.copy(colo = colo)
        } else {
            _stats.value = _stats.value.copy(colo = null)
        }
    }

    private suspend fun waitForHandshake(timeoutMs: Long): Boolean {
        val deadline = android.os.SystemClock.elapsedRealtime() + timeoutMs
        while (android.os.SystemClock.elapsedRealtime() < deadline) {
            currentCoroutineContext().ensureActive()
            if (statsReader.handshakeSeen()) return true
            delay(250)
        }
        return false
    }

    private class LarpTunnel(private val tunnelName: String) : Tunnel {
        override fun getName(): String = tunnelName
        override fun onStateChange(newState: Tunnel.State) {
            Log.d("LarpTunnel", "Tunnel $tunnelName changed state to $newState")
        }
    }
}
