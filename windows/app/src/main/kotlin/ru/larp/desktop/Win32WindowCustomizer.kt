package ru.larp.desktop

import com.sun.jna.Native
import com.sun.jna.Platform
import com.sun.jna.Pointer
import com.sun.jna.Structure
import com.sun.jna.platform.win32.BaseTSD.LONG_PTR
import com.sun.jna.platform.win32.User32
import com.sun.jna.platform.win32.WinDef.HWND
import com.sun.jna.platform.win32.WinDef.LPARAM
import com.sun.jna.platform.win32.WinDef.LRESULT
import com.sun.jna.platform.win32.WinDef.POINT
import com.sun.jna.platform.win32.WinDef.RECT
import com.sun.jna.platform.win32.WinDef.WPARAM
import com.sun.jna.platform.win32.WinUser.MONITORINFO
import com.sun.jna.platform.win32.WinUser.WindowProc
import com.sun.jna.win32.W32APIOptions
import java.awt.Window
import java.awt.event.ComponentAdapter
import java.awt.event.ComponentEvent

/**
 * Нативный Win32-фрейм для окна с кастомным заголовком.
 *
 * Зачем это нужно:
 *  - без WS_THICKFRAME/WS_CAPTION/WS_MAXIMIZEBOX/WS_MINIMIZEBOX/WS_SYSMENU Windows не умеет
 *    Aero Snap, Win+Стрелки и нативное перетаскивание — отсюда «тряска» при ручном setLocation;
 *  - WM_NCCALCSIZE убирает стандартную рамку, оставляя клиентскую область на всё окно;
 *  - WM_NCHITTEST отдаёт заголовок как HTCAPTION, а края — HTLEFT/HTRIGHT/...,
 *    поэтому перетаскивание и ресайз делает сама Windows (плавно и без мерцания);
 *  - дочерний SunAwtCanvas возвращает HTTRANSPARENT в неклиентских зонах,
 *    чтобы клики доходили до родительского окна.
 */
internal class Win32WindowCustomizer(private val window: Window) {

    private var hwnd: HWND? = null
    private var origParentProc: LONG_PTR? = null
    private val childProcs = HashMap<HWND, LONG_PTR>()
    private var parentProcRef: WindowProc? = null
    private var childProcRef: WindowProc? = null
    private var disposed = false

    fun install() {
        if (disposed || hwnd != null) return
        val u32 = user32 ?: return

        val id = runCatching { Native.getWindowID(window) }.getOrDefault(0L)
        if (id == 0L) {
            // Окно ещё не получило нативный peer — повторим после его показа.
            val listener = object : ComponentAdapter() {
                override fun componentShown(e: ComponentEvent) {
                    window.removeComponentListener(this)
                    install()
                }
            }
            window.addComponentListener(listener)
            return
        }
        val h = HWND(Pointer(id))
        hwnd = h

        // Стили, без которых Windows не запускает Aero Snap и системные шорткаты.
        val style = u32.GetWindowLong(h, GWL_STYLE)
        u32.SetWindowLong(
            h,
            GWL_STYLE,
            style or WS_THICKFRAME or WS_CAPTION or WS_MAXIMIZEBOX or WS_MINIMIZEBOX or WS_SYSMENU,
        )

        // Нативная тень DWM.
        dwm?.DwmExtendFrameIntoClientArea(h, Margins(1, 1, 1, 1))

        val parentProc = object : WindowProc {
            override fun callback(hWnd: HWND, msg: Int, wParam: WPARAM, lParam: LPARAM): LRESULT {
                when (msg) {
                    WM_NCCALCSIZE -> {
                        if (wParam.toInt() != 0 && isMaximized(u32, hWnd)) {
                            val params = NcCalcParams(Pointer(lParam.toLong())).apply { read() }
                            val monitor = u32.MonitorFromRect(params.rgrc[0], 0)
                            if (monitor != null) {
                                val info = MONITORINFO().apply { cbSize = size() }
                                if (u32.GetMonitorInfo(monitor, info).booleanValue()) {
                                    params.rgrc[0] = info.rcWork
                                    params.write()
                                }
                            }
                        }
                        return LRESULT(0)
                    }
                    WM_NCHITTEST -> return LRESULT(hitTest(u32, hWnd, lParam).toLong())
                    WM_GETMINMAXINFO -> {
                        val info = MinMaxInfo(Pointer(lParam.toLong())).apply { read() }
                        val (sx, sy) = scale()
                        info.ptMinTrackSize.x = (MIN_WIDTH_DP * sx).toInt()
                        info.ptMinTrackSize.y = (MIN_HEIGHT_DP * sy).toInt()
                        info.write()
                        return LRESULT(0)
                    }
                    WM_ERASEBKGND -> return LRESULT(1)
                }
                val orig = origParentProc ?: return LRESULT(0)
                return u32.CallWindowProc(orig, hWnd, msg, wParam, lParam)
            }
        }
        parentProcRef = parentProc
        origParentProc = setWindowProc(u32, h, parentProc)

        // Дочерний SunAwtCanvas перехватывает мышь; прозрачность для неклиентских зон
        // позволяет Windows обработать заголовок и границы на родителе.
        val childProc = object : WindowProc {
            override fun callback(hWnd: HWND, msg: Int, wParam: WPARAM, lParam: LPARAM): LRESULT {
                if (msg == WM_NCHITTEST) {
                    val hit = hitTest(u32, h, lParam)
                    return LRESULT((if (hit == HTCLIENT) HTCLIENT else HTTRANSPARENT).toLong())
                }
                val orig = childProcs[hWnd] ?: return LRESULT(0)
                return u32.CallWindowProc(orig, hWnd, msg, wParam, lParam)
            }
        }
        childProcRef = childProc

        u32.EnumChildWindows(h, { child, _ ->
            val name = CharArray(64)
            u32.GetClassName(child, name, name.size)
            if (String(name).trimEnd('\u0000').startsWith("SunAwt")) {
                childProcs[child] = setWindowProc(u32, child, childProc)
            }
            true
        }, null)

        // Сообщаем Windows, что рамка изменилась.
        u32.SetWindowPos(
            h, null, 0, 0, 0, 0,
            SWP_FRAMECHANGED or SWP_NOMOVE or SWP_NOSIZE or SWP_NOZORDER or SWP_NOOWNERZORDER,
        )
    }

