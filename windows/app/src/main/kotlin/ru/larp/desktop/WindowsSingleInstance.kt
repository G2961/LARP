package ru.larp.desktop

import com.sun.jna.Native
import com.sun.jna.Platform
import com.sun.jna.platform.win32.Kernel32
import com.sun.jna.platform.win32.User32
import com.sun.jna.platform.win32.Win32Exception
import com.sun.jna.platform.win32.WinBase
import com.sun.jna.platform.win32.WinError
import com.sun.jna.platform.win32.WinNT.HANDLE
import com.sun.jna.ptr.IntByReference
import com.sun.jna.win32.StdCallLibrary
import com.sun.jna.win32.W32APIOptions
import java.io.Closeable
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicReference
import kotlin.concurrent.thread

/** One controller for the machine-wide LARP service, regardless of package/profile path.
 * Acquire before Compose, ProfileStore or ServiceTunnel can start any background work.
 * The mutex is a lifetime marker, not thread-owned: close/OS process exit releases it.
 */
internal class WindowsSingleInstance private constructor(
    private val mutex: HANDLE?,
    private val activationEvent: HANDLE?,
) : Closeable {
    private val closed = AtomicBoolean(false)
    private val activation = AtomicReference<(() -> Unit)?>(null)
    private var listenerThread: Thread? = null

    /** Callback runs on a daemon thread; the UI must dispatch to EDT.
     * Auto-reset event also preserves a launch received before the window is ready.
     */
    @Synchronized
    fun onActivation(handler: () -> Unit): Closeable {
        check(!closed.get()) { "Single-instance guard is closed" }
        activation.set(handler)
        if (activationEvent != null && listenerThread == null) {
            val kernel = Kernel32.INSTANCE
            listenerThread = thread(isDaemon = true, name = "larp-single-instance") {
                while (!closed.get()) {
                    val result = kernel.WaitForSingleObject(activationEvent, WinBase.INFINITE)
                    if (closed.get()) break
                    if (result != WinBase.WAIT_OBJECT_0) {
                        Win32Exception(Native.getLastError()).printStackTrace()
                        break
                    }
                    runCatching { activation.get()?.invoke() }.onFailure { it.printStackTrace() }
                }
            }
        }
        return Closeable { activation.compareAndSet(handler, null) }
    }

    override fun close() {
        val worker = synchronized(this) {
            if (!closed.compareAndSet(false, true)) return
            activation.set(null)
            listenerThread
        }
        activationEvent?.let { Kernel32.INSTANCE.SetEvent(it) }
        if (worker != Thread.currentThread()) worker?.join(1_500)
        // Never close a native event while another thread is still waiting on it.
        check(worker == Thread.currentThread() || worker?.isAlive != true) { "Activation listener did not stop" }
        activationEvent?.let { Kernel32.INSTANCE.CloseHandle(it) }
        mutex?.let { Kernel32.INSTANCE.CloseHandle(it) }
    }

    companion object {
        const val MUTEX_NAME = "Global\\LARP.Desktop.SingleInstance"
        private const val SYNCHRONIZE = 0x00100000
        private const val EVENT_MODIFY_STATE = 0x0002

        private val nativeKernel: InstanceKernel32 by lazy {
            Native.load("kernel32", InstanceKernel32::class.java, W32APIOptions.DEFAULT_OPTIONS)
        }
        private val nativeUser: InstanceUser32 by lazy {
            Native.load("user32", InstanceUser32::class.java, W32APIOptions.DEFAULT_OPTIONS)
        }

        fun acquire(mutexName: String = MUTEX_NAME): WindowsSingleInstance? {
            if (!Platform.isWindows()) return WindowsSingleInstance(null, null)
            // No initial ownership or inheritance; opening an existing marker needs
            // only SYNCHRONIZE, not CreateMutexW's unnecessarily broad ALL_ACCESS.
            val mutex = nativeKernel.CreateMutexExW(null, mutexName, 0, SYNCHRONIZE)
            val error = Native.getLastError()
            if (mutex == null) throw Win32Exception(error) // Fail closed, never start another controller.
            if (error == WinError.ERROR_ALREADY_EXISTS) {
                try {
                    signalExisting(mutexName)
                } finally {
                    Kernel32.INSTANCE.CloseHandle(mutex)
                }
                return null
            }
            try {
                val event = nativeKernel.CreateEventExW(null, "$mutexName.Activate", 0,
                    SYNCHRONIZE or EVENT_MODIFY_STATE)
                    ?: throw Win32Exception(Native.getLastError())
                return WindowsSingleInstance(mutex, event)
            } catch (t: Throwable) {
                Kernel32.INSTANCE.CloseHandle(mutex)
                throw t
            }
        }

        private fun signalExisting(mutexName: String) {
            val kernel = Kernel32.INSTANCE
            val event = kernel.OpenEvent(EVENT_MODIFY_STATE, false, "$mutexName.Activate") ?: return
            try {
                // Transfer the foreground permission of this user-initiated launch
                // to the existing GUI. Event IPC itself is independent of HWND/UIPI.
                runCatching {
                    val user = User32.INSTANCE
                    val window = user.FindWindow(null, "LarpTrayHelper") ?: return@runCatching
                    val pid = IntByReference()
                    user.GetWindowThreadProcessId(window, pid)
                    if (pid.value != 0) nativeUser.AllowSetForegroundWindow(pid.value)
                }
                kernel.SetEvent(event)
            } finally {
                kernel.CloseHandle(event)
            }
        }
    }
}

internal interface InstanceKernel32 : StdCallLibrary {
    fun CreateMutexExW(attributes: WinBase.SECURITY_ATTRIBUTES?, name: String, flags: Int, access: Int): HANDLE?
    fun CreateEventExW(attributes: WinBase.SECURITY_ATTRIBUTES?, name: String, flags: Int, access: Int): HANDLE?
}

internal interface InstanceUser32 : StdCallLibrary {
    fun AllowSetForegroundWindow(pid: Int): Boolean
}
