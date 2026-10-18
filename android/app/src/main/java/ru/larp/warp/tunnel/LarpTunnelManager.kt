package ru.larp.warp.tunnel

import android.content.Context
import android.net.VpnService
import android.util.Log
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
import ru.larp.warp.data.WarpEndpoints
import org.amnezia.awg.backend.Backend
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
    private val scope = CoroutineScope(Dispatchers.Default + Job())

    private val backend: Backend by lazy { GoBackend(context.applicationContext) }
    private val tunnel = LarpTunnel("larp0")

    private val _status = MutableStateFlow<TunnelStatus>(TunnelStatus.Down)
    val status: StateFlow<TunnelStatus> = _status.asStateFlow()

    private val _stats = MutableStateFlow(RealStats())
    val stats: StateFlow<RealStats> = _stats.asStateFlow()

    private var pollJob: Job? = null
    private var watchdogJob: Job? = null

    @Volatile
    private var lastColo: String? = null

    // Параметры последнего запуска — нужны вотчдогу для ретрая
    private var lastConfigText: String? = null
    private var lastExitHost: String? = null
    private var lastEndpointLabel: String = "—"

    // Ступень восстановления вотчдога: 0 — ретрай тем же конфигом,
    // 1 — автофоллбэк по эндпоинтам, 2 — полный перезапуск туннеля
    // (эмуляция ручного выкл/вкл: после холодного старта дата-канал
    // стабильно оживает именно со второй попытки). Сбрасывается в start().
    private var recoveryStage = 0

    // Глубина наших служебных DOWN/UP (рестарты вкладываются друг в друга) —
    // вотчер VPN-сети не должен принимать их за перехват туннеля другим клиентом
    private val restartDepth = java.util.concurrent.atomic.AtomicInteger(0)

    // Страж зависшего Connecting: если статус не меняется дольше CONNECT_STUCK_MS,
    // коннект заглох (например, сеть сменилась посреди setState) — перезапуск
    @Volatile
    private var connectGuardFired = false
    private var connectGuardJob: Job? = null

    // Смена физической сети (Wi-Fi <-> LTE): сокет WG привязан к умершей сети
    private var networkSwitchJob: Job? = null
    @Volatile
    private var lastDefaultNetwork: android.net.Network? = null

    // Декларации обязаны стоять ВЫШЕ init-блока: registerVpnWatcher() внутри
    // init подписывает колбэк, и ConnectivityThread может дернуть onAvailable
    // до того, как Kotlin инициализирует свойства ниже — synchronized(null)
    // падал NPE и убивал весь процесс приложения
    private val vpnNetworks = mutableSetOf<android.net.Network>()
    private var vpnNetworkCallback: android.net.ConnectivityManager.NetworkCallback? = null

    companion object {
        /** Входящий трафик не растёт столько — считаем туннель мёртвым. */
        private const val DEAD_WINDOW_MS = 2_500L

        /**
         * Ответный handshake-пакет WireGuard весит 92 байта. Если после
         * подключения rx так и не вырос выше этого порога, данные через
         * туннель реально не ходят, даже если handshake «прошёл».
         */
        private const val HANDSHAKE_RX_FLOOR = 128L

        /**
         * Минимальный исходящий трафик за окно тишины для критерия
         * «шлём, но не получаем». Отфильтровывает keepalive-пакеты
         * (PersistentKeepalive): полностью неактивный туннель шлёт
         * ~32 байта раз в 25 секунд и не должен провоцировать
         * ложные переподключения.
         */
        private const val MIN_TX_FOR_DEAD = 512L

        /** Статус Connecting не меняется дольше этого — коннект завис, страж перезапускает туннель. */
        private const val CONNECT_STUCK_MS = 20_000L
        private const val HANDSHAKE_TIMEOUT_MS = 12_000L

        /** Попыток подключения по тумблеру и таймаут handshake на каждую. */
        private const val CONNECT_ATTEMPTS = 3
        private const val CONNECT_ATTEMPT_TIMEOUT_MS = 3_000L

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
        // Следим за VPN-сетью системы: если наш интерфейс пропал (пользователь
        // включил другой VPN-клиент), гасим наш статус — тумблер от/nginx-ается
        registerVpnWatcher()
        // Следим за физической сетью: при Wi-Fi <-> LTE сокет WG остаётся
        // привязан к умершей сети — дата-канал чернеет, нужен рестарт
        registerDefaultNetworkWatcher()
        // Страж зависшего Connecting: статус замер — коннект заглох, перезапуск
        scope.launch {
            _status.collect { s ->
                if (s is TunnelStatus.Connecting) {
                    armConnectGuard(s.endpoint, s.attempt)
                } else {
                    connectGuardJob?.cancel()
                    connectGuardJob = null
                }
            }
        }
    }

    private fun registerVpnWatcher() {
        if (vpnNetworkCallback != null) return
        val cm = context.getSystemService(android.net.ConnectivityManager::class.java) ?: return
        val request = android.net.NetworkRequest.Builder()
            .addTransportType(android.net.NetworkCapabilities.TRANSPORT_VPN)
            // По умолчанию запрос исключает VPN-сети — снимаем исключение
            .removeCapability(android.net.NetworkCapabilities.NET_CAPABILITY_NOT_VPN)
            .build()
        val callback = object : android.net.ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: android.net.Network) {
                synchronized(vpnNetworks) { vpnNetworks.add(network) }
            }

            override fun onLost(network: android.net.Network) {
                val wasOurs = synchronized(vpnNetworks) { vpnNetworks.remove(network) }
                val noVpnLeft = synchronized(vpnNetworks) { vpnNetworks.isEmpty() }
                val status = _status.value
                val busy = status is TunnelStatus.Up ||
                    status is TunnelStatus.Connecting ||
                    status is TunnelStatus.Preparing
                // Пустой сет обязателен: onLost старого интерфейса может прийти
                // уже ПОСЛЕ подъёма нового (выкл->вкл, ретрай, рестарт) — без
                // этой проверки вотчер гасил свежеподнятый туннель
                if (wasOurs && noVpnLeft && busy && restartDepth.get() == 0) {
                    Log.w(tag, "VPN network lost — tunnel taken over by another client")
                    ru.larp.warp.util.Diagnostics.event("WG: VPN перехвачен другим клиентом, гашу статус")
                    scope.launch { stop() }
                }
            }
        }
        runCatching { cm.registerNetworkCallback(request, callback) }
            .onSuccess { vpnNetworkCallback = callback }
            .onFailure { Log.w(tag, "registerNetworkCallback failed", it) }
    }

    /** Смена физической сети под поднятым туннелем: перезапуск на новом маршруте. */
    private fun registerDefaultNetworkWatcher() {
        if (networkSwitchJob != null) return
        val cm = context.getSystemService(android.net.ConnectivityManager::class.java) ?: return
        val request = android.net.NetworkRequest.Builder()
            .addCapability(android.net.NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .build()
        val callback = object : android.net.ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: android.net.Network) {
                val prev = lastDefaultNetwork
                lastDefaultNetwork = network
                // Первый колбэк после старта — просто запоминаем сеть
                if (prev == null || prev == network) return
                if (_status.value !is TunnelStatus.Up) return
                Log.w(tag, "Default network changed ($prev -> $network) — will restart tunnel")
                ru.larp.warp.util.Diagnostics.event("WG: сеть сменилась, перезапускаю туннель")
                // Гасим вотчдога сразу: иначе он увидит замершие счётчики
                // во время паузы рестарта и запустит своё восстановление
                stopWatchdog()
                networkSwitchJob?.cancel()
                networkSwitchJob = scope.launch {
                    // Дебаунс серий колбэков при переключении Wi-Fi <-> LTE
                    delay(1_500)
                    if (_status.value !is TunnelStatus.Up) return@launch
                    val cfg = lastConfigText ?: return@launch
                    restartTunnel(cfg, pauseMs = 1_500L)
                }
            }
        }
        runCatching { cm.registerNetworkCallback(request, callback) }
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
     * Поднят ли VPN на уровне системы — в т.ч. выживший после смерти процесса
     * приложения. Владельца система не сообщает, но для личного VPN-клиента
     * активный TRANSPORT_VPN на запуске приложения — это наш выживший туннель.
     */
    fun isSystemVpnActive(): Boolean {
        val cm = context.getSystemService(android.net.ConnectivityManager::class.java) ?: return false
        return runCatching {
            cm.allNetworks.any { net ->
                cm.getNetworkCapabilities(net)
                    ?.hasTransport(android.net.NetworkCapabilities.TRANSPORT_VPN) == true
            }
        }.getOrDefault(false)
    }

    /** Немедленный «Подключено» в UI на время тихого переподчинения туннеля. */
    fun showAdopted(endpointLabel: String) {
        lastEndpointLabel = endpointLabel
        _status.value = TunnelStatus.Up(endpointLabel)
    }

    /**
     * Тихое переподчинение выжившего туннеля: поднимаем его же конфиг через
     * GoBackend, не прогоняя статус через Preparing/Connecting — UI остаётся
     * «Подключено». Новая TUN-сессия вытесняет старую, управление
     * (стоп/стата/вотчдог) возвращается под этот процесс. Счётчики rx/tx после
     * смерти старого процесса не восстановить — идут с момента подхвата.
     */
    suspend fun adopt(configText: String, expectedExitHost: String? = null): Result<Unit> = withContext(Dispatchers.IO) {
        restartDepth.incrementAndGet()
        try {
            val config = Config.parse(BufferedReader(StringReader(configText)))
            val primaryEndpoint = config.peers.firstOrNull()?.endpoint?.orElse(null)?.let { ep ->
                "${ep.host}:${ep.port}"
            } ?: "—"
            backend.setState(tunnel, Tunnel.State.UP, config)
            lastConfigText = configText
            lastExitHost = expectedExitHost
            lastEndpointLabel = primaryEndpoint
            recoveryStage = 0
            connectGuardFired = false
            lastColo = null
            _status.value = TunnelStatus.Up(primaryEndpoint)
            startStatsPolling(primaryEndpoint)
            startWatchdog()
            ru.larp.warp.util.Diagnostics.event("WG: подхвачен выживший туннель ($primaryEndpoint)")
            scope.launch { refreshColo() }
            Result.success(Unit)
        } catch (t: Throwable) {
            Log.e(tag, "Tunnel adopt failed", t)
            _status.value = TunnelStatus.Down
            Result.failure(t)
        } finally {
            restartDepth.decrementAndGet()
        }
    }

    /**
     * Запуск туннеля с переданным текстом конфигурации WG/AWG.
     *
     * @param expectedExitHost хост/IP из Endpoint конфига. Для кастомных конфигов
     * (не WARP) коло от cdn-cgi/trace засчитывается только если exit-IP совпадает
     * с сервером: при частичном AllowedIPs запрос может утечь мимо туннеля,
     * и trace покажет коло провайдера, а не реальную точку обработки трафика.
     * @param attempts число попыток handshake на одном эндпоинте. Для авто-профиля
     * с перебором (startWithAutoFallback) вызывается с 1: мёртвый эндпоинт не должен
     * съедать 3 попытки по 3с до начала фоллбэка.
     * @param quietFailure не выставлять статус Failed при неудаче: автофоллбэк сам
     * решает, когда неудача финальная, иначе UI покажет диалог ошибки посреди перебора.
     * @param resetRecovery сбросить счётчики восстановления (ступень вотчдога и
     * страж зависшего коннекта). true — только для пользовательских запусков;
     * внутренние вызовы восстановлений передают false, иначе цикл бесконечен.
     */
    suspend fun start(
        configText: String,
        expectedExitHost: String? = null,
        attempts: Int = CONNECT_ATTEMPTS,
        quietFailure: Boolean = false,
        resetRecovery: Boolean = true,
    ): Result<Unit> = withContext(Dispatchers.IO) {
        // Цикл попыток гасит интерфейс между попытками — глушим вотчер VPN
        restartDepth.incrementAndGet()
        try {
            if (resetRecovery) {
                recoveryStage = 0
                connectGuardFired = false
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

            // До 3 попыток: если handshake не прошёл за 3 секунды, гасим
            // туннель и поднимаем заново. Успех на любой попытке — работаем.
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
                try {
                    backend.setState(tunnel, Tunnel.State.DOWN, null)
                } catch (ignored: Exception) {}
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
            lastExitHost = expectedExitHost
            lastEndpointLabel = primaryEndpoint

            _status.value = TunnelStatus.Up(primaryEndpoint)
            ru.larp.warp.util.Diagnostics.event("WG: туннель поднят ($primaryEndpoint)")
            lastColo = null
            startStatsPolling(primaryEndpoint)
            startWatchdog()

            // Коло узнаём постфактум через cdn-cgi/trace (см. refreshColo)
            scope.launch { refreshColo() }

            Log.i(tag, "VPN tunnel UP and handshake confirmed, endpoint=$primaryEndpoint")
            Result.success(Unit)
        } catch (t: Throwable) {
            Log.e(tag, "Failed to start tunnel", t)
            val errorMsg = t.localizedMessage ?: "Не удалось поднять VPN-туннель"
            if (!quietFailure) {
                _status.value = TunnelStatus.Failed(errorMsg)
            }
            Result.failure(t)
        } finally {
            restartDepth.decrementAndGet()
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
    suspend fun startWithAutoFallback(
        configText: String,
        candidates: List<String>,
        resetRecovery: Boolean = true,
    ): Result<String> = withContext(Dispatchers.IO) {
        val current = WarpEndpoints.extractEndpoint(configText)
        val direct = start(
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
            // Тумблер погасили, пока шёл перебор — выходим
            if (_status.value is TunnelStatus.Down) {
                return@withContext Result.failure(IllegalStateException("Подключение отменено"))
            }
            // Текущий эндпоинт только что не ответил — не тратим на него ещё одну пробу
            if (endpoint == current) continue
            _status.value = TunnelStatus.Connecting(endpoint, index + 1)
            val probe = probeEndpoint(configText, endpoint)
            if (!probe.reachable) continue
            if (probe.colo == null) {
                // Дата-канал не подтверждён — держим как запасной и ищем дальше
                if (handshakeOnly == null) handshakeOnly = endpoint
                continue
            }
            val result = start(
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
            val result = start(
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
        val msg = "Ни один эндпоинт не ответил — проверь интернет или блокировку протокола."
        _status.value = TunnelStatus.Failed(msg)
        Result.failure(IllegalStateException(msg))
    }

    /**
     * Остановка туннеля.
     */
    suspend fun stop() = withContext(Dispatchers.IO) {
        stopStatsPolling()
        stopWatchdog()
        try {
            backend.setState(tunnel, Tunnel.State.DOWN, null)
        } catch (t: Throwable) {
            Log.w(tag, "Error while stopping tunnel", t)
        } finally {
            lastColo = null
            _status.value = TunnelStatus.Down
            _stats.value = RealStats()
        }
    }

    /**
     * Вотчдог входящего трафика: стартует ровно с момента «Подключено».
     * Критерий мёртвого туннеля — исходящий трафик активно растёт в скользящем
     * окне DEAD_WINDOW_MS, а входящий за то же окно не пришёл ни разу:
     * кто-то реально пользуется интернетом и не получает ответов. Частный
     * случай — rx так и не вырос выше handshake-пакета после коннекта.
     * Оба счётчика стоят — туннель просто простаивает: здоровый неактивный
     * туннель (rx замер на handshake-байтах, проба живости проходит) раньше
     * ложно ретраился по кругу.
     * Keepalive-пакеты в окно не помещаются (~32 Б каждые 25 с) и ложных
     * срабатываний не дают.
     * Вердикт запускает ступенчатое восстановление: ретрай тем же
     * конфигом → автофоллбэк по эндпоинтам (WARP) → полный перезапуск туннеля.
     * Если не помогло ничего — туннель отключается с сообщением пользователю.
     */
    private fun startWatchdog() {
        stopWatchdog()
        watchdogJob = scope.launch {
            // Запас после установления соединения: первые секунды после холодного
            // старта дата-канал прогревается (маршруты, DNS, Go-рантайм) —
            // преждевременный вердикт «мёртвый» убивал живеющий туннель
            delay(4_000)

            var lastRx = 0L
            var windowStart = System.currentTimeMillis()
            var txAtWindowStart = 0L
            // Сколько раз подряд проба «спасала» подозрительный туннель.
            // Полумёртвый туннель (маленькие пакеты до CF ходят, обычный
            // интернет нет) так не лечится — на третий раз принудительный ретрай.
            var suspicion = 0

            while (isActive) {
                delay(500)
                val rx = _stats.value.rxBytes
                val tx = _stats.value.txBytes
                val now = System.currentTimeMillis()

                if (rx > lastRx) {
                    // Входящий трафик идёт — туннель жив, открываем новое окно
                    lastRx = rx
                    suspicion = 0
                    windowStart = now
                    txAtWindowStart = tx
                    continue
                }

                // rx стоит: ждём конца окна
                if (now - windowStart < DEAD_WINDOW_MS) continue

                val stuckAtHandshake = rx <= HANDSHAKE_RX_FLOOR
                val txImbalance = (tx - txAtWindowStart) >= MIN_TX_FOR_DEAD
                // Вердикт только при активном исходящем: если оба счётчика стоят,
                // туннель просто простаивает — ретраить здоровый неактивный
                // туннель (проба живости при этом проходит) нельзя
                if (txImbalance) {
                    // Статистика бэкенда бывает врёт (замирает при живом туннеле),
                    // поэтому перед смертным приговором — активная проба:
                    // HTTP-запрос через туннель. Прошёл — туннель жив, окно в ноль.
                    if (tunnelAliveProbe() && suspicion < 2) {
                        suspicion++
                        Log.i(tag, "Watchdog suspicion #$suspicion disproved by trace probe")
                        lastRx = rx
                        windowStart = System.currentTimeMillis()
                        txAtWindowStart = tx
                        continue
                    }
                    Log.w(
                        tag,
                        "Tunnel considered dead (rx=$rx stuckAtHandshake=$stuckAtHandshake txInWindow=${tx - txAtWindowStart}) stage=$recoveryStage",
                    )
                    suspicion = 0

                    when (recoveryStage) {
                        0 -> {
                            // Ступень 1: быстрый ретрай тем же конфигом
                            ru.larp.warp.util.Diagnostics.event("WG: туннель молчит, ретрай")
                            recoveryStage = 1
                            retryConnection()
                        }
                        1 -> {
                            // Ступень 2: перебор эндпоинтов (только для WARP-конфига).
                            // start() внутри перезапустит вотчдога — текущая корутина завершается
                            val cfg = lastConfigText
                            if (lastExitHost == null && cfg != null) {
                                ru.larp.warp.util.Diagnostics.event("WG: автофоллбэк по эндпоинтам")
                                Log.w(tag, "Watchdog: endpoint fallback")
                                recoveryStage = 2
                                scope.launch {
                                    startWithAutoFallback(
                                        cfg,
                                        WarpEndpoints.CANDIDATES.map { it.endpoint },
                                        resetRecovery = false,
                                    )
                                }
                                return@launch
                            }
                            hardStop("Туннель не отвечает. VPN отключён.")
                            return@launch
                        }
                        2 -> {
                            // Ступень 3: полный перезапуск — эмуляция ручного выкл/вкл,
                            // который стабильно лечит дата-канал после смены сети
                            // или холодного старта
                            val cfg = lastConfigText
                            if (cfg == null) {
                                hardStop("Туннель не отвечает. VPN отключён.")
                                return@launch
                            }
                            ru.larp.warp.util.Diagnostics.event("WG: полный перезапуск туннеля")
                            Log.w(tag, "Watchdog: full tunnel restart")
                            recoveryStage = 3
                            scope.launch { restartTunnel(cfg) }
                            return@launch
                        }
                        else -> {
                            hardStop("Туннель не отвечает даже после переподключения. VPN отключён.")
                            return@launch
                        }
                    }
                    // Соединение восстановлено (ступень 1) — начинаем мониторинг заново
                    delay(1_000)
                    lastRx = _stats.value.rxBytes
                    windowStart = System.currentTimeMillis()
                    txAtWindowStart = _stats.value.txBytes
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

    /**
     * Полный перезапуск туннеля: DOWN, пауза, старт тем же конфигом.
     * Эмуляция ручного выкл/вкл — стабильно лечит дата-канал, мёртвый после
     * смены сети или холодного старта процесса.
     */
    private suspend fun restartTunnel(configText: String, pauseMs: Long = 2_000L) {
        restartDepth.incrementAndGet()
        try {
            stopStatsPolling()
            try {
                backend.setState(tunnel, Tunnel.State.DOWN, null)
            } catch (ignored: Throwable) {}
            lastColo = null
            _status.value = TunnelStatus.Connecting(lastEndpointLabel, 1)
            delay(pauseMs)
            // Поднимаем заново, только если пользователь за паузу сам не погасил
            // туннель (стоп переводит статус в Down)
            if (_status.value is TunnelStatus.Connecting) {
                start(configText, resetRecovery = false)
            }
        } finally {
            restartDepth.decrementAndGet()
        }
    }

    /**
     * Страж зависшего подключения: если статус Connecting с теми же
     * endpoint/attempt не меняется дольше CONNECT_STUCK_MS — коннект заглох
     * (как правило, сеть сменилась посреди setState). Один авторестарт на
     * пользовательское включение, затем — отключение с сообщением.
     */
    private fun armConnectGuard(endpoint: String, attempt: Int) {
        connectGuardJob?.cancel()
        connectGuardJob = scope.launch {
            delay(CONNECT_STUCK_MS)
            val s = _status.value
            if (s !is TunnelStatus.Connecting || s.endpoint != endpoint || s.attempt != attempt) return@launch
            Log.w(tag, "Connect stuck on $endpoint#$attempt for ${CONNECT_STUCK_MS}ms — recovering")
            ru.larp.warp.util.Diagnostics.event("WG: подключение зависло, перезапуск")
            val cfg = lastConfigText
            if (cfg == null || connectGuardFired) {
                restartDepth.incrementAndGet()
                try {
                    hardStop("Подключение зависло при ожидании handshake. VPN отключён — включи ещё раз.")
                } finally {
                    restartDepth.decrementAndGet()
                }
                return@launch
            }
            connectGuardFired = true
            restartTunnel(cfg)
        }
    }

    /**
     * Один ретрай: гасит туннель и поднимает его тем же конфигом.
     * true — соединение восстановлено и статус снова Up.
     */
    private suspend fun retryConnection(): Boolean {
        val configText = lastConfigText ?: return false
        lastColo = null
        restartDepth.incrementAndGet()
        try {
            return withContext(Dispatchers.IO) {
            try {
                try {
                    backend.setState(tunnel, Tunnel.State.DOWN, null)
                } catch (ignored: Throwable) {}

                val config = Config.parse(BufferedReader(StringReader(configText)))
                _status.value = TunnelStatus.Connecting(lastEndpointLabel, 1)
                backend.setState(tunnel, Tunnel.State.UP, config)
                if (!waitForHandshake(HANDSHAKE_TIMEOUT_MS)) {
                    Log.w(tag, "Retry handshake failed")
                    return@withContext false
                }

                _status.value = TunnelStatus.Up(lastEndpointLabel)
                startStatsPolling(lastEndpointLabel)
                scope.launch { refreshColo() }
                Log.i(tag, "Retry successful, tunnel is Up again")
                true
            } catch (t: Throwable) {
                Log.e(tag, "Retry error", t)
                false
            }
            }
        } finally {
            restartDepth.decrementAndGet()
        }
    }

    /** Полная остановка после неудачного ретрая — с сообщением пользователю. */
    private suspend fun hardStop(message: String) = withContext(Dispatchers.IO) {
        stopStatsPolling()
        stopWatchdog()
        try {
            backend.setState(tunnel, Tunnel.State.DOWN, null)
        } catch (ignored: Throwable) {}
        lastColo = null
        _status.value = TunnelStatus.Failed(message)
        _stats.value = RealStats()
    }

    /**
     * Проба одного эндпоинта для сканера: поднимает туннель с подменённым
     * Endpoint, ждёт handshake, узнаёт коло через trace и гасит туннель.
     * Вызывать только при выключенном VPN — метод крушит состояние бэкенда.
     */
    suspend fun probeEndpoint(
        configText: String,
        endpoint: String,
        handshakeTimeoutMs: Long = 4_000L,
    ): EndpointProbe = withContext(Dispatchers.IO) {
        var tunnelUp = false
        try {
            val adjusted = WarpEndpoints.applyEndpoint(configText, endpoint)
            val config = Config.parse(BufferedReader(StringReader(adjusted)))
            backend.setState(tunnel, Tunnel.State.UP, config)
            tunnelUp = true

            val started = System.currentTimeMillis()
            val confirmed = waitForHandshake(handshakeTimeoutMs)
            val latency = System.currentTimeMillis() - started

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
                } catch (t: Throwable) {
                    Log.w(tag, "Probe trace failed for $endpoint", t)
                    null
                }
                EndpointProbe(endpoint, reachable = true, latencyMs = latency, colo = colo, error = null)
            }
        } catch (t: Throwable) {
            Log.w(tag, "Probe $endpoint failed", t)
            EndpointProbe(endpoint, reachable = false, latencyMs = 0L, colo = null, error = t.message ?: "ошибка")
        } finally {
            if (tunnelUp) {
                try {
                    backend.setState(tunnel, Tunnel.State.DOWN, null)
                } catch (ignored: Throwable) {
                }
            }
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
            } catch (t: Throwable) {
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
        fetchTrace(urls = listOf(TRACE_URLS[0]), timeoutMs = 4_000) != null
    }

    /**
     * Обновление коло для поднятого туннеля. Для кастомных конфигов
     * (lastExitHost != null) значение засчитывается только при совпадении
     * exit-IP с сервером из Endpoint.
     */
    private suspend fun refreshColo() {
        val trace = fetchTrace()
        if (trace == null) {
            Log.w(tag, "Colo trace unavailable")
            return
        }
        val (colo, exitIp) = trace
        val expectedHost = lastExitHost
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
        val startTime = System.currentTimeMillis()
        while (System.currentTimeMillis() - startTime < timeoutMs) {
            delay(250)
            try {
                val lastHandshake = backend.getLastHandshake(tunnel)
                val rawStats = backend.getStatistics(tunnel)
                val rx = rawStats.totalRx()

                // Хендшейк успешен, если:
                // 1) Ядро зафиксировало положительное время последнего хендшейка
                // 2) Либо получен ответный пакет размером >= 92 байт (размер WireGuard handshake response)
                if (lastHandshake > 0L || rx >= 92L) {
                    Log.i(tag, "Handshake confirmed! lastHandshakeSec=$lastHandshake, rxBytes=$rx")
                    return true
                }
            } catch (t: Throwable) {
                Log.w(tag, "Handshake check tick error", t)
            }
        }
        return false
    }

    private fun startStatsPolling(endpoint: String) {
        stopStatsPolling()
        pollJob = scope.launch {
            while (isActive) {
                delay(1000)
                // Статистика и хендшейк опрашиваются независимо: сбой одного
                // не должен замораживать показания счётчиков
                val rawStats = runCatching { backend.getStatistics(tunnel) }.getOrNull()
                val lastHandshake = runCatching { backend.getLastHandshake(tunnel) }.getOrElse { -1L }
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

    private class LarpTunnel(private val tunnelName: String) : Tunnel {
        override fun getName(): String = tunnelName
        override fun onStateChange(newState: Tunnel.State) {
            Log.d("LarpTunnel", "Tunnel $tunnelName changed state to $newState")
        }
    }
}
