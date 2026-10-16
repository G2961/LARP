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
    data object Connecting : TunnelStatus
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

    @Volatile
    private var lastColo: String? = null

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

            _status.value = TunnelStatus.Connecting

            // Поднятие туннеля через GoBackend
            backend.setState(tunnel, Tunnel.State.UP, config)

            // Ждём реального подтверждения связи от сервера:
            // ответный handshake пакет (rx >= 92 байта) либо подтверждение ядром (lastHandshake > 0).
            val handshakeConfirmed = waitForHandshake(timeoutMs = 12_000L)
            if (!handshakeConfirmed) {
                Log.w(tag, "Handshake timeout: server $primaryEndpoint did not respond")
                try {
                    backend.setState(tunnel, Tunnel.State.DOWN, null)
                } catch (ignored: Exception) {}
                val msg = "Сервер $primaryEndpoint не ответил на handshake (0 байт получено). Проверьте доступность узла или блокировку протокола."
                _status.value = TunnelStatus.Failed(msg)
                return@withContext Result.failure(IllegalStateException(msg))
            }

            _status.value = TunnelStatus.Up(primaryEndpoint)
            lastColo = null
            startStatsPolling(primaryEndpoint)

            // Коло узнаём постфактум через cdn-cgi/trace: GoBackend не исключает
            // трафик самого приложения, поэтому запрос уходит в туннель и попадает
            // на тот PoP, где приземлился handshake.
            scope.launch {
                val trace = fetchTrace()
                if (trace == null) {
                    Log.w(tag, "Colo trace unavailable")
                    return@launch
                }
                val (colo, exitIp) = trace
                val trusted = if (expectedExitHost == null) {
                    true // WARP: AllowedIPs = 0.0.0.0/0, утечка невозможна
                } else {
                    val matches = exitMatchesServer(expectedExitHost, exitIp)
                    if (!matches) {
                        Log.w(tag, "Colo untrusted: trace exit $exitIp != server $expectedExitHost, traffic leaks past tunnel")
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
                try {
                    val rawStats = backend.getStatistics(tunnel)
                    val lastHandshake = backend.getLastHandshake(tunnel)
                    _stats.value = RealStats(
                        rxBytes = rawStats.totalRx(),
                        txBytes = rawStats.totalTx(),
                        lastHandshakeSec = lastHandshake,
                        endpoint = endpoint,
                        colo = lastColo,
                    )
                } catch (t: Throwable) {
                    Log.w(tag, "Stats poll error", t)
                }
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