    fun uninstall() {
        disposed = true
        val u32 = user32 ?: return
        val h = hwnd ?: return
        if (!u32.IsWindow(h)) return

        origParentProc?.let { restoreWindowProc(u32, h, it) }
        childProcs.forEach { (child, proc) ->
            if (u32.IsWindow(child)) restoreWindowProc(u32, child, proc)
        }
        childProcs.clear()
        hwnd = null
    }

    private fun hitTest(u32: Win32User32, h: HWND, lParam: LPARAM): Int {
        val x = (lParam.toLong() and 0xFFFF).toShort().toInt()
        val y = ((lParam.toLong() shr 16) and 0xFFFF).toShort().toInt()
        val pt = POINT(x, y).also { u32.ScreenToClient(h, it) }

        val rect = RECT().also { u32.GetClientRect(h, it) }
        val width = rect.right - rect.left
        val height = rect.bottom - rect.top
        val (sx, sy) = scale()

        val border = (BORDER_DP * sx).toInt().coerceAtLeast(4)
        val corner = (CORNER_DP * sx).toInt().coerceAtLeast(10)
        val title = (TITLE_DP * sy).toInt()
        val buttons = (BUTTONS_DP * sx).toInt()

        if (!isMaximized(u32, h)) {
            if (pt.y < border) return when {
                pt.x < corner -> HTTOPLEFT
                pt.x >= width - corner -> HTTOPRIGHT
                else -> HTTOP
            }
            if (pt.y >= height - border) return when {
                pt.x < corner -> HTBOTTOMLEFT
                pt.x >= width - corner -> HTBOTTOMRIGHT
                else -> HTBOTTOM
            }
            if (pt.x < border) return HTLEFT
            if (pt.x >= width - border) return HTRIGHT
        }

        return if (pt.y < title && pt.x < width - buttons) HTCAPTION else HTCLIENT
    }

    /**
     * Только нативное состояние.
     *
     * `Frame.extendedState` после рестора перетаскиванием за заголовок остаётся MAXIMIZED,
     * из-за чего WM_NCCALCSIZE растягивал клиентскую область на весь монитор
     * (окно 440x760 с чёрным содержимым 1920x1040). WS_MAXIMIZE снимается сразу,
     * поэтому он и используется.
     */
    private fun isMaximized(u32: Win32User32, h: HWND): Boolean =
        u32.GetWindowLong(h, GWL_STYLE) and WS_MAXIMIZE != 0

    private fun scale(): Pair<Double, Double> {
        val tx = window.graphicsConfiguration?.defaultTransform
        return (tx?.scaleX ?: 1.0) to (tx?.scaleY ?: 1.0)
    }

    private fun setWindowProc(u32: Win32User32, h: HWND, proc: WindowProc): LONG_PTR =
        if (Platform.is64Bit()) u32.SetWindowLongPtr(h, GWLP_WNDPROC, proc)
        else u32.SetWindowLong(h, GWLP_WNDPROC, proc)

