package ru.larp.warp.tunnel

import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeout

/** Wait for actual onDestroy, not an arbitrary DOWN -> UP sleep. */
internal suspend fun awaitServiceStop(timeoutMs: Long = 5_000L, stopped: suspend () -> Boolean) {
    withTimeout(timeoutMs) {
        while (!stopped()) delay(25)
    }
}
