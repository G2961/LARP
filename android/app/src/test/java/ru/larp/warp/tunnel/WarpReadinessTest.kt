package ru.larp.warp.tunnel

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

class WarpReadinessTest {
    @Test fun cloudflareHttpsWithoutWorkingDnsDoesNotConfirmInternet() = runTest {
        val ready = TraceResult("AMS", "192.0.2.1", "on")
        assertNull(awaitWarpData(fetch = { ready }, pause = {}, dnsAlive = { false }))
        var checks = 0
        assertEquals(ready, awaitWarpData(fetch = { ready }, pause = {}, dnsAlive = { ++checks == 2 }))
        assertEquals(2, checks)
    }
    @Test fun workingWarpDoesNotWaitForAnotherProbe() = runTest {
        var calls = 0
        val ready = TraceResult("AMS", "192.0.2.1", "on")
        assertEquals(ready, awaitWarpData(fetch = { calls++; ready }, pause = { fail("already ready") }))
        assertEquals(1, calls)
    }

    @Test fun handshakeWithoutDataNeverConfirmsConnection() = runTest {
        var calls = 0
        assertNull(awaitWarpData(fetch = { calls++; null }, pause = {}))
        assertEquals(2, calls)
    }

    @Test fun directInternetResponseDoesNotConfirmWarp() = runTest {
        val direct = CloudflareTrace.parse("colo=AMS\nip=192.0.2.1\nwarp=off\n")
        assertNotNull(direct)
        assertNull(awaitWarpData(fetch = { direct }, pause = {}))
    }

    @Test fun coldDataChannelGetsARetryBeforeFallback() = runTest {
        var calls = 0
        val ready = CloudflareTrace.parse("colo=AMS\r\nip=192.0.2.1\r\nwarp=on\r\n")
        assertEquals(ready, awaitWarpData(fetch = { if (++calls == 1) null else ready }, pause = {}))
        assertEquals(2, calls)
    }

    @Test fun missingWarpFlagAndIncompleteResponsesAreNotTrusted() = runTest {
        assertNull(CloudflareTrace.parse("colo=AMS\nwarp=on\n"))
        val unknown = CloudflareTrace.parse("colo=AMS\nip=192.0.2.1\n")
        assertNull(awaitWarpData(fetch = { unknown }, pause = {}))
        assertTrue(TraceResult("AMS", "192.0.2.1", "plus").confirmsWarp)
    }

    @Test(expected = CancellationException::class)
    fun manualDisconnectCancelsReadinessWithoutRetrying() = runTest {
        awaitWarpData(fetch = { throw CancellationException("disconnect") }, pause = { fail("must not retry") })
    }
}
