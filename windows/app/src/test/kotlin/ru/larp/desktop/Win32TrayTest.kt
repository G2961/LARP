package ru.larp.desktop

import com.sun.jna.Native
import com.sun.jna.Platform
import com.sun.jna.platform.win32.User32
import com.sun.jna.platform.win32.WinDef.LPARAM
import com.sun.jna.platform.win32.WinDef.WPARAM
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class Win32TrayTest {
    @Test
    fun nativeStructuresHaveWindowsAbiLayout() {
        if (!Platform.isWindows()) return
        assertEquals(if (Native.POINTER_SIZE == 8) 976 else 956, NotifyIconData().size())
        assertEquals(if (Native.POINTER_SIZE == 8) 80 else 48, TrayWndClassEx().size())
        assertEquals(if (Native.POINTER_SIZE == 8) 48 else 32, TrayMsg().size())
        assertEquals(40, TrayBitmapInfoHeader().size())
        assertEquals(44, TrayBitmapInfo(32).size())
    }

    @Test
    fun createsRealTrayWindowAndDeliversDoubleClickWithoutStartingVpn() {
        if (!Platform.isWindows()) return
        org.junit.Assume.assumeTrue("Tray integration needs an interactive Explorer session",
            System.getenv("CI")?.equals("true", ignoreCase = true) != true)
        val opened = CountDownLatch(1)
        val tray = LarpTray(object : LarpTray.Listener {
            override fun onOpen() { opened.countDown() }
            override fun onToggle() = Unit
            override fun onExit() = Unit
        })
        try {
            assertTrue(tray.start(), "Native tray failed to initialize")
            val className = "LarpTrayWnd_${ProcessHandle.current().pid()}_${System.identityHashCode(tray)}"
            val hwnd = User32.INSTANCE.FindWindow(className, "LarpTrayHelper")
            assertNotNull(hwnd)
            tray.setState(TrayState.ON)
            User32.INSTANCE.PostMessage(hwnd, 0x8001, WPARAM(0), LPARAM((1L shl 16) or 0x0203))
            assertTrue(opened.await(2, TimeUnit.SECONDS), "Tray double click was not delivered")
        } finally {
            tray.dispose()
        }
    }
}
