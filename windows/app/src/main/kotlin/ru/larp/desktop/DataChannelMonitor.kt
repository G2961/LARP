package ru.larp.desktop

/** NONE = wait, LIGHT = cheap reachability for an idle tunnel, FULL = real
 * application data must pass through the tunnel. Handshake-only endpoints
 * (UDP passes, payload does not) are only caught by FULL.
 */
internal enum class ProbeLevel { NONE, LIGHT, FULL }

/** Decisions use payload bytes, not the WireGuard handshake counter. A failed
 * diagnostic target is not itself a reason to tear down an otherwise live VPN.
 */
internal class DataChannelMonitor(private val startedMs: Long, initial: TunnelStats) {
    private var lastRx = initial.rxBytes
    private var quietSince = startedMs
    private var txAtWindowStart = initial.txBytes
    private var nextCheckMs = startedMs + 10_000
    private var failures = 0

    fun probeLevel(nowMs: Long, stats: TunnelStats): ProbeLevel {
        if (stats.rxBytes > lastRx) {
            lastRx = stats.rxBytes
            quietSince = nowMs
            txAtWindowStart = stats.txBytes
            failures = 0
            nextCheckMs = nowMs + 10_000
            return ProbeLevel.NONE
        }
        if (nowMs < nextCheckMs) return ProbeLevel.NONE
        // Traffic goes out but nothing arrives for a while: payload proof is due.
        if (nowMs - quietSince >= 10_000 && stats.txBytes - txAtWindowStart >= 1024) return ProbeLevel.FULL
        // Idle tunnels still get a periodic cheap check.
        if (nowMs - quietSince >= 30_000) return ProbeLevel.LIGHT
        return ProbeLevel.NONE
    }

    /** Traffic received while a probe was in flight wins over its timeout. */
    fun finishProbe(nowMs: Long, beforeRx: Long, after: TunnelStats, reachable: Boolean): Boolean {
        if (reachable || after.rxBytes > beforeRx) {
            lastRx = after.rxBytes
            quietSince = nowMs
            txAtWindowStart = after.txBytes
            failures = 0
            nextCheckMs = nowMs + 15_000
            return false
        }
        failures++
        nextCheckMs = nowMs + 3_000
        return failures >= 2
    }

    /** No alternative endpoint exists: back off instead of tight-looping probes. */
    fun defer(nowMs: Long, ms: Long) {
        failures = 0
        nextCheckMs = nowMs + ms
    }

    fun failureCount(): Int = failures
}

/** No DNS lookups on a broken tunnel: only aliases actually observed via UAPI
 * are collapsed. Explicit normal connections still keep the release ordering.
 */
internal class ObservedEndpointAliases(private val nowMs: () -> Long = { System.nanoTime() / 1_000_000 }) {
    private data class Resolution(val endpoint: String, val seenMs: Long)
    private val resolved = mutableMapOf<String, Resolution>()

    @Synchronized fun record(requested: String?, actual: String) {
        if (requested.isNullOrBlank() || actual.isBlank() || actual == "—") return
        val resolution = Resolution(actual.lowercase(), nowMs())
        resolved[requested.lowercase()] = resolution
        resolved[actual.lowercase()] = resolution
    }

    @Synchronized fun recoveryOrder(candidates: List<String>, failed: String, actual: String?): List<String> {
        fun canonical(value: String): String = resolved[value.lowercase()]
            ?.takeIf { nowMs() - it.seenMs < 600_000 }?.endpoint ?: value.lowercase()
        val failedKey = actual?.takeIf { it.isNotBlank() && it != "—" }?.lowercase()
            ?: canonical(failed)
        val seen = mutableSetOf<String>()
        return candidates.filter { candidate ->
            val key = canonical(candidate)
            candidate != failed && key != failedKey && seen.add(key)
        }
    }
}

/** Read a numeric tunnel source address for diagnostics; never probe through a
 * physical bypass route or system proxy and mistake that for working VPN data.
 */
internal fun tunnelProbeIpv4(config: String): String? {
    val value = Regex("(?im)^[ \\t]*Address[ \\t]*=[ \\t]*([^#;\\r\\n]+)").find(config)?.groupValues?.get(1) ?: return null
    return value.split(',').asSequence().map { it.trim().substringBefore('/') }.firstOrNull { address ->
        val parts = address.split('.')
        parts.size == 4 && parts.all { it.toIntOrNull()?.let { n -> n in 0..255 } == true } &&
            address != "0.0.0.0" && parts[0] != "127"
    }
}
