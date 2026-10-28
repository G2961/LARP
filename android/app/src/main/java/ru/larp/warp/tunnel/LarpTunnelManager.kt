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
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.larp.warp.data.WarpEndpoints
import org.amnezia.awg.backend.Statistics
import org.amnezia.awg.backend.GoBackend
import org.amnezia.awg.backend.Tunnel
import org.amnezia.awg.config.Config
import java.io.BufferedReader
import java.io.StringReader
import java.net.HttpURLConnection
import java.net.URL

sealed interface TunnelStatus {
    data object Down : TunnelStatus
    data object Preparing : TunnelStatus
    data class Connecting(val endpoint: String = "", val attempt: Int = 1) : TunnelStatus
    data class Up(val endpoint: String) : TunnelStatus
    data class Failed(val error: String) : TunnelStatus
}

data class RealStats(
    val rxBytes: Long = 0L,
    val txBytes: Long = 0L,
    val lastHandshakeSec: Long = -1L,
    val endpoint: String = "—",
    val colo: String? = null,
)

/** Результат пробы одного эндпоинта сканером. */
data class EndpointProbe(
    val endpoint: String,
    val reachable: Boolean,
    val latencyMs: Long,
    val colo: String?,
    val error: String?,
)

/**
 * Менеджер VPN-туннеля AmneziaWG.
 *
 * Опирается на нативный движок GoBackend из tunnel-release.aar.
 * Никаких фейковых статусов или заглушек:
 * - Если туннель поднят — VpnService реально перехватывает трафик системы.
 * - Статистика трафика (rx/tx) читается из нативного ядра AmneziaWG.
 * - Время последнего хендшейка отслеживает реальное подтверждение связи с сервером.
 */
class LarpTunnelManager(private val context: Context) {

    private val tag = "LarpTunnelManager"
    private val scope = CoroutineScope(Dispatchers.Default + SupervisorJob())
    private val commands = TunnelCommandQueue(scope)

    private val backend: GoBackend by lazy { GoBackend(context.applicationContext) }
    private val lifecycle by lazy { GoBackendLifecycle(context.applicationContext, backend) }
    private val tunnel = LarpTunnel("larp0")

    private val _status = MutableStateFlow<TunnelStatus>(TunnelStatus.Down)
    val status: StateFlow<TunnelStatus> = _status.asStateFlow()

    private val _stats = MutableStateFlow(RealStats())
    val stats: StateFlow<RealStats> = _stats.asStateFlow()

    private var pollJob: Job? = null
    private var watchdogJob: Job? = null
    private var coloJob: Job? = null

    @Volatile
    private var lastColo: String? = null

    // Параметры последнего запуска — нужны вотчдогу для ретрая
    private var lastConfigText: String? = null
    private var lastExitHost: String? = null
    private var lastAutoProfile = false

    // Ограниченное восстановление: повтор, WARP fallback, затем окончательная ошибка.
    private var recoveryStage = 0

    // Смена физической сети (Wi-Fi <-> LTE): сокет WG привязан к умершей сети
    private var networkSwitchJob: Job? = null
    @Volatile
    private var lastDefaultRoute: String? = null
    private var defaultNetworkCallback: android.net.ConnectivityManager.NetworkCallback? = null

