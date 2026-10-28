package ru.larp.warp.tunnel

import android.content.Context
import android.content.Intent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext
import org.amnezia.awg.backend.GoBackend
import org.amnezia.awg.backend.Tunnel

/**
 * Compatibility barrier for the bundled AAR: DOWN calls stopSelf(), and a late
 * VpnService.onDestroy() otherwise tears down the NEXT currentTunnelHandle.
 * This AAR exposes no service lifecycle API. Its vpnService future is replaced
 * by onDestroy AFTER native cleanup. Read that field only on Android's main
 * thread, where service lifecycle callbacks run. Fail closed if the AAR changes.
 * No native libraries or WG/AWG config fields are modified.
 */
internal class GoBackendLifecycle(private val context: Context, private val backend: GoBackend) {
    private val serviceField by lazy {
        GoBackend::class.java.getDeclaredField("vpnService").apply { isAccessible = true }
    }

    suspend fun down(tunnel: Tunnel) = withContext(NonCancellable + Dispatchers.IO) {
        val before = withContext(Dispatchers.Main.immediate) {
            val future = serviceField.get(null) ?: error("Missing GoBackend service future")
            val isDone = future.javaClass.getDeclaredMethod("isDone").apply { isAccessible = true }
            future to (isDone.invoke(future) as Boolean)
        }
        try {
            backend.setState(tunnel, Tunnel.State.DOWN, null)
        } finally {
            // Also handles partial UP failures where the service exists without a handle.
            withContext(Dispatchers.Main.immediate) {
                context.stopService(Intent(context, GoBackend.VpnService::class.java))
            }
            if (before.second) {
                awaitServiceStop {
                    withContext(Dispatchers.Main.immediate) { serviceField.get(null) !== before.first }
                }
            }
        }
    }
}
