package ru.larp.warp.tunnel

import org.amnezia.awg.backend.GoBackend
import org.amnezia.awg.backend.Tunnel

/**
 * Чтение счётчиков и состояния из нативного ядра AmneziaWG.
 *
 * Один JNI-вызов UAPI на срез: ядро отдаёт конфиг целиком, из него берутся
 * байты всех peers и максимальное время handshake. Отдельный
 * `getLastHandshake` не вызывается — он делает второй такой же дамп.
 */
internal class TunnelStatsReader(private val backend: GoBackend, private val tunnel: Tunnel) {

    /**
     * null — данных нет (ядро ещё не отдало конфиг): показываем прошлые значения,
     * а не нули. Нули обнуляли бы счётчики в UI и ломали критерий вотчдога.
     */
    fun read(): TunnelSample? {
        // getState — сравнение ссылок в AAR, без обращения к нативному слою.
        val backendDown = runCatching { backend.getState(tunnel) }.getOrNull() == Tunnel.State.DOWN
        if (backendDown) return TunnelSample(0L, 0L, -1L, backendDown = true)
        val stats = runCatching { backend.getStatistics(tunnel) }.getOrNull() ?: return null
        val peers = stats.peers().mapNotNull { stats.peer(it) }
        if (peers.isEmpty()) return null
        val handshakeMs = peers.maxOf { it.latestHandshakeEpochMillis() }
        return TunnelSample(
            rxBytes = stats.totalRx(),
            txBytes = stats.totalTx(),
            lastHandshakeSec = latestHandshakeSeconds(0L, listOf(handshakeMs)),
            backendDown = backendDown,
        )
    }

    /** Есть ли подтверждённый handshake — единственный признак живой связи с peer. */
    fun handshakeSeen(): Boolean = read()?.let { handshakeConfirmed(it.lastHandshakeSec) } == true
}