    companion object {
        /** Входящий трафик не растёт столько — считаем туннель мёртвым. */
        private const val DEAD_WINDOW_MS = 15_000L

        /**
         * Минимальный исходящий трафик за окно тишины для критерия
         * «шлём, но не получаем». Отфильтровывает keepalive-пакеты
         * (PersistentKeepalive): полностью неактивный туннель шлёт
         * ~32 байта раз в 25 секунд и не должен провоцировать
         * ложные переподключения.
         */
        private const val MIN_TX_FOR_DEAD = 512L

        /** Попыток подключения по тумблеру и таймаут handshake на каждую. */
        private const val CONNECT_ATTEMPTS = 3
        private const val CONNECT_ATTEMPT_TIMEOUT_MS = 12_000L

        /** Таймауты trace при скане эндпоинтов: handshake может пройти на любом
         *  anycast-IP, а вот дата-канал бывает битым — длинные таймауты дают
         *  многосекундный застоп на таком эндпоинте. */
        private const val PROBE_TRACE_TIMEOUT_MS = 3_000
        private val TRACE_URLS = listOf(
            "https://1.1.1.1/cdn-cgi/trace",
            "https://www.cloudflare.com/cdn-cgi/trace",
        )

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
                scope.launch {
                    networkSwitchJob?.cancelAndJoin()
                    networkSwitchJob = scope.launch {
                        delay(1_500)
                        if (!commands.isCurrent(token) || _status.value !is TunnelStatus.Up) return@launch
                        ru.larp.warp.util.Diagnostics.event("WG: default route сменился, session=$token")
                        commands.recover(token) {
                            val cfg = lastConfigText ?: return@recover
                            val host = lastExitHost
                            connectionAction { startInternal(cfg, host, resetRecovery = false) }
                        }
                    }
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
            cancelMonitoring()
            _stats.value = RealStats()
            lifecycle.down(tunnel)
            val result = withTimeoutOrNull(180_000L) { action() }
                ?: Result.failure(IllegalStateException("Подключение превысило лимит ожидания. VPN отключён."))
            if (result.isFailure) {
                cancelMonitoring()
                lifecycle.down(tunnel)
                _stats.value = RealStats()
                _status.value = TunnelStatus.Failed(result.exceptionOrNull()?.message ?: "Не удалось подключиться")
            }
            result
        } catch (e: CancellationException) {
            withContext(NonCancellable) {
                cancelMonitoring()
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
                cancelMonitoring()
                try { lifecycle.down(tunnel) } catch (cleanup: Exception) { Log.w(tag, "Cleanup failed", cleanup) }
                _status.value = TunnelStatus.Failed(e.localizedMessage ?: "Ошибка VPN")
                _stats.value = RealStats()
            }
            Result.failure(e)
        }
    }

    private suspend fun cancelMonitoring() {
        val jobs = listOfNotNull(pollJob, watchdogJob, coloJob, networkSwitchJob)
        pollJob = null
        watchdogJob = null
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
                recoveryStage = 0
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
                ru.larp.warp.util.Diagnostics.event("WG: попытка $attempt не прошла")
                lifecycle.down(tunnel)
            }
            if (!connected) {
                val msg = "Сервер $primaryEndpoint не ответил. Проверьте доступность узла или блокировку протокола."
                if (!quietFailure) {
                    _status.value = TunnelStatus.Failed(msg)
                }
                return@withContext Result.failure(IllegalStateException(msg))
            }

            // Запоминаем параметры запуска для вотчдога (ретрай тем же конфигом)
            lastConfigText = configText
            lastExitHost = if (lastAutoProfile) null else expectedExitHost
                ?: config.peers.firstOrNull()?.endpoint?.orElse(null)?.host

            _status.value = TunnelStatus.Up(primaryEndpoint)
            ru.larp.warp.util.Diagnostics.event("WG: туннель поднят ($primaryEndpoint)")
            lastColo = null
            startStatsPolling(primaryEndpoint)
            startWatchdog()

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
     * с handshake без дата-канала пробуем только если проверенных не нашлось.
     * Вызывать только для WARP-конфига (кастомные серверы перебирать нельзя).
     */
    suspend fun startWithAutoFallback(configText: String, candidates: List<String>): Result<String> =
        commands.run { connectionAction { lastAutoProfile = true; startWithAutoFallbackInternal(configText, candidates) } }

