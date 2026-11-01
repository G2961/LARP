package ru.larp.desktop

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class TunnelStartupTest {
    @Test
    fun coldEngineReadinessDoesNotConsumeHandshakeBudget() = runTest {
        var ready = 0
        val waiter = HandshakeWaiter(nowMs = { testScheduler.currentTime }, pause = { delay(it) })
        val result = waiter.await(100, 15_000,
            observe = {
                val t = testScheduler.currentTime
                StartupObservation(true, if (t < 24_000) null else TunnelStats(lastHandshakeSec = if (t < 28_000) 0 else 100))
            }, onStats = {}, onReady = { ready++ }, engineReadyTimeoutMs = 30_000)
        assertEquals(HandshakeResult.CONNECTED, result)
        assertEquals(1, ready)
        assertTrue(testScheduler.currentTime >= 28_000)
    }

    @Test
    fun fastWarmHandshakeReturnsWithoutFixedWarmupDelay() = runTest {
        val waiter = HandshakeWaiter(nowMs = { testScheduler.currentTime }, pause = { delay(it) })
        assertEquals(HandshakeResult.CONNECTED, waiter.await(100, 7_000,
            observe = { StartupObservation(true, TunnelStats(lastHandshakeSec = 100)) },
            onStats = {}, onReady = {}))
        assertEquals(0, testScheduler.currentTime)
    }

    @Test
    fun missingStatsTimeOutAsEngineNotReadyInsteadOfServerFailure() = runTest {
        val waiter = HandshakeWaiter(nowMs = { testScheduler.currentTime }, pause = { delay(it) })
        assertEquals(HandshakeResult.ENGINE_TIMEOUT, waiter.await(100, 7_000,
            observe = { StartupObservation(true, null) }, onStats = {}, onReady = { error("not ready") }))
        assertEquals(10_000, testScheduler.currentTime)
    }

    @Test
    fun oldHandshakeCannotMarkNewSessionConnected() = runTest {
        val waiter = HandshakeWaiter(nowMs = { testScheduler.currentTime }, pause = { delay(it) })
        assertEquals(HandshakeResult.HANDSHAKE_TIMEOUT, waiter.await(100, 7_000,
            observe = { StartupObservation(true, TunnelStats(lastHandshakeSec = 90)) }, onStats = {}, onReady = {}))
        assertEquals(7_000, testScheduler.currentTime)
    }

    @Test
    fun stoppedServiceDoesNotSpendHandshakeTimeout() = runTest {
        val waiter = HandshakeWaiter(nowMs = { testScheduler.currentTime }, pause = { delay(it) })
        assertEquals(HandshakeResult.SERVICE_STOPPED, waiter.await(100, 7_000,
            observe = { StartupObservation(false, null) }, onStats = {}, onReady = {}))
        assertEquals(0, testScheduler.currentTime)
    }

    @Test
    fun automaticSecondRoundSucceedsWithoutASecondUserCommand() = runTest {
        val started = mutableListOf<String>()
        val indices = mutableListOf<Int>()
        val winner = runConnectionAttempts(listOf("first", "fallback"),
            startAndWait = { candidate ->
                started += candidate
                if (started.size == 3) HandshakeResult.CONNECTED else HandshakeResult.HANDSHAKE_TIMEOUT
            }, onAttempt = { index, _ -> indices += index }, onResult = { _, _, _ -> }, pause = { delay(it) })
        assertEquals("first", winner)
        assertEquals(listOf("first", "fallback", "first"), started)
        assertEquals(listOf(0, 1, 2), indices)
    }

    @Test
    fun retriesImportedConfigExactlyTwiceWithoutChangingIt() = runTest {
        val config = "[Interface]\nS4 = 12\n[Peer]\nEndpoint = vpn.example:500"
        val started = mutableListOf<String>()
        assertNull(runConnectionAttempts(listOf(config),
            startAndWait = { started += it; HandshakeResult.HANDSHAKE_TIMEOUT },
            onAttempt = { _, _ -> }, onResult = { _, _, _ -> }, pause = { delay(it) }))
        assertEquals(listOf(config, config), started)
    }

    @Test
    fun retryableScmFailureFallsBackButPermissionFailureDoesNot() = runTest {
        var count = 0
        assertEquals("fallback", runConnectionAttempts(listOf("dns-endpoint", "fallback"),
            startAndWait = { if (++count == 1) throw RetryableTunnelStartException("service startup") else HandshakeResult.CONNECTED },
            onAttempt = { _, _ -> }, onResult = { _, _, _ -> }, pause = { delay(it) }))
        var fatalCalls = 0
        assertFailsWith<IllegalStateException> {
            runConnectionAttempts(listOf("first", "fallback"),
                startAndWait = { fatalCalls++; error("permission denied") },
                onAttempt = { _, _ -> }, onResult = { _, _, _ -> })
        }
        assertEquals(1, fatalCalls)
    }

    @Test
    fun cancellationNeverStartsNextCandidateOrPublishesSuccess() = runTest {
        val started = mutableListOf<String>()
        assertFailsWith<CancellationException> {
            runConnectionAttempts(listOf("first", "fallback"),
                startAndWait = { started += it; throw CancellationException() },
                onAttempt = { _, _ -> }, onResult = { _, _, _ -> error("must not publish") })
        }
        assertEquals(listOf("first"), started)
    }

    @Test
    fun incompleteStatsAreNotReadyOrCached() {
        assertNull(parseCurrentStats(emptyList()))
        assertNull(parseCurrentStats(listOf("0", "0")))
        assertNull(parseCurrentStats(listOf("0", "bad", "100")))
        assertNull(parseCurrentStats(listOf("-1", "0", "100")))
        assertEquals(0, parseCurrentStats(listOf("0", "0", "0", "192.0.2.1:500"))?.lastHandshakeSec)
        assertEquals(100, parseCurrentStats(listOf("1", "2", "100", "192.0.2.1:500"))?.lastHandshakeSec)
    }

    @Test
    fun delayedWarmHandshakeRetriesWithoutRestartingServiceOrChangingEndpoint() = runTest {
        var starts = 0
        var ready = 0
        var softRetries = 0
        val waiter = HandshakeWaiter(nowMs = { testScheduler.currentTime }, pause = { delay(it) })
        val result = runConnectionAttempts(listOf("same-endpoint", "fallback"),
            startAndWait = {
                starts++
                waiter.await(100, 7_000,
                    observe = { StartupObservation(true, TunnelStats(lastHandshakeSec = if (testScheduler.currentTime < 9_500) 0 else 100)) },
                    onStats = {}, onReady = { ready++ }, retryGraceMs = 5_000, onSoftRetry = { softRetries++ })
            }, onAttempt = { _, _ -> }, onResult = { _, _, _ -> })
        assertEquals("same-endpoint", result)
        assertEquals(1, starts)
        assertEquals(1, ready)
        assertEquals(1, softRetries)
    }

    @Test
    fun softRetryIsBoundedAndNeverAddsDelayToSuccessfulHandshake() = runTest {
        var softRetries = 0
        val waiter = HandshakeWaiter(nowMs = { testScheduler.currentTime }, pause = { delay(it) })
        assertEquals(HandshakeResult.CONNECTED, waiter.await(100, 7_000,
            observe = { StartupObservation(true, TunnelStats(lastHandshakeSec = 100)) },
            onStats = {}, onReady = {}, retryGraceMs = 5_000, onSoftRetry = { softRetries++ }))
        assertEquals(0, testScheduler.currentTime)
        assertEquals(0, softRetries)
        assertEquals(HandshakeResult.HANDSHAKE_TIMEOUT, waiter.await(100, 7_000,
            observe = { StartupObservation(true, TunnelStats(lastHandshakeSec = 0)) },
            onStats = {}, onReady = {}, retryGraceMs = 5_000, onSoftRetry = { softRetries++ }))
        assertEquals(12_000, testScheduler.currentTime)
        assertEquals(1, softRetries)
    }

    @Test
    fun softRetryDoesNotMaskMissingEngine() = runTest {
        val waiter = HandshakeWaiter(nowMs = { testScheduler.currentTime }, pause = { delay(it) })
        assertEquals(HandshakeResult.ENGINE_TIMEOUT, waiter.await(100, 7_000,
            observe = { StartupObservation(true, null) }, onStats = {}, onReady = {},
            retryGraceMs = 5_000, onSoftRetry = { error("No engine: must not retry handshake") }))
        assertEquals(10_000, testScheduler.currentTime)
    }
}
