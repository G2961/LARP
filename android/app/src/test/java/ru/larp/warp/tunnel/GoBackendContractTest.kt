package ru.larp.warp.tunnel

import org.amnezia.awg.backend.GoBackend
import org.junit.Assert.*
import org.junit.Test

/** Checks the real bundled Java API, without creating a backend or touching VPN. */
class GoBackendContractTest {
    @Test fun bundledAarExposesServiceFutureBarrier() {
        val field = GoBackend::class.java.getDeclaredField("vpnService").apply { isAccessible = true }
        val future = field.get(null)
        assertNotNull(future)
        val method = future.javaClass.getDeclaredMethod("isDone").apply { isAccessible = true }
        assertEquals(false, method.invoke(future))
        assertNotNull(future.javaClass.getDeclaredMethod("newIncompleteFuture"))
    }
}