    private suspend fun startWithAutoFallbackInternal(
        configText: String,
        candidates: List<String>,
        resetRecovery: Boolean = true,
    ): Result<String> = withContext(Dispatchers.IO) {
        val current = WarpEndpoints.extractEndpoint(configText)
        val direct = startInternal(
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
        ru.larp.warp.util.Diagnostics.event("WG: прямой коннект не прошёл, автофоллбэк по эндпоинтам")
        var handshakeOnly: String? = null
        for ((index, endpoint) in candidates.withIndex()) {
            currentCoroutineContext().ensureActive()
            // Текущий эндпоинт только что не ответил — не тратим на него ещё одну пробу
            if (endpoint == current) continue
            _status.value = TunnelStatus.Connecting(endpoint, index + 1)
            val probe = probeEndpointInternal(configText, endpoint)
            if (!probe.reachable) continue
            if (probe.colo == null) {
                // Дата-канал не подтверждён — держим как запасной и ищем дальше
                if (handshakeOnly == null) handshakeOnly = endpoint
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
        // Проверенных дата-каналов нет — пробуем хотя бы живой handshake
        if (handshakeOnly != null) {
            val result = startInternal(
                WarpEndpoints.applyEndpoint(configText, handshakeOnly),
                null,
                attempts = 1,
                quietFailure = true,
                resetRecovery = false,
            )
            if (result.isSuccess) {
                return@withContext Result.success(handshakeOnly)
            }
        }
        val msg = "Ни один эндпоинт не ответил. Проверь интернет или блокировку протокола."
        _status.value = TunnelStatus.Failed(msg)
        Result.failure(IllegalStateException(msg))
    }

    /**
     * Остановка туннеля.
     */
    suspend fun stop() = commands.run { withContext(NonCancellable + Dispatchers.IO) {
        cancelMonitoring()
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

    /**
     * Вотчдог входящего трафика: стартует ровно с момента «Подключено».
     * Критерий мёртвого туннеля — исходящий трафик активно растёт в скользящем
     * окне DEAD_WINDOW_MS, а входящий за то же окно не пришёл ни разу:
     * кто-то реально пользуется интернетом и не получает ответов.
     * Оба счётчика стоят — туннель просто простаивает.
     * Keepalive-пакеты в окно не помещаются (~32 Б каждые 25 с) и ложных
     * срабатываний не дают.
     * Вердикт запускает ступенчатое восстановление: ретрай тем же
     * конфигом → автофоллбэк по эндпоинтам (только авто-WARP).
     * Если не помогло ничего — туннель отключается с сообщением пользователю.
     */
    private fun startWatchdog() {
        stopWatchdog()
        val token = commands.generation()
        watchdogJob = scope.launch {
            // Запас после установления соединения: первые секунды после холодного
            // старта дата-канал прогревается (маршруты, DNS, Go-рантайм) —
            // преждевременный вердикт «мёртвый» убивал живеющий туннель
            delay(4_000)

            var lastRx = _stats.value.rxBytes
            var windowStart = android.os.SystemClock.elapsedRealtime()
            var txAtWindowStart = _stats.value.txBytes

            while (isActive) {
                delay(500)
                val rx = _stats.value.rxBytes
                val tx = _stats.value.txBytes
                if (!commands.isCurrent(token) || _status.value !is TunnelStatus.Up) return@launch
                val now = android.os.SystemClock.elapsedRealtime()

                if (rx > lastRx) {
                    // Входящий трафик идёт — туннель жив, открываем новое окно
                    lastRx = rx
                    windowStart = now
                    txAtWindowStart = tx
                    continue
                }

                // rx стоит: ждём конца окна
                if (now - windowStart < DEAD_WINDOW_MS) continue

                val txImbalance = (tx - txAtWindowStart) >= MIN_TX_FOR_DEAD
                // Вердикт только при активном исходящем: если оба счётчика стоят,
                // туннель просто простаивает — ретраить здоровый неактивный
                // туннель (проба живости при этом проходит) нельзя
                if (txImbalance) {
                    // Статистика бэкенда бывает врёт (замирает при живом туннеле),
                    // поэтому перед смертным приговором — активная проба:
                    // HTTP-запрос через туннель. Прошёл — туннель жив, окно в ноль.
                    if (!needsRecovery(tx - txAtWindowStart, now - windowStart, tunnelAliveProbe())) {
                        lastRx = rx
                        windowStart = android.os.SystemClock.elapsedRealtime()
                        txAtWindowStart = tx
                        continue
                    }
                    requestRecovery(token)
                    return@launch
                } else {
                    // Живой простой: окно без данных, открываем новое
                    windowStart = now
                    txAtWindowStart = tx
                }
            }
        }
    }

    private fun stopWatchdog() {
        watchdogJob?.cancel()
        watchdogJob = null
    }

    private fun requestRecovery(token: Long) {
        commands.recover(token) {
            val cfg = lastConfigText ?: return@recover
            val exitHost = lastExitHost
            val stage = recoveryStage++
            ru.larp.warp.util.Diagnostics.event("WG: восстановление stage=$stage session=${commands.generation()}")
            connectionAction {
                when {
                    stage >= 2 -> Result.failure(IllegalStateException("Туннель не отвечает даже после переподключения. VPN отключён."))
                    stage == 1 && lastAutoProfile -> startWithAutoFallbackInternal(
                        cfg, WarpEndpoints.CANDIDATES.map { it.endpoint }, resetRecovery = false,
                    )
                    else -> startInternal(cfg, exitHost, resetRecovery = false)
                }
            }
        }
    }

    /**
     * Проба одного эндпоинта для сканера: поднимает туннель с подменённым
     * Endpoint, ждёт handshake, узнаёт коло через trace и гасит туннель.
     * Вызывать только при выключенном VPN — метод крушит состояние бэкенда.
     */
    suspend fun probeEndpoint(
        configText: String,
        endpoint: String,
        handshakeTimeoutMs: Long = CONNECT_ATTEMPT_TIMEOUT_MS,
    ): EndpointProbe = commands.run { withContext(Dispatchers.IO) {
        cancelMonitoring()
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
        handshakeTimeoutMs: Long = CONNECT_ATTEMPT_TIMEOUT_MS,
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
                    fetchColo(urls = listOf(TRACE_URLS[0]), timeoutMs = PROBE_TRACE_TIMEOUT_MS)
                        ?: let {
                            delay(200)
                            fetchColo(urls = listOf(TRACE_URLS[0]), timeoutMs = PROBE_TRACE_TIMEOUT_MS)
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

    /**
     * cdn-cgi/trace — только пока туннель поднят (иначе ответ придёт с прямого
     * маршрута и покажет коло провайдера). 1.1.1.1 отвечает по IP без DNS.
     * Возвращает пару (colo, exitIp), где exitIp — IP, под которым запрос
     * вышел наружу (строка ip= в ответе trace).
     */
    private suspend fun fetchTrace(
        urls: List<String> = TRACE_URLS,
        timeoutMs: Int = 8_000,
    ): Pair<String, String>? = withContext(Dispatchers.IO) {
        for (url in urls) {
            currentCoroutineContext().ensureActive()
            try {
                val conn = URL(url).openConnection() as HttpURLConnection
                try {
                    conn.requestMethod = "GET"
                    conn.connectTimeout = timeoutMs
                    conn.readTimeout = timeoutMs
                    if (conn.responseCode in 200..299) {
                        val text = conn.inputStream.bufferedReader().use { it.readText() }
                        val colo = Regex("^colo=(\\w+)$", RegexOption.MULTILINE).find(text)?.groupValues?.get(1)
                        val ip = Regex("^ip=(.+)$", RegexOption.MULTILINE).find(text)?.groupValues?.get(1)?.trim()
                        if (colo != null && ip != null) return@withContext colo to ip
                        if (colo != null) return@withContext colo to ""
                    }
                } finally {
                    conn.disconnect()
                }
            } catch (t: CancellationException) {
                throw t
            } catch (t: Exception) {
                Log.d(tag, "Colo trace failed for $url: ${t.message}")
            }
        }
        null
    }

    /** Коло (без проверки exit-IP) — используется сканером на WARP-конфиге. */
    private suspend fun fetchColo(
        urls: List<String> = TRACE_URLS,
        timeoutMs: Int = 8_000,
    ): String? = fetchTrace(urls, timeoutMs)?.first

    /** Активная проба живости туннеля: HTTP-запрос через туннель. */
    private suspend fun tunnelAliveProbe(): Boolean = withContext(Dispatchers.IO) {
        // Один URL и короткий таймаут: проба нужна быстро, долгий зависший
        // запрос на мёртвом дата-канале растягивает цикл вотчдога на ~30с
        val host = lastExitHost
        val trace = fetchTrace(urls = listOf(TRACE_URLS[0]), timeoutMs = 4_000)
        trace != null && (host == null || exitMatchesServer(host, trace.second))
    }

    /**
     * Обновление коло для поднятого туннеля. Для кастомных конфигов
     * (lastExitHost != null) значение засчитывается только при совпадении
     * exit-IP с сервером из Endpoint.
     */
    private suspend fun refreshColo(token: Long) {
        val expectedHost = lastExitHost
        val trace = fetchTrace()
        currentCoroutineContext().ensureActive()
        if (!commands.isCurrent(token) || _status.value !is TunnelStatus.Up) return
        if (trace == null) {
            Log.w(tag, "Colo trace unavailable")
            return
        }
        val (colo, exitIp) = trace
        val trusted = if (expectedHost == null) {
            true // WARP: AllowedIPs = 0.0.0.0/0, утечка невозможна
        } else {
            val matches = exitMatchesServer(expectedHost, exitIp)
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

    /**
     * Сверяет exit-IP из trace с сервером из Endpoint конфига.
     * Совпадение означает, что трафик действительно выходит через VPN-сервер,
     * и коло можно считать реальной точкой обработки.
     */
    private fun exitMatchesServer(expectedHost: String, exitIp: String): Boolean {
        if (exitIp.isEmpty()) return false
        return runCatching {
            java.net.InetAddress.getAllByName(expectedHost).any { it.hostAddress == exitIp }
        }.getOrDefault(false)
    }

    fun getEngineVersion(): String {
        return runCatching { backend.version }.getOrDefault("AmneziaWG 3.1")
    }

    private suspend fun waitForHandshake(timeoutMs: Long): Boolean {
        val startTime = android.os.SystemClock.elapsedRealtime()
        while (android.os.SystemClock.elapsedRealtime() - startTime < timeoutMs) {
            delay(250)
            try {
                val rawStats = runCatching { backend.getStatistics(tunnel) }.getOrNull()
                val lastHandshake = readHandshake(rawStats)
                val rx = rawStats?.totalRx() ?: 0L

                if (handshakeConfirmed(lastHandshake)) {
                    Log.i(tag, "Handshake confirmed! lastHandshakeSec=$lastHandshake, rxBytes=$rx")
                    return true
                }
            } catch (t: CancellationException) {
                throw t
            } catch (t: Exception) {
                Log.w(tag, "Handshake check tick error", t)
            }
        }
        return false
    }

    private fun startStatsPolling(endpoint: String) {
        stopStatsPolling()
        val token = commands.generation()
        pollJob = scope.launch {
            while (isActive) {
                delay(1000)
                // Статистика и хендшейк опрашиваются независимо: сбой одного
                // не должен замораживать показания счётчиков
                val rawStats = runCatching { backend.getStatistics(tunnel) }.getOrNull()
                val lastHandshake = readHandshake(rawStats)
                currentCoroutineContext().ensureActive()
                if (!commands.isCurrent(token) || _status.value !is TunnelStatus.Up) return@launch
                if (runCatching { backend.getState(tunnel) }.getOrNull() == Tunnel.State.DOWN) {
                    // Only our backend state establishes ownership; another VPN's
                    // onLost event must never stop/reclaim a new LARP session.
                    commands.recover(token) {
                        connectionAction<Unit> { Result.failure(IllegalStateException("VPN-служба остановлена системой или другим клиентом.")) }
                    }
                    return@launch
                }
                if (rawStats == null) {
                    Log.w(tag, "Stats poll failed, keeping last values")
                    continue
                }
                _stats.value = RealStats(
                    rxBytes = rawStats.totalRx(),
                    txBytes = rawStats.totalTx(),
                    lastHandshakeSec = lastHandshake,
                    endpoint = endpoint,
                    colo = lastColo,
                )
            }
        }
    }

    private fun stopStatsPolling() {
        pollJob?.cancel()
        pollJob = null
    }

    private fun readHandshake(stats: Statistics?): Long = latestHandshakeSeconds(
        runCatching { backend.getLastHandshake(tunnel) }.getOrDefault(-1L),
        stats?.peers()?.mapNotNull { stats.peer(it)?.latestHandshakeEpochMillis() } ?: emptyList(),
    )

    private class LarpTunnel(private val tunnelName: String) : Tunnel {
        override fun getName(): String = tunnelName
        override fun onStateChange(newState: Tunnel.State) {
            Log.d("LarpTunnel", "Tunnel $tunnelName changed state to $newState")
        }
    }
}
