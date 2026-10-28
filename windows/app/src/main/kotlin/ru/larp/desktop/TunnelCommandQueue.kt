package ru.larp.desktop

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Вызывается из UI: новая команда отменяет старую, но ждёт завершения её очистки. */
internal class TunnelCommandQueue(private val scope: CoroutineScope) {
    private var job: Job? = null

    fun replace(action: suspend () -> Unit) {
        val previous = job
        previous?.cancel()
        // UNDISPATCHED гарантирует, что даже отменённая промежуточная команда
        // дождётся предшественника, а не разорвёт цепочку stop → start.
        job = scope.launch(start = CoroutineStart.UNDISPATCHED) {
            withContext(NonCancellable) { previous?.join() }
            ensureActive()
            action()
        }
    }
}
