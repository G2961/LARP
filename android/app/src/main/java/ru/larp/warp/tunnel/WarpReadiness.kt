package ru.larp.warp.tunnel

import kotlinx.coroutines.delay

/** Handshake and keepalives do not confirm that WARP can forward application data. */
internal suspend fun awaitWarpData(
    fetch: suspend () -> TraceResult?,
    pause: suspend () -> Unit = { delay(300) },
    dnsAlive: suspend () -> Boolean = { true },
): TraceResult? {
    repeat(2) { attempt ->
        val trace = fetch()
        if (trace?.confirmsWarp == true && dnsAlive()) return trace
        if (attempt == 0) pause()
    }
    return null
}
