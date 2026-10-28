package ru.larp.warp.tunnel

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.async
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.yield

/** Latest user command wins, but cannot overtake a cancelled command's cleanup. */
internal class TunnelCommandQueue(private val scope: CoroutineScope) {
    private val lock = Any()
    private var job: Job? = null
    private var generation = 0L

    fun generation(): Long = synchronized(lock) { generation }
    fun isCurrent(token: Long): Boolean = synchronized(lock) { token == generation }
    fun isBusy(): Boolean = synchronized(lock) { job?.isActive == true }

    suspend fun <T> run(action: suspend () -> T): T {
        val next = synchronized(lock) { enqueue(action) }
        try {
            return next.await()
        } catch (e: CancellationException) {
            next.cancel()
            throw e
        }
    }

    /** A late watchdog/network event cannot replace a newer start, stop or scan. */
    fun recover(token: Long, action: suspend () -> Unit): Job? = synchronized(lock) {
        if (token != generation || job?.isActive == true) null else enqueue(action)
    }

    private fun <T> enqueue(action: suspend () -> T): Deferred<T> {
        val previous = job
        previous?.cancel()
        generation++
        return scope.async(start = CoroutineStart.UNDISPATCHED) {
            // Even an intermediate command cancelled before execution preserves the chain.
            withContext(NonCancellable) { previous?.join() }
            ensureActive()
            yield() // Never run backend work while holding the submission lock.
            action()
        }.also { job = it }
    }
}
