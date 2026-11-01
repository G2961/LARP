package ru.larp.warp.tunnel

/**
 * Окно тишины входящего трафика, после которого туннель считается подозрительным.
 * Должно совпадать со значением в [needsRecovery] — там же и используется.
 */
internal const val DEAD_WINDOW_MS = 15_000L

/**
 * Минимальный исходящий трафик за окно тишины для критерия «шлём, но не получаем».
 * Отфильтровывает keepalive (PersistentKeepalive): неактивный туннель шлёт
 * ~32 байта раз в 25 секунд и не должен провоцировать ложные переподключения.
 */
internal const val MIN_TX_FOR_DEAD = 512L

/** Counters are data bytes, not a raw 92-byte WireGuard handshake packet. */
internal fun handshakeConfirmed(lastHandshakeSec: Long): Boolean = lastHandshakeSec > 0L

internal fun latestHandshakeSeconds(backendSeconds: Long, peerEpochMillis: List<Long>): Long =
    maxOf(backendSeconds, (peerEpochMillis.maxOrNull() ?: 0L) / 1_000L)

/** Idle/keepalive-only tunnels must not be restarted. A successful probe vetoes recovery. */
internal fun needsRecovery(txDelta: Long, quietMs: Long, probeAlive: Boolean): Boolean =
    txDelta >= MIN_TX_FOR_DEAD && quietMs >= DEAD_WINDOW_MS && !probeAlive

/**
 * Скользящее окно живости туннеля по счётчикам ядра.
 *
 * Вердикт «мёртв» возможен только когда исходящий трафик активно растёт, а
 * входящий за то же окно не пришёл ни разу: кто-то реально пользуется
 * интернетом и не получает ответов. Оба счётчика стоят — туннель простаивает.
 */
internal class TrafficWindow(nowMs: Long, rxBytes: Long, txBytes: Long) {
    private var lastRx = rxBytes
    private var quietSinceMs = nowMs
    private var txAtQuietStart = txBytes

    fun reset(nowMs: Long, rxBytes: Long, txBytes: Long) {
        lastRx = rxBytes
        quietSinceMs = nowMs
        txAtQuietStart = txBytes
    }

    /** true — нужна активная проба: окно тишины истекло при растущем tx. */
    fun suspicious(nowMs: Long, rxBytes: Long, txBytes: Long): Boolean {
        if (rxBytes != lastRx || txBytes < txAtQuietStart) {
            reset(nowMs, rxBytes, txBytes)
            return false
        }
        if (nowMs - quietSinceMs < DEAD_WINDOW_MS) return false
        if (needsRecovery(txBytes - txAtQuietStart, nowMs - quietSinceMs, probeAlive = false)) return true
        // Живой простой или одни keepalive: окно открываем заново, иначе tx копится вечно.
        reset(nowMs, rxBytes, txBytes)
        return false
    }
}

/** Recovery attempts are consecutive failures, not a lifetime session quota. */
internal class RecoveryBudget {
    private var stage = 0
    private var stableSinceMs = 0L

    fun reset() { stage = 0 }
    fun connected(nowMs: Long) { stableSinceMs = nowMs }
    fun unhealthy(nowMs: Long) { stableSinceMs = nowMs }
    fun healthy(nowMs: Long) {
        if (nowMs - stableSinceMs >= STABLE_RESET_MS) reset()
    }

    fun nextStage(): Int? = if (stage < MAX_STAGES) stage++ else null

    companion object {
        private const val STABLE_RESET_MS = 60_000L
        private const val MAX_STAGES = 3
    }
}
