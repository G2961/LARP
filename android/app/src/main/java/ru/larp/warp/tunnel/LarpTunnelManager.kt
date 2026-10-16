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

    private var retryAttempted = false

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
        private const val HANDSHAKE_TIMEOUT_MS = 12_000L

        /** Попыток подключения по тумблеру и таймаут handshake на каждую. */
        private const val CONNECT_ATTEMPTS = 3
        private const val CONNECT_ATTEMPT_TIMEOUT_MS = 3_000L
    }

    init {
        // Следим за VPN-сетью системы: если наш интерфейс пропал (пользователь
        // включил другой VPN-клиент), гасим наш статус — тумблер от/nginx-ается
        registerVpnWatcher()
    }

    private val vpnNetworks = mutableSetOf<android.net.Network>()
    private var vpnNetworkCallback: android.net.ConnectivityManager.NetworkCallback? = null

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
                val status = _status.value
                val busy = status is TunnelStatus.Up ||
                    status is TunnelStatus.Connecting ||
                    status is TunnelStatus.Preparing
                if (wasOurs && busy) {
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
    suspend fun start(configText: String, expectedExitHost: String? = null): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            _status.value = TunnelStatus.Preparing

            // Валидация и парсинг конфига через парсер AmneziaWG
            val config = try {
                Config.parse(BufferedReader(StringReader(configText)))
            } catch (e: Exception) {
                val msg = "Ошибка в конфиге: ${e.localizedMessage ?: e.javaClass.simpleName}"
                _status.value = TunnelStatus.Failed(msg)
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
            for (attempt in 1..CONNECT_ATTEMPTS) {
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
                val msg = "Сервер $primaryEndpoint не ответил за $CONNECT_ATTEMPTS попытки. Проверьте доступность узла или блокировку протокола."
                _status.value = TunnelStatus.Failed(msg)
                return@withContext Result.failure(IllegalStateException(msg))
            }

            // Запоминаем параметры запуска для вотчдога (ретрай тем же конфигом)
            lastConfigText = configText
            lastExitHost = expectedExitHost
            lastEndpointLabel = primaryEndpoint
            retryAttempted = false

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
            _status.value = TunnelStatus.Failed(errorMsg)
            Result.failure(t)
        }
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
     * Два критерия мёртвого туннеля:
     *  1) rx так и не превысил размер handshake-пакета — соединение
     *     «установилось», но данные не идут (типично после сворачивания
     *     приложения или смены сети). Одноразовый: как только rx перевалил
     *     порог, критерий не срабатывает до конца сессии;
     *  2) за скользящее окно DEAD_WINDOW_MS не пришло ни байта, при этом
     *     исходящий трафик в том же окне заметен — путь умер посреди работы.
     * Keepalive-пакеты в окно не помещаются (~32 Б каждые 25 с) и ложных
     * срабатываний у простаивающего живого туннеля не дают.
     * В обоих случаях выполняется один ретрай тем же конфигом; если и он
     * не помог — туннель отключается с сообщением пользователю.
     */
    private fun startWatchdog() {
        stopWatchdog()
        watchdogJob = scope.launch {
            // Небольшой запас после установления соединения
            delay(1_000)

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
                if (stuckAtHandshake || txImbalance) {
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
                        "Tunnel considered dead (rx=$rx stuckAtHandshake=$stuckAtHandshake txInWindow=${tx - txAtWindowStart})",
                    )
                    suspicion = 0

                    if (retryAttempted) {
                        Log.w(tag, "Retry already used — stopping tunnel")
                        ru.larp.warp.util.Diagnostics.event("WG: ретрай не помог, отключаю туннель")
                        hardStop(
                            "Туннель снова не отвечает после переподключения. VPN отключён.",
                        )
                        return@launch
                    }
                    ru.larp.warp.util.Diagnostics.event("WG: туннель молчит, ретрай")
                    val recovered = retryConnection()
                    if (!recovered) {
                        Log.w(tag, "Retry failed — stopping tunnel")
                        ru.larp.warp.util.Diagnostics.event("WG: ретрай не удался, отключаю туннель")
                        hardStop(
                            "Туннель не отвечает: входящего трафика нет даже после переподключения. VPN отключён.",
                        )
                        return@launch
                    }
                    // Соединение восстановлено — начинаем мониторинг заново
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
     * Один ретрай: гасит туннель и поднимает его тем же конфигом.
     * true — соединение восстановлено и статус снова Up.
     */
    private suspend fun retryConnection(): Boolean {
        val configText = lastConfigText ?: return false
        retryAttempted = true
        lastColo = null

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
                val colo = fetchColo()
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
    private suspend fun fetchTrace(): Pair<String, String>? = withContext(Dispatchers.IO) {
        for (url in listOf("https://1.1.1.1/cdn-cgi/trace", "https://www.cloudflare.com/cdn-cgi/trace")) {
            try {
                val conn = URL(url).openConnection() as HttpURLConnection
                try {
                    conn.requestMethod = "GET"
                    conn.connectTimeout = 8_000
                    conn.readTimeout = 8_000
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
    private suspend fun fetchColo(): String? = fetchTrace()?.first

    /** Активная проба живости туннеля: HTTP-запрос через туннель. */
    private suspend fun tunnelAliveProbe(): Boolean = withContext(Dispatchers.IO) {
        fetchTrace() != null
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
