package ru.larp.warp.tunnel

import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeoutOrNull

/** Wait for actual onDestroy, not an arbitrary DOWN -> UP sleep. */
internal suspend fun awaitServiceStop(timeoutMs: Long = 5_000L, stopped: suspend () -> Boolean) {
    val completed = withTimeoutOrNull(timeoutMs) {
        while (!stopped()) delay(25)
        true
    }
    check(completed == true) { "VPN-служба не завершила остановку; новый запуск заблокирован." }
}
