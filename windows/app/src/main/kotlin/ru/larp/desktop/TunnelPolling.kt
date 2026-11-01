package ru.larp.desktop

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

/** A transient sampling failure must not remove the only service observer. */
internal suspend fun pollTunnel(refresh: () -> Unit, onFailure: (Exception) -> Unit) {
    while (currentCoroutineContext().isActive) {
        try {
            refresh()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            onFailure(e)
        }
        delay(1_000)
    }
}