    private fun restoreWindowProc(u32: Win32User32, h: HWND, proc: LONG_PTR) {
        if (Platform.is64Bit()) u32.SetWindowLongPtr(h, GWLP_WNDPROC, proc)
        else u32.SetWindowLong(h, GWLP_WNDPROC, proc)
    }

    private companion object {
        const val GWL_STYLE = -16
        const val GWLP_WNDPROC = -4

        const val WS_CAPTION = 0x00C00000
        const val WS_THICKFRAME = 0x00040000
        const val WS_MAXIMIZE = 0x01000000
        const val WS_MAXIMIZEBOX = 0x00010000
        const val WS_MINIMIZEBOX = 0x00020000
        const val WS_SYSMENU = 0x00080000

        const val WM_ERASEBKGND = 0x0014
        const val WM_GETMINMAXINFO = 0x0024
        const val WM_NCCALCSIZE = 0x0083
        const val WM_NCHITTEST = 0x0084

        const val SWP_NOSIZE = 0x0001
        const val SWP_NOMOVE = 0x0002
        const val SWP_NOZORDER = 0x0004
        const val SWP_FRAMECHANGED = 0x0020
        const val SWP_NOOWNERZORDER = 0x0400

        const val HTCAPTION = 2
        const val HTCLIENT = 1
        const val HTTRANSPARENT = -1
        const val HTLEFT = 10
        const val HTRIGHT = 11
        const val HTTOP = 12
        const val HTTOPLEFT = 13
        const val HTTOPRIGHT = 14
        const val HTBOTTOM = 15
        const val HTBOTTOMLEFT = 16
        const val HTBOTTOMRIGHT = 17

        // Должны совпадать с размерами из WindowFrame.kt (34.dp заголовок, 3 кнопки по 42.dp).
        const val TITLE_DP = 34
        const val BUTTONS_DP = 126
        const val BORDER_DP = 6
        const val CORNER_DP = 14
        const val MIN_WIDTH_DP = 380
        const val MIN_HEIGHT_DP = 540

        val user32: Win32User32? by lazy {
            if (!Platform.isWindows()) null
            else runCatching {
                Native.load("user32", Win32User32::class.java, W32APIOptions.DEFAULT_OPTIONS)
            }.getOrNull()
        }

        val dwm: Win32DwmApi? by lazy {
            if (!Platform.isWindows()) null
            else runCatching {
                Native.load("dwmapi", Win32DwmApi::class.java, W32APIOptions.DEFAULT_OPTIONS)
            }.getOrNull()
        }
    }
}

internal interface Win32User32 : User32 {
    fun SetWindowLong(hWnd: HWND, nIndex: Int, wndProc: WindowProc): LONG_PTR
    fun SetWindowLong(hWnd: HWND, nIndex: Int, wndProc: LONG_PTR): LONG_PTR
    fun SetWindowLongPtr(hWnd: HWND, nIndex: Int, wndProc: WindowProc): LONG_PTR
    fun SetWindowLongPtr(hWnd: HWND, nIndex: Int, wndProc: LONG_PTR): LONG_PTR
    fun CallWindowProc(proc: LONG_PTR, hWnd: HWND, uMsg: Int, wParam: WPARAM, lParam: LPARAM): LRESULT
    fun ScreenToClient(hWnd: HWND, lpPoint: POINT): Boolean
}

internal interface Win32DwmApi : com.sun.jna.Library {
    fun DwmExtendFrameIntoClientArea(hWnd: HWND, pMarInset: Margins): Int
}

@Structure.FieldOrder("cxLeftWidth", "cxRightWidth", "cyTopHeight", "cyBottomHeight")
internal class Margins(
    @JvmField var cxLeftWidth: Int = 1,
    @JvmField var cxRightWidth: Int = 1,
    @JvmField var cyTopHeight: Int = 1,
    @JvmField var cyBottomHeight: Int = 1,
) : Structure()

@Structure.FieldOrder("rgrc", "lppos")
internal class NcCalcParams(p: Pointer? = null) : Structure(p) {
    @JvmField var rgrc: Array<RECT> = Array(3) { RECT() }
    @JvmField var lppos: Pointer? = null
}

@Structure.FieldOrder("ptReserved", "ptMaxSize", "ptMaxPosition", "ptMinTrackSize", "ptMaxTrackSize")
internal class MinMaxInfo(p: Pointer? = null) : Structure(p) {
    @JvmField var ptReserved: POINT = POINT()
    @JvmField var ptMaxSize: POINT = POINT()
    @JvmField var ptMaxPosition: POINT = POINT()
    @JvmField var ptMinTrackSize: POINT = POINT()
    @JvmField var ptMaxTrackSize: POINT = POINT()
}
