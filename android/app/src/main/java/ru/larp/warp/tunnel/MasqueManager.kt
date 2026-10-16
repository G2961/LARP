package ru.larp.warp.tunnel

import android.content.Context
import android.content.Intent
import android.net.VpnService
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.larp.warp.vpn.MasqueRuntime
import ru.larp.warp.vpn.MasqueVpnService
import java.net.HttpURLConnection
import java.net.URL

/**
 * Менеджер MASQUE-туннеля (CONNECT-IP поверх HTTP/3, Go-библиотека из
 * larp-masque.aar на базе usque). Логика статусов зеркалит [LarpTunnelManager]:
 * Preparing -> Connecting (пробы связности) -> Up / Failed.
 *
 * Подтверждение связности честное: после поднятия интерфейса HTTP-запрос
 * cdn-cgi/trace уходит через туннель, по ответу узнаём и реальную коло.
 * Дальше супервизор в Go сам реконнектится при обрывах (AlwaysReconnect).
 */
class MasqueManager(private val context: Context) {

    companion object {
        private const val TAG = "MasqueManager"
        const val ENDPOINT_LABEL = "consumer-masque.cloudflareclient.com:443"
        private const val MTU = 1280
        private const val FD_TIMEOUT_MS = 10_000L
        private const val CONNECT_PROBES = 3
    }

    private val _status = MutableStateFlow<TunnelStatus>(TunnelStatus.Down)
    val status: StateFlow<TunnelStatus> = _status.asStateFlow()

    private val _colo = MutableStateFlow<String?>(null)
    val colo: StateFlow<String?> = _colo.asStateFlow()

    fun checkVpnPermission(): Intent? = VpnService.prepare(context)

    /**
     * Запуск MASQUE-туннеля. configJson — конфиг из Masque.register.
     * Успех подтверждается пробой trace через туннель (до 3 попыток).
     */
    suspend fun start(
        configJson: String,
        sni: String = "",
        useHttp2: Boolean = false,
    ): Result<Unit> = withContext(Dispatchers.IO) {
        _status.value = TunnelStatus.Preparing
        _colo.value = null
        MasqueRuntime.activeManager = this@MasqueManager

        MasqueRuntime.reset()
        MasqueRuntime.pendingConfig = MasqueRuntime.Config(configJson, MTU)
        try {
            context.startService(Intent(context, MasqueVpnService::class.java))
        } catch (t: Throwable) {
            Log.w(TAG, "startService failed", t)
            MasqueRuntime.onFdFailed()
        }

        val fd = MasqueRuntime.awaitFd(FD_TIMEOUT_MS)
        if (fd <= 0) {
            val msg = "Не удалось создать VPN-интерфейс для MASQUE."
            _status.value = TunnelStatus.Failed(msg)
            ru.larp.warp.util.Diagnostics.event("MASQUE: сбой — $msg")
            MasqueRuntime.pendingConfig = null
            return@withContext Result.failure(IllegalStateException(msg))
        }

        _status.value = TunnelStatus.Connecting(ENDPOINT_LABEL, 1)
        val startError = runCatching {
            ru.larp.warp.masque.masque.Masque.startTunnel(configJson, fd.toLong(), MTU.toLong(), sni, useHttp2)
        }.exceptionOrNull()
        if (startError != null) {
            Log.w(TAG, "Go startTunnel failed", startError)
            stop()
            val msg = "MASQUE не запустился: ${startError.message}"
            _status.value = TunnelStatus.Failed(msg)
            ru.larp.warp.util.Diagnostics.event("MASQUE: сбой — $msg")
            return@withContext Result.failure(IllegalStateException(msg))
        }

        // Проба связности: без неё «Подключено» было бы враньём
        var colo: String? = null
        for (attempt in 1..CONNECT_PROBES) {
            _status.value = TunnelStatus.Connecting(ENDPOINT_LABEL, attempt)
            colo = fetchColoTrace()
            if (colo != null) break
            if (attempt < CONNECT_PROBES) delay(1_000)
        }
        if (colo == null) {
            stop()
            val msg = "MASQUE-туннель не отвечает: trace через туннель не прошёл за $CONNECT_PROBES попытки."
            _status.value = TunnelStatus.Failed(msg)
            ru.larp.warp.util.Diagnostics.event("MASQUE: сбой — $msg")
            return@withContext Result.failure(IllegalStateException(msg))
        }

        _colo.value = colo
        _status.value = TunnelStatus.Up(ENDPOINT_LABEL)
        ru.larp.warp.util.Diagnostics.event("MASQUE: туннель поднят, colo=$colo")
        Log.i(TAG, "MASQUE tunnel UP, colo=$colo")
        Result.success(Unit)
    }

    /** Остановка: гасим Go-туннель и сервис. */
    fun stop() {
        runCatching { ru.larp.warp.masque.masque.Masque.stopTunnel() }
        runCatching { context.stopService(Intent(context, MasqueVpnService::class.java)) }
        MasqueRuntime.pendingConfig = null
        if (MasqueRuntime.activeManager === this) MasqueRuntime.activeManager = null
        _status.value = TunnelStatus.Down
        _colo.value = null
    }

    /** Система отозвала VPN (конфликт с другим VPN или юзер в настройках). */
    fun onSystemRevoke() {
        runCatching { ru.larp.warp.masque.masque.Masque.stopTunnel() }
        if (MasqueRuntime.activeManager === this) MasqueRuntime.activeManager = null
        _status.value = TunnelStatus.Down
        _colo.value = null
    }

    /**
     * cdn-cgi/trace: пока MASQUE VpnService поднят, трафик приложения
     * уходит в туннель, поэтому ответ приходит от PoP на выходе.
     */
    private fun fetchColoTrace(): String? {
        for (url in listOf("https://1.1.1.1/cdn-cgi/trace", "https://www.cloudflare.com/cdn-cgi/trace")) {
            try {
                val conn = URL(url).openConnection() as HttpURLConnection
                try {
                    conn.requestMethod = "GET"
                    conn.connectTimeout = 3_000
                    conn.readTimeout = 3_000
                    if (conn.responseCode in 200..299) {
                        val text = conn.inputStream.bufferedReader().use { it.readText() }
                        Regex("^colo=(\\w+)$", RegexOption.MULTILINE).find(text)?.groupValues?.get(1)
                            ?.let { return it }
                    }
                } finally {
                    conn.disconnect()
                }
            } catch (t: Throwable) {
                Log.d(TAG, "Colo trace failed for $url: ${t.message}")
            }
        }
        return null
    }
}
