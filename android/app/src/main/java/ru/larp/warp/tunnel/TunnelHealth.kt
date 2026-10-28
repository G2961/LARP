package ru.larp.warp.tunnel

/** Counters are data bytes, not a raw 92-byte WireGuard handshake packet. */
internal fun handshakeConfirmed(lastHandshakeSec: Long): Boolean = lastHandshakeSec > 0L

internal fun latestHandshakeSeconds(backendSeconds: Long, peerEpochMillis: List<Long>): Long =
    maxOf(backendSeconds, (peerEpochMillis.maxOrNull() ?: 0L) / 1_000L)

/** Idle/keepalive-only tunnels must not be restarted. A successful probe vetoes recovery. */
internal fun needsRecovery(txDelta: Long, quietMs: Long, probeAlive: Boolean): Boolean =
    txDelta >= 512L && quietMs >= 15_000L && !probeAlive
