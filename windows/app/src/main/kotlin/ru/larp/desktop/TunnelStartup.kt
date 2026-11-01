package ru.larp.desktop

import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlin.coroutines.coroutineContext

internal enum class HandshakeResult { CONNECTED, ENGINE_TIMEOUT, HANDSHAKE_TIMEOUT, SERVICE_STOPPED, START_FAILED }

internal class RetryableTunnelStartException(message: String) : Exception(message)

internal data class StartupObservation(val running: Boolean, val stats: TunnelStats?)

/** SCM Running and a usable UAPI are different milestones, especially on first launch. */
internal class HandshakeWaiter(
    private val nowMs: () -> Long = { System.nanoTime() / 1_000_000 },
    private val pause: suspend (Long) -> Unit = { delay(it) },
    private val readinessTimeoutMs: Long = 10_000,
    private val pollIntervalMs: Long = 100,
) {
    suspend fun await(
        sinceSec: Long,
        handshakeTimeoutMs: Long,
        observe: () -> StartupObservation,
        onStats: (TunnelStats) -> Unit,
        onReady: () -> Unit,
        engineReadyTimeoutMs: Long = readinessTimeoutMs,
        retryGraceMs: Long = 0,
        onSoftRetry: () -> Unit = {},
    ): HandshakeResult {
        require(handshakeTimeoutMs > 0 && engineReadyTimeoutMs > 0 && pollIntervalMs > 0 && retryGraceMs >= 0)
        val readyDeadline = nowMs() + engineReadyTimeoutMs
        var handshakeDeadline: Long? = null
        var graceUsed = false
        while (true) {
            coroutineContext.ensureActive()
            val observation = observe()
            if (!observation.running) return HandshakeResult.SERVICE_STOPPED
            val stats = observation.stats
            if (stats != null) {
                if (handshakeDeadline == null) {
                    handshakeDeadline = nowMs() + handshakeTimeoutMs
                    onReady()
                }
                onStats(stats)
                coroutineContext.ensureActive()
                // Preserve the release's two-second clock tolerance; freshness
                // comes from the new stats file, never lastGoodStats fallback.
                if (stats.lastHandshakeSec > 0 && stats.lastHandshakeSec >= sinceSec - 2) {
                    return HandshakeResult.CONNECTED
                }
            }
            val deadline = handshakeDeadline ?: readyDeadline
            val remaining = deadline - nowMs()
            if (remaining <= 0 && handshakeDeadline != null && retryGraceMs > 0 && !graceUsed) {
                // A warm reconnect can lose the first WG initiations. Give its
                // next retransmission one window without changing UDP socket,
                // config, adapter or endpoint. Fast successful starts never wait.
                graceUsed = true
                handshakeDeadline = nowMs() + retryGraceMs
                onSoftRetry()
                continue
            }
            if (remaining <= 0) return if (handshakeDeadline == null) {
                HandshakeResult.ENGINE_TIMEOUT
            } else HandshakeResult.HANDSHAKE_TIMEOUT
            pause(minOf(pollIntervalMs, remaining))
        }
    }
}

/** Bounded retries stay inside a single CONNECTING command; no intermediate Failed/Down. */
internal suspend fun <T> runConnectionAttempts(
    attempts: List<T>,
    startAndWait: suspend (T) -> HandshakeResult,
    onAttempt: (Int, T) -> Unit,
    onResult: (Int, T, HandshakeResult) -> Unit,
    rounds: Int = 2,
    pause: suspend (Long) -> Unit = { delay(it) },
): T? {
    require(attempts.isNotEmpty() && rounds in 1..2)
    var index = 0
    repeat(rounds) {
        for (attempt in attempts) {
            coroutineContext.ensureActive()
            if (index > 0) pause(800)
            coroutineContext.ensureActive()
            onAttempt(index, attempt)
            val result = try {
                startAndWait(attempt)
            } catch (_: RetryableTunnelStartException) {
                HandshakeResult.START_FAILED
            }
            coroutineContext.ensureActive()
            onResult(index++, attempt, result)
            if (result == HandshakeResult.CONNECTED) return attempt
        }
    }
    return null
}

/** A missing/partial file is not engine readiness, and must never reuse an old handshake. */
internal fun parseCurrentStats(lines: List<String>): TunnelStats? {
    val rx = lines.getOrNull(0)?.toLongOrNull()?.takeIf { it >= 0 } ?: return null
    val tx = lines.getOrNull(1)?.toLongOrNull()?.takeIf { it >= 0 } ?: return null
    val handshake = lines.getOrNull(2)?.toLongOrNull()?.takeIf { it >= 0 } ?: return null
    return TunnelStats(rxBytes = rx, txBytes = tx, lastHandshakeSec = handshake,
        endpoint = lines.getOrNull(3)?.takeIf { it.isNotBlank() } ?: "—")
}
