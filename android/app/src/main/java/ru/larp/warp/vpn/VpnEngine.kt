package ru.larp.warp.vpn

import android.content.Context
import android.content.Intent
import android.util.Log
import org.amnezia.awg.backend.GoBackend
import org.amnezia.awg.backend.Statistics
import org.amnezia.awg.backend.StatusCallback
import org.amnezia.awg.backend.Tunnel
import org.amnezia.awg.config.Config
import java.io.ByteArrayInputStream

/**
 * Мост между нашим UI и движком AmneziaWG (tunnel-release.aar).
 *
 * Один экземпляр на приложение (создаётся в [ru.larp.warp.LarpApp]).
 * Поток вызовов запуска туннеля:
 *   1. [prepareVpn] — если вернёт Intent, UI должен показать системный диалог
 *      разрешения VPN (через ActivityResultContracts) и затем вызвать [turnOn].
 *   2. [turnOn] поднимает VpnService и дёргает backend.setState(UP).
 *   3. [turnOff] — backend.setState(DOWN).
 *
 * Вся нативная магия (JNI к amneziawg-go, TUN-файл, крипто) спрятана в GoBackend.
 */
class VpnEngine(private val context: Context) {

    private val backend: GoBackend by lazy { GoBackend(context) }
    private var tunnel: LarpTunnel? = null

    /** Колбэк изменения состояния туннеля (UP/DOWN). */
    var onStateChange: ((Tunnel.State) -> Unit)? = null

    /** Колбэк изменения статуса подключения (хендшейк успешен/нет). */
    var onConnectionStatus: ((Boolean) -> Unit)? = null

    init {
        backend.setStatusCallback(StatusCallback { connected ->
            Log.d(TAG, "connection status: $connected")
            onConnectionStatus?.invoke(connected)
        })
    }

    /**
     * Проверяет, есть ли разрешение на VPN.
     */
    fun prepareVpn(): Intent? = GoBackend.VpnService.prepare(context)

    /**
     * Запустить туннель с переданным конфигом (текст .conf AmneziaWG/WireGuard).
     * @throws Exception если конфиг невалиден или VPN не авторизован.
     */
    fun turnOn(configText: String, tunnelName: String = "larp") {
        val config = Config.parse(
            ByteArrayInputStream(configText.toByteArray(Charsets.UTF_8))
        )
        val safeName = tunnelName.lowercase()
            .replace(Regex("[^a-z0-9_=+.-]"), "")
            .take(15)
            .ifEmpty { "larp" }

        val t = LarpTunnel(safeName) { state ->
            Log.d(TAG, "tunnel state: $state")
            onStateChange?.invoke(state)
        }
        tunnel = t
        backend.setState(t, Tunnel.State.UP, config)
    }

    /** Остановить туннель. */
    fun turnOff() {
        val t = tunnel ?: return
        runCatching { backend.setState(t, Tunnel.State.DOWN, null) }
    }

    /**
     * Снять живую телеметрию туннеля (rx/tx байты, последний хендшейк).
     * @return null если туннеля нет или статистика недоступна.
     */
    fun getStats(): TunnelStats? {
        val t = tunnel ?: return null
        return runCatching {
            val s: Statistics = backend.getStatistics(t)
            val now = System.currentTimeMillis()
            // Самый свежий хендшейк среди всех пиров.
            val lastHs = s.peers().mapNotNull { s.peer(it)?.latestHandshakeEpochMillis }.maxOrNull() ?: 0L
            TunnelStats(
                rxBytes = s.totalRx(),
                txBytes = s.totalTx(),
                lastHandshakeMs = lastHs,
                nowMs = now,
            )
        }.onFailure { Log.w(TAG, "getStats failed", it) }.getOrNull()
    }

    /** Версия бэкенда (amneziawg-go) — для диагностики. */
    fun version(): String = runCatching { backend.version }.getOrDefault("?")

    companion object {
        private const val TAG = "LARP/VpnEngine"
    }
}

/** Живая телеметрия туннеля для карточек статов. */
data class TunnelStats(
    val rxBytes: Long,
    val txBytes: Long,
    /** Epoch-ms последнего хендшейка (0 — не было). */
    val lastHandshakeMs: Long,
    val nowMs: Long,
) {
    /** Секунд назад был последний хендшейк. */
    val handshakenSecondsAgo: Long
        get() = if (lastHandshakeMs <= 0) Long.MAX_VALUE else ((nowMs - lastHandshakeMs) / 1000)
}

