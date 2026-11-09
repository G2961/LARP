package ru.larp.warp.tunnel

import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.isActive

/** One sampler owns stats and health decisions. Probes never block sampling. */
internal class TunnelMonitor(
    private val nowMs: () -> Long,
    private val read: () -> TunnelSample?,
    private val isCurrent: () -> Boolean,
    private val publish: (TunnelSample) -> Unit,
    private val probeAlive: suspend () -> Boolean,
    private val recover: (String) -> Boolean,
    private val healthy: (Long) -> Unit,
    private val unhealthy: (Long) -> Unit,
    private val missingStats: (Int) -> Unit,
    private val periodicProbeMs: Long? = null,
    private val trustIncomingTraffic: Boolean = true,
) {
    suspend fun run() = coroutineScope {
        val graceUntil = nowMs() + STARTUP_GRACE_MS
        var window: TrafficWindow? = null
        var probe: Deferred<Boolean>? = null
        var rxBeforeProbe = 0L
        var missing = 0
        var lastSample: TunnelSample? = null
        var nextProbeAt = nowMs() + (periodicProbeMs ?: Long.MAX_VALUE / 2)

        while (isActive && isCurrent()) {
            val sample = read()
            ensureActive()
            if (!isCurrent()) break
            val now = nowMs()
            if (sample != null) {
                missing = 0
                publish(sample)
                lastSample = sample
                if (sample.backendDown) {
                    unhealthy(now)
                    // A refused submission leaves this monitor running.
                    if (recover("VPN-служба остановлена")) break
                } else if (now >= graceUntil) {
                    val traffic = window ?: TrafficWindow(now, sample.rxBytes, sample.txBytes)
                        .also { window = it }
                    val suspicious = traffic.suspicious(now, sample.rxBytes, sample.txBytes)
                    if (suspicious || probe != null) unhealthy(now) else healthy(now)
                    if (probe?.isCompleted == true) {
                        val alive = probe.await() || (trustIncomingTraffic && sample.rxBytes > rxBeforeProbe)
                        probe = null
                        nextProbeAt = now + (periodicProbeMs ?: Long.MAX_VALUE / 2)
                        if (alive) traffic.reset(now, sample.rxBytes, sample.txBytes)
                        else if (recover("дата-канал не отвечает")) break
                        else traffic.reset(now, sample.rxBytes, sample.txBytes)
                    } else if ((suspicious || now >= nextProbeAt) && probe == null) {
                        rxBeforeProbe = sample.rxBytes
                        probe = async { probeAlive() }
                    }
                }
            } else {
                unhealthy(now)
                missing++
                if (missing % MISSING_STATS_REPORT_EVERY == 0) {
                    missingStats(missing)
                    if (probe == null) {
                        rxBeforeProbe = lastSample?.rxBytes ?: 0L
                        probe = async { probeAlive() }
                    }
                }
                if (probe?.isCompleted == true) {
                    val alive = probe.await()
                    probe = null
                    if (!alive && recover("ядро не отдаёт статистику и не отвечает на пробу")) break
                }
            }
            delay(MONITOR_TICK_MS)
        }
        probe?.cancel()
    }

    companion object {
        internal const val MONITOR_TICK_MS = 1_000L
        internal const val STARTUP_GRACE_MS = 4_000L
        private const val MISSING_STATS_REPORT_EVERY = 30
    }
}
