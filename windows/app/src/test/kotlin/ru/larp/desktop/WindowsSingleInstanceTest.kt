package ru.larp.desktop

import com.sun.jna.Platform
import com.sun.jna.platform.win32.Kernel32
import com.sun.jna.platform.win32.Win32Exception
import com.sun.jna.platform.win32.WinError
import java.util.UUID
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/** Unique kernel objects only: never starts/stops the shared VPN service. */
class WindowsSingleInstanceTest {
    private fun name() = "Global\\LARP.SingleInstance.Test.${UUID.randomUUID()}"

    @Test
    fun duplicateLaunchSignalsOwnerWithoutAcquiringAnotherGuard() {
        if (!Platform.isWindows()) return
        val name = name()
        val owner = assertNotNull(WindowsSingleInstance.acquire(name))
        val activated = CountDownLatch(1)
        owner.use {
            owner.onActivation { activated.countDown() }.use {
                assertNull(WindowsSingleInstance.acquire(name))
                assertTrue(activated.await(2, TimeUnit.SECONDS))
                // Disposing a duplicate's handle must not release the owner's marker.
                assertNull(WindowsSingleInstance.acquire(name))
            }
        }
        assertNotNull(WindowsSingleInstance.acquire(name)).close()
    }

    @Test
    fun launchBeforeWindowListenerIsReadyIsNotLost() {
        if (!Platform.isWindows()) return
        val name = name()
        assertNotNull(WindowsSingleInstance.acquire(name)).use { owner ->
            assertNull(WindowsSingleInstance.acquire(name))
            val activated = CountDownLatch(1)
            owner.onActivation { activated.countDown() }.use {
                assertTrue(activated.await(2, TimeUnit.SECONDS))
            }
        }
    }

    @Test
    fun disposingOldUiRegistrationDoesNotClearNewerHandlerOrReleaseMutex() {
        if (!Platform.isWindows()) return
        val name = name()
        assertNotNull(WindowsSingleInstance.acquire(name)).use { owner ->
            val old = owner.onActivation { error("Disposed UI handler was called") }
            val activated = CountDownLatch(1)
            owner.onActivation { activated.countDown() }.use {
                old.close()
                assertNull(WindowsSingleInstance.acquire(name))
                assertTrue(activated.await(2, TimeUnit.SECONDS))
            }
            assertNull(WindowsSingleInstance.acquire(name))
        }
    }

    @Test
    fun simultaneousLaunchesElectExactlyOneController() {
        if (!Platform.isWindows()) return
        val name = name()
        val start = CountDownLatch(1)
        val attempts = List(8) {
            CompletableFuture.supplyAsync {
                start.await()
                WindowsSingleInstance.acquire(name)
            }
        }
        start.countDown()
        val owners = mutableListOf<WindowsSingleInstance>()
        try {
            for (attempt in attempts) attempt.get(5, TimeUnit.SECONDS)?.let { owners += it }
            assertEquals(1, owners.size)
        } finally {
            owners.forEach { it.close() }
        }
        assertNotNull(WindowsSingleInstance.acquire(name)).close()
    }

    @Test
    fun closingGuardIsIdempotentAndAllowsCleanRelaunch() {
        if (!Platform.isWindows()) return
        val name = name()
        val owner = assertNotNull(WindowsSingleInstance.acquire(name))
        owner.onActivation {}
        owner.close()
        owner.close()
        assertNotNull(WindowsSingleInstance.acquire(name)).close()
    }

    @Test
    fun nativeMutexFailureFailsClosedRatherThanStartingUnprotected() {
        if (!Platform.isWindows()) return
        val name = name()
        val event = assertNotNull(Kernel32.INSTANCE.CreateEvent(null, false, false, name))
        try {
            assertEquals(WinError.ERROR_INVALID_HANDLE,
                assertFailsWith<Win32Exception> { WindowsSingleInstance.acquire(name) }.errorCode)
        } finally {
            Kernel32.INSTANCE.CloseHandle(event)
        }
    }

    @Test
    fun activationInitializationFailureDoesNotLeakTheMutex() {
        if (!Platform.isWindows()) return
        val name = name()
        val blocker = assertNotNull(Kernel32.INSTANCE.CreateMutex(null, false, "$name.Activate"))
        try {
            assertEquals(WinError.ERROR_INVALID_HANDLE,
                assertFailsWith<Win32Exception> { WindowsSingleInstance.acquire(name) }.errorCode)
        } finally {
            Kernel32.INSTANCE.CloseHandle(blocker)
        }
        assertNotNull(WindowsSingleInstance.acquire(name)).close()
    }
}
