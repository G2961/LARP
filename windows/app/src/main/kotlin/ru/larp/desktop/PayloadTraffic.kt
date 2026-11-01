package ru.larp.desktop

import com.sun.jna.Native
import com.sun.jna.Platform
import com.sun.jna.WString
import com.sun.jna.platform.win32.IPHlpAPI
import com.sun.jna.ptr.LongByReference
import com.sun.jna.win32.StdCallLibrary
import com.sun.jna.win32.W32APIOptions

internal data class InterfaceTraffic(val identity: Long, val rxBytes: Long, val txBytes: Long)
internal data class PayloadTotals(val rxBytes: Long = 0, val txBytes: Long = 0)

/** Same 64-bit Wintun IP-interface counters used by the release helper, not
 * encrypted WG bytes (which include handshake, keepalive and AWG junk).
 */
internal class WindowsInterfaceTraffic(private val alias: String = "LARP") {
    fun read(includeInactive: Boolean = false): InterfaceTraffic? = runCatching {
        if (!Platform.isWindows()) return null
        val luid = LongByReference()
        if (api.ConvertInterfaceAliasToLuid(WString(alias), luid) != 0) return null
        val row = IPHlpAPI.MIB_IF_ROW2().apply { InterfaceLuid = luid.value }
        if (api.GetIfEntry2(row) != 0 || (!includeInactive && row.OperStatus != 1)) return null
        if (row.InOctets < 0 || row.OutOctets < 0) return null
        InterfaceTraffic(luid.value, row.InOctets, row.OutOctets)
    }.getOrNull()

    private companion object {
        val api: TrafficIphlpApi by lazy {
            Native.load("iphlpapi", TrafficIphlpApi::class.java, W32APIOptions.DEFAULT_OPTIONS)
        }
    }
}

internal interface TrafficIphlpApi : IPHlpAPI, StdCallLibrary {
    fun ConvertInterfaceAliasToLuid(alias: WString, luid: LongByReference): Int
}

/** One payload source per session. Holding an unavailable sample is honest;
 * switching to unrelated WG counters or max(WG, interface) is not.
 */
internal class PayloadTrafficAccounting {
    private enum class Source { INTERFACE, HELPER }
    private var source: Source? = null
    private var beforeStart: InterfaceTraffic? = null
    private var previous: InterfaceTraffic? = null
    private var total = PayloadTotals()

    fun reset(before: InterfaceTraffic? = null) {
        source = null
        beforeStart = before
        previous = null
        total = PayloadTotals()
    }

    fun sample(native: InterfaceTraffic?, helper: TunnelStats?): PayloadTotals {
        if (source == null) {
            when {
                native != null -> { source = Source.INTERFACE; previous = beforeStart?.takeIf { it.identity == native.identity } }
                helper != null -> source = Source.HELPER
                else -> return total
            }
        }
        val current = when (source) {
            Source.INTERFACE -> native
            Source.HELPER -> helper?.let { InterfaceTraffic(-1, it.rxBytes, it.txBytes) }
            null -> null
        } ?: return total
        if (current.rxBytes < 0 || current.txBytes < 0) return total
        val last = previous
        fun delta(value: Long, old: Long): Long = if (value >= old) value - old else value
        val rx = if (last == null || last.identity != current.identity) current.rxBytes else delta(current.rxBytes, last.rxBytes)
        val tx = if (last == null || last.identity != current.identity) current.txBytes else delta(current.txBytes, last.txBytes)
        total = PayloadTotals(total.rxBytes + rx, total.txBytes + tx)
        previous = current
        return total
    }

    fun sourceName(): String = source?.name ?: "WAITING"
}

/** A slower helper sample may predate the handshake seen through direct UAPI.
 * Do not turn an accepted session back into Connecting when that file arrives.
 * Counters are projected separately and never merged with protocol bytes.
 */
internal fun mergeSessionMetadata(sample: TunnelStats?, accepted: TunnelStats): TunnelStats {
    if (sample == null) return accepted
    return sample.copy(lastHandshakeSec = maxOf(sample.lastHandshakeSec, accepted.lastHandshakeSec),
        endpoint = sample.endpoint.takeIf { it.isNotBlank() && it != "—" } ?: accepted.endpoint)
}
