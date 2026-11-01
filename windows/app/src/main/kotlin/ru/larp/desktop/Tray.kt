package ru.larp.desktop

import com.sun.jna.Memory
import com.sun.jna.Native
import com.sun.jna.Platform
import com.sun.jna.Pointer
import com.sun.jna.ptr.PointerByReference
import com.sun.jna.Structure
import com.sun.jna.WString
import com.sun.jna.platform.win32.BaseTSD.LONG_PTR
import com.sun.jna.platform.win32.Guid.GUID
import com.sun.jna.platform.win32.WinDef.HBITMAP
import com.sun.jna.platform.win32.WinDef.HICON
import com.sun.jna.platform.win32.WinDef.HWND
import com.sun.jna.platform.win32.WinDef.LPARAM
import com.sun.jna.platform.win32.WinDef.LRESULT
import com.sun.jna.platform.win32.WinDef.POINT
import com.sun.jna.platform.win32.WinDef.WPARAM
import com.sun.jna.platform.win32.WinNT.HANDLE
import com.sun.jna.platform.win32.WinUser.WindowProc
import com.sun.jna.win32.W32APIOptions
import com.sun.jna.win32.StdCallLibrary
import java.awt.AlphaComposite
import java.awt.BasicStroke
import java.awt.Color
import java.awt.RenderingHints
import java.awt.geom.Ellipse2D
import java.awt.geom.RoundRectangle2D
import java.awt.image.BufferedImage
import kotlin.concurrent.thread
import java.util.concurrent.CompletableFuture
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean

/** Состояние туннеля в терминах трея (CHECKING и CONNECTING не различаем). */
enum class TrayState { OFF, CONNECTING, ON }

/**
 * Чистая логика отображения трея: подписи меню, подсказки, маппинг [ToggleState].
 * Отделена от Win32-часть ради юнит-тестов.
 */
object TrayUi {
    fun stateOf(state: ToggleState): TrayState = when (state) {
        ToggleState.ON -> TrayState.ON
        ToggleState.OFF -> TrayState.OFF
        ToggleState.CHECKING, ToggleState.CONNECTING -> TrayState.CONNECTING
    }

    /** Пункт меню «Подключить/Отключить» — тот же глагол, что у тумблера. */
    fun toggleLabel(state: TrayState): String = when (state) {
        TrayState.OFF -> "Подключить"
        TrayState.CONNECTING -> "Отменить подключение"
        TrayState.ON -> "Отключить"
    }

    fun toggleEnabled(state: TrayState): Boolean = true

    /** Текст подсказки у иконки — формулировки из статуса на главном экране. */
    fun tooltip(state: TrayState): String = when (state) {
        TrayState.OFF -> "LARP — Отключено"
        TrayState.CONNECTING -> "LARP — Подключение"
        TrayState.ON -> "LARP — Подключено"
    }
}

/**
 * Программная отрисовка иконок LARP (в ресурсах проекта нет .ico/.png).
 *
 * Знак — кольцо с точкой: в трее прозрачный фон и цвет по состоянию туннеля,
 * для окна/таскбара — та же фигура на чёрном тайле с рамкой.
 */
object TrayIcons {
    private const val RING_OFF = 0xFFA0A0A0.toInt()
    private const val RING_CONNECTING = 0xFFFF6B35.toInt() // Accent
    private const val RING_ON = 0xFF35C759.toInt()

    fun trayImage(size: Int, state: TrayState): BufferedImage = when (state) {
        TrayState.OFF -> glyph(size, RING_OFF, dotAlpha = 0.25f, tile = false)
        TrayState.CONNECTING -> glyph(size, RING_CONNECTING, dotAlpha = 0.45f, tile = false)
        TrayState.ON -> glyph(size, RING_ON, dotAlpha = 1f, tile = false)
    }

    fun windowIcon(size: Int = 64): BufferedImage =
        glyph(size, RING_CONNECTING, dotAlpha = 1f, tile = true)

    private fun glyph(size: Int, ringArgb: Int, dotAlpha: Float, tile: Boolean): BufferedImage {
        val img = BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB)
        val g = img.createGraphics()
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)
            g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE)
            val s = size.toFloat()

            if (tile) {
                val radius = s * 0.22f
                val tileShape = RoundRectangle2D.Float(0f, 0f, s, s, radius, radius)
                g.color = Color(0x0A, 0x0A, 0x0A)
                g.fill(tileShape)
                g.color = Color(0x2A, 0x2A, 0x2A)
                g.stroke = BasicStroke((s * 0.02f).coerceAtLeast(1f))
                g.draw(tileShape)
            }

            val ringRadius = s * 0.32f
            g.color = Color(ringArgb, true)
            g.stroke = BasicStroke((s * 0.12f).coerceAtLeast(1f))
            g.draw(Ellipse2D.Float(s / 2f - ringRadius, s / 2f - ringRadius, ringRadius * 2f, ringRadius * 2f))

            val dotRadius = s * 0.15f
            g.composite = AlphaComposite.SrcOver.derive(dotAlpha)
            g.fill(Ellipse2D.Float(s / 2f - dotRadius, s / 2f - dotRadius, dotRadius * 2f, dotRadius * 2f))
        } finally {
            g.dispose()
        }
        return img
    }
}

/**
 * Иконка в системном трее Windows на чистом Win32 через JNA
 * (Shell_NotifyIconW + собственное скрытое окно-приёмник + TrackPopupMenu).
 *
 * Потоковая модель: владеет одним фоновым потоком с циклом GetMessage;
 * колбэки [Listener] приходят из этого потока — вызывающая сторона
 * обязана сама переключиться на EDT.
 *
 * Поведение:
 *  - двойной ЛКМ / Enter — показать и развернуть окно;
 *  - ПКМ (WM_CONTEXTMENU) — нативное меню: «Открыть», «Подключить/Отключить», «Выход»;
 *  - иконка и подсказка переключаются через [setState];
 *  - [showBalloon] — тост при смене статуса, пока окно скрыто;
 *  - после перезапуска проводника иконка пересоздаётся (TaskbarCreated);
 *  - [dispose] синхронно удаляет иконку (можно вызывать прямо перед выходом JVM).
 */
class LarpTray(private val listener: Listener) {

    interface Listener {
        fun onOpen()
        fun onToggle()
        fun onExit()
    }

    @Volatile private var state = TrayState.OFF
    @Volatile private var trayHwnd: HWND? = null
    private var threadRef: Thread? = null
    private var procRef: WindowProc? = null
    private var taskbarCreatedMsg = 0
    private var icons: List<HICON> = emptyList()
    private val stopping = AtomicBoolean(false)
    private val ready = CompletableFuture<Boolean>()
    private var lastSelectNs = 0L
    private var lastOpenNs = 0L

    fun start(): Boolean {
        if (!Platform.isWindows()) return false
        synchronized(this) {
            if (threadRef != null) return ready.getNow(false)
            threadRef = thread(isDaemon = true, name = "larp-tray") {
                // Без этого лога молчаливый провал инициализации выглядит как «иконка пропала».
                runCatching { runLoop() }.onFailure {
                    it.printStackTrace()
                    ready.complete(false)
                }
            }
        }
        return runCatching { ready.get(5, TimeUnit.SECONDS) }.getOrDefault(false)
    }

    /** Меняет иконку и подсказку. До готовности окна просто запоминает состояние. */
    fun setState(newState: TrayState) {
        state = newState
        val shell = trayShell ?: return
        val h = trayHwnd ?: return
        val icon = icons.getOrNull(newState.ordinal) ?: return
        val nid = NotifyIconData().apply {
            hWnd = h
            uID = TRAY_ID
            uFlags = NIF_ICON or NIF_TIP or NIF_SHOWTIP
            hIcon = icon
            setChars(szTip, TrayUi.tooltip(newState))
        }
        runCatching { shell.Shell_NotifyIconW(NIM_MODIFY, nid) }
    }

    /** Тост (балун) у часов. Можно вызывать из любого потока. */
    fun showBalloon(title: String, text: String) {
        val shell = trayShell ?: return
        val h = trayHwnd ?: return
        val nid = NotifyIconData().apply {
            hWnd = h
            uID = TRAY_ID
            uFlags = NIF_INFO
            setChars(szInfo, text)
            setChars(szInfoTitle, title)
            dwInfoFlags = NIIF_NONE
        }
        runCatching { shell.Shell_NotifyIconW(NIM_MODIFY, nid) }
    }

    /**
     * Убирает иконку синхронно (Shell_NotifyIcon можно звать из любого потока),
     * затем останавливает поток трея. Поток — daemon, поэтому даже при
     * жёстком выходе JVM иконка не «застрянет» в трее.
     */
    fun dispose() {
        stopping.set(true)
        val t = synchronized(this) { threadRef ?: return }
        val shell = trayShell
        val h = trayHwnd
        if (shell != null && h != null) {
            runCatching {
                shell.Shell_NotifyIconW(NIM_DELETE, NotifyIconData().apply {
                    hWnd = h
                    uID = TRAY_ID
                })
            }
        }
        if (h != null) {
            runCatching {
                trayUser32?.PostMessageW(h, WM_APP_QUIT, WPARAM(0), LPARAM(0))
            }
        }
        runCatching { t.join(1_500) }
        synchronized(this) {
            if (threadRef === t) {
                threadRef = null
                trayHwnd = null
            }
        }
    }

    // --- Внутреннее: поток трея и цикл сообщений ---

    private fun runLoop() {
        val u32 = checkNotNull(trayUser32) { "Не удалось загрузить user32" }
        val shell = checkNotNull(trayShell) { "Не удалось загрузить shell32" }

        val proc = object : WindowProc {
            override fun callback(hWnd: HWND, uMsg: Int, wParam: WPARAM, lParam: LPARAM): LRESULT =
                wndProc(u32, shell, hWnd, uMsg, wParam, lParam)
        }
        procRef = proc

        val hModule = HANDLE(checkNotNull(trayKernel32.GetModuleHandleW(null)))
        // Structure String fields are ANSI by default, even with W API methods.
        // WString is mandatory here; otherwise CreateWindowExW cannot find the class.
        val className = "${TRAY_CLASS}_${ProcessHandle.current().pid()}_${System.identityHashCode(this)}"
        val wndClass = TrayWndClassEx().apply {
            cbSize = size()
            lpfnWndProc = proc
            hInstance = hModule
            lpszClassName = WString(className)
        }
        check(u32.RegisterClassExW(wndClass) != 0.toShort()) { "RegisterClassExW: ${Native.getLastError()}" }
        try {
            val hwnd = checkNotNull(u32.CreateWindowExW(
                0, className, "LarpTrayHelper", 0,
                0, 0, 0, 0, null, null, hModule, null,
            )) { "CreateWindowExW: ${Native.getLastError()}" }
            trayHwnd = hwnd
            taskbarCreatedMsg = u32.RegisterWindowMessageW("TaskbarCreated")

            val size = trayIconSize(u32)
            icons = TrayState.entries.map { state -> makeIcon(u32, size, state) }

            check(addIcon(shell, hwnd)) { "Shell_NotifyIconW: ${Native.getLastError()}" }
            ready.complete(true)
            if (stopping.get()) u32.PostMessageW(hwnd, WM_APP_QUIT, WPARAM(0), LPARAM(0))

            val msg = TrayMsg()
            while (true) {
                val received = u32.GetMessageW(msg, null, 0, 0)
                if (received <= 0) break
                u32.TranslateMessage(msg)
                u32.DispatchMessageW(msg)
            }
        } finally {
            trayHwnd?.let { hwnd ->
                shell.Shell_NotifyIconW(NIM_DELETE, NotifyIconData().apply { hWnd = hwnd; uID = TRAY_ID })
                u32.DestroyWindow(hwnd)
            }
            icons.forEach { u32.DestroyIcon(it) }
            icons = emptyList()
            trayHwnd = null
            u32.UnregisterClassW(className, hModule)
            procRef = null
            ready.complete(false)
        }
    }

    private fun trayIconSize(u32: TrayUser32): Int {
        val w = u32.GetSystemMetrics(SM_CXSMICON)
        val h = u32.GetSystemMetrics(SM_CYSMICON)
        return (if (w > 0) w else if (h > 0) h else 16).coerceIn(12, 48)
    }

    private fun addIcon(shell: TrayShell32, hwnd: HWND): Boolean {
        val nid = NotifyIconData().apply {
            hWnd = hwnd
            uID = TRAY_ID
            uFlags = NIF_MESSAGE or NIF_ICON or NIF_TIP or NIF_SHOWTIP
            uCallbackMessage = WM_TRAY_CALLBACK
            hIcon = icons.getOrNull(state.ordinal) ?: HICON()
            setChars(szTip, TrayUi.tooltip(state))
        }
        if (!runCatching { shell.Shell_NotifyIconW(NIM_ADD, nid) }.getOrDefault(false)) return false
        val version = NotifyIconData().apply {
            hWnd = hwnd
            uID = TRAY_ID
            uVersion = NOTIFYICON_VERSION_4
        }
        runCatching { shell.Shell_NotifyIconW(NIM_SETVERSION, version) }
        return true
    }

    private fun wndProc(
        u32: TrayUser32,
        shell: TrayShell32,
        hWnd: HWND,
        msg: Int,
        wParam: WPARAM,
        lParam: LPARAM,
    ): LRESULT = when (msg) {
        WM_TRAY_CALLBACK -> {
            // NOTIFYICON_VERSION_4: lParam LOWORD — событие, HIWORD — ID иконки.
            when ((lParam.toLong() and 0xFFFF).toInt()) {
                WM_LBUTTONDBLCLK, NIN_KEYSELECT -> openWindow()
                NIN_SELECT -> {
                    // Some Explorer versions send NIN_SELECT instead of the legacy
                    // double-click event after NOTIFYICON_VERSION_4 negotiation.
                    val now = System.nanoTime()
                    if (lastSelectNs != 0L && now - lastSelectNs <= u32.GetDoubleClickTime().toLong() * 1_000_000) {
                        lastSelectNs = 0L
                        openWindow()
                    } else lastSelectNs = now
                }
                WM_CONTEXTMENU, WM_RBUTTONUP -> showMenu(u32, hWnd)
            }
            LRESULT(0)
        }
        taskbarCreatedMsg -> {
            // Проводник перезапустился — иконку нужно добавить заново.
            // 0 исключаем: по нему же приходит наш WM_NULL после меню.
            if (taskbarCreatedMsg != 0) addIcon(shell, hWnd)
            LRESULT(0)
        }
        WM_APP_QUIT -> {
            runCatching {
                shell.Shell_NotifyIconW(NIM_DELETE, NotifyIconData().apply {
                    this.hWnd = hWnd
                    uID = TRAY_ID
                })
            }
            u32.DestroyWindow(hWnd)
            trayHwnd = null
            LRESULT(0)
        }
        WM_DESTROY -> {
            u32.PostQuitMessage(0)
            LRESULT(0)
        }
        else -> u32.DefWindowProcW(hWnd, msg, wParam, lParam)
    }

    private fun openWindow() {
        val now = System.nanoTime()
        if (now - lastOpenNs < 200_000_000) return // suppress duplicate v4/legacy events
        lastOpenNs = now
        listener.onOpen()
    }

    private fun showMenu(u32: TrayUser32, hWnd: HWND) {
        val menu = u32.CreatePopupMenu() ?: return
        u32.AppendMenuW(menu, MF_STRING, LONG_PTR(IDM_OPEN.toLong()), "Открыть LARP")
        u32.AppendMenuW(menu, MF_SEPARATOR, LONG_PTR(0L), null)
        val toggleFlags = if (TrayUi.toggleEnabled(state)) MF_STRING else MF_GRAYED
        u32.AppendMenuW(menu, toggleFlags, LONG_PTR(IDM_TOGGLE.toLong()), TrayUi.toggleLabel(state))
        u32.AppendMenuW(menu, MF_SEPARATOR, LONG_PTR(0L), null)
        u32.AppendMenuW(menu, MF_STRING, LONG_PTR(IDM_EXIT.toLong()), "Выход")
        u32.SetMenuDefaultItem(menu, IDM_OPEN, 0)

        val pt = POINT()
        u32.GetCursorPos(pt)
        // Без SetForegroundWindow меню не закроется по клику вне его.
        u32.SetForegroundWindow(hWnd)
        val cmd = u32.TrackPopupMenuEx(
            menu,
            TPM_RIGHTBUTTON or TPM_BOTTOMALIGN or TPM_NONOTIFY or TPM_RETURNCMD,
            pt.x, pt.y, hWnd, null,
        )
        u32.PostMessageW(hWnd, WM_NULL, WPARAM(0), LPARAM(0))
        u32.DestroyMenu(menu)

        when (cmd) {
            IDM_OPEN -> listener.onOpen()
            IDM_TOGGLE -> listener.onToggle()
            IDM_EXIT -> listener.onExit()
        }
    }

    /** HICON из BufferedImage: 32-битный DIB (альфа) + пустая монхромная маска. */
    private fun makeIcon(u32: TrayUser32, size: Int, trayState: TrayState): HICON {
        val gdi = trayGdi32 ?: return HICON()
        val img = TrayIcons.trayImage(size, trayState)
        val pixels = img.getRGB(0, 0, size, size, null, 0, size)
        val data = ByteArray(size * size * 4)
        for (i in pixels.indices) {
            val p = pixels[i]
            data[i * 4] = (p and 0xFF).toByte()         // B
            data[i * 4 + 1] = ((p shr 8) and 0xFF).toByte()   // G
            data[i * 4 + 2] = ((p shr 16) and 0xFF).toByte()  // R
            data[i * 4 + 3] = ((p shr 24) and 0xFF).toByte()  // A
        }

        val hdc = u32.GetDC(null)
        try {
            val bits = PointerByReference()
            val hbmColor = gdi.CreateDIBSection(
                hdc, TrayBitmapInfo(size), DIB_RGB_COLORS, bits, null, 0,
            ) ?: return HICON()
            bits.value.write(0, data, 0, data.size)

            val maskStride = ((size + 15) / 16) * 2
            val maskBits = ByteArray(maskStride * size)
            val maskMem = Memory(maskBits.size.toLong())
            maskMem.write(0, maskBits, 0, maskBits.size)
            val hbmMask = gdi.CreateBitmap(size, size, 1, 1, maskMem) ?: return HICON()

            val icon = u32.CreateIconIndirect(TrayIconInfo().apply {
                fIcon = 1
                xHotspot = 0
                yHotspot = 0
                this.hbmMask = hbmMask
                this.hbmColor = hbmColor
            }) ?: return HICON()

            gdi.DeleteObject(hbmColor)
            gdi.DeleteObject(hbmMask)
            return icon
        } finally {
            u32.ReleaseDC(null, hdc)
        }
    }

    private fun setChars(target: ShortArray, value: String) {
        val chars = value.take(target.size - 1)
        for (i in target.indices) {
            target[i] = if (i < chars.length) chars[i].code.toShort() else 0
        }
    }

    private companion object {
        const val TRAY_CLASS = "LarpTrayWnd"
        const val TRAY_ID = 1

        const val NIM_ADD = 0
        const val NIM_MODIFY = 1
        const val NIM_DELETE = 2
        const val NIM_SETVERSION = 3

        const val NIF_MESSAGE = 0x01
        const val NIF_ICON = 0x02
        const val NIF_TIP = 0x04
        const val NIF_INFO = 0x10
        const val NIF_SHOWTIP = 0x80
        const val NIIF_NONE = 0x00
        const val NOTIFYICON_VERSION_4 = 4

        const val WM_NULL = 0x0000
        const val WM_DESTROY = 0x0002
        const val WM_CONTEXTMENU = 0x007B
        const val WM_LBUTTONUP = 0x0202
        const val WM_LBUTTONDBLCLK = 0x0203
        const val WM_RBUTTONUP = 0x0205
        const val NIN_SELECT = 0x0400
        const val NIN_KEYSELECT = 0x0401

        const val WM_TRAY_CALLBACK = 0x8001 // WM_APP + 1
        const val WM_APP_QUIT = 0x8003      // WM_APP + 3

        const val MF_STRING = 0x0000
        const val MF_GRAYED = 0x0001
        const val MF_SEPARATOR = 0x0800

        const val TPM_RIGHTBUTTON = 0x0002
        const val TPM_BOTTOMALIGN = 0x0020
        const val TPM_NONOTIFY = 0x0080
        const val TPM_RETURNCMD = 0x0100

        const val SM_CXSMICON = 49
        const val SM_CYSMICON = 50
        const val DIB_RGB_COLORS = 0

        const val IDM_OPEN = 1
        const val IDM_TOGGLE = 2
        const val IDM_EXIT = 3

        val trayUser32: TrayUser32? by lazy {
            if (!Platform.isWindows()) null
            else runCatching {
                Native.load("user32", TrayUser32::class.java, W32APIOptions.DEFAULT_OPTIONS)
            }.getOrNull()
        }

        val trayShell: TrayShell32? by lazy {
            if (!Platform.isWindows()) null
            else runCatching {
                Native.load("shell32", TrayShell32::class.java, W32APIOptions.DEFAULT_OPTIONS)
            }.getOrNull()
        }

        val trayGdi32: TrayGdi32? by lazy {
            if (!Platform.isWindows()) null
            else runCatching {
                Native.load("gdi32", TrayGdi32::class.java, W32APIOptions.DEFAULT_OPTIONS)
            }.getOrNull()
        }

        val trayKernel32: TrayKernel32 by lazy {
            Native.load("kernel32", TrayKernel32::class.java, W32APIOptions.DEFAULT_OPTIONS)
        }
    }
}

// --- JNA-биндинги (свои тонкие интерфейсы, как в Win32WindowCustomizer) ---

internal interface TrayShell32 : StdCallLibrary {
    fun Shell_NotifyIconW(dwMessage: Int, lpData: NotifyIconData): Boolean
}

internal interface TrayUser32 : StdCallLibrary {
    fun RegisterClassExW(lpwcx: TrayWndClassEx): Short
    fun CreateWindowExW(
        dwExStyle: Int,
        lpClassName: String,
        lpWindowName: String,
        dwStyle: Int,
        x: Int, y: Int, nWidth: Int, nHeight: Int,
        hWndParent: HWND?,
        hMenu: HANDLE?,
        hInstance: HANDLE,
        lpParam: Pointer?,
    ): HWND?

    fun DefWindowProcW(hWnd: HWND, uMsg: Int, wParam: WPARAM, lParam: LPARAM): LRESULT
    fun GetMessageW(lpMsg: TrayMsg, hWnd: HWND?, wMsgFilterMin: Int, wMsgFilterMax: Int): Int
    fun TranslateMessage(lpMsg: TrayMsg): Boolean
    fun DispatchMessageW(lpMsg: TrayMsg): LRESULT
    fun PostQuitMessage(nExitCode: Int)
    fun PostMessageW(hWnd: HWND?, uMsg: Int, wParam: WPARAM, lParam: LPARAM): Boolean
    fun DestroyWindow(hWnd: HWND): Boolean
    fun SetForegroundWindow(hWnd: HWND): Boolean
    fun GetCursorPos(lpPoint: POINT): Boolean
    fun CreatePopupMenu(): HANDLE?
    fun AppendMenuW(hMenu: HANDLE, uFlags: Int, uIDNewItem: LONG_PTR, lpNewItem: String?): Boolean
    fun SetMenuDefaultItem(hMenu: HANDLE, uItem: Int, fByPos: Int): Boolean
    fun TrackPopupMenuEx(hMenu: HANDLE, uFlags: Int, x: Int, y: Int, hWnd: HWND, lptpm: Pointer?): Int
    fun DestroyMenu(hMenu: HANDLE): Boolean
    fun CreateIconIndirect(piconinfo: TrayIconInfo): HICON?
    fun DestroyIcon(hIcon: HICON): Boolean
    fun GetDC(hWnd: HWND?): HANDLE?
    fun ReleaseDC(hWnd: HWND?, hDC: HANDLE?): Int
    fun RegisterWindowMessageW(lpString: String): Int
    fun GetSystemMetrics(nIndex: Int): Int
    fun GetDoubleClickTime(): Int
    fun UnregisterClassW(lpClassName: String, hInstance: HANDLE): Boolean
}

internal interface TrayGdi32 : StdCallLibrary {
    fun CreateDIBSection(
        hDC: HANDLE?,
        pbmi: TrayBitmapInfo,
        iUsage: Int,
        ppvBits: PointerByReference,
        hSection: Pointer?,
        dwOffset: Int,
    ): HBITMAP?

    fun CreateBitmap(nWidth: Int, nHeight: Int, nPlanes: Int, nBitCount: Int, lpBits: Pointer?): HBITMAP?
    fun DeleteObject(hObject: HANDLE): Boolean
}

internal interface TrayKernel32 : StdCallLibrary {
    fun GetModuleHandleW(lpModuleName: String?): Pointer?
}

@Structure.FieldOrder(
    "cbSize", "hWnd", "uID", "uFlags", "uCallbackMessage", "hIcon",
    "szTip", "dwState", "dwStateMask", "szInfo", "uVersion", "szInfoTitle",
    "dwInfoFlags", "guidItem", "hBalloonIcon",
)
internal class NotifyIconData : Structure() {
    @JvmField var cbSize: Int = 0
    @JvmField var hWnd: HWND = HWND()
    @JvmField var uID: Int = 0
    @JvmField var uFlags: Int = 0
    @JvmField var uCallbackMessage: Int = 0
    @JvmField var hIcon: HICON = HICON()
    @JvmField var szTip: ShortArray = ShortArray(128)
    @JvmField var dwState: Int = 0
    @JvmField var dwStateMask: Int = 0
    @JvmField var szInfo: ShortArray = ShortArray(256)
    @JvmField var uVersion: Int = 0
    @JvmField var szInfoTitle: ShortArray = ShortArray(64)
    @JvmField var dwInfoFlags: Int = 0
    @JvmField var guidItem: GUID = GUID()
    @JvmField var hBalloonIcon: HICON = HICON()

    init {
        cbSize = size()
    }
}

@Structure.FieldOrder(
    "cbSize", "style", "lpfnWndProc", "cbClsExtra", "cbWndExtra", "hInstance",
    "hIcon", "hCursor", "hbrBackground", "lpszMenuName", "lpszClassName", "hIconSm",
)
internal class TrayWndClassEx : Structure() {
    @JvmField var cbSize: Int = 0
    @JvmField var style: Int = 0
    @JvmField var lpfnWndProc: WindowProc? = null
    @JvmField var cbClsExtra: Int = 0
    @JvmField var cbWndExtra: Int = 0
    @JvmField var hInstance: HANDLE = HANDLE()
    @JvmField var hIcon: HICON = HICON()
    @JvmField var hCursor: HANDLE = HANDLE()
    @JvmField var hbrBackground: HANDLE = HANDLE()
    @JvmField var lpszMenuName: WString? = null
    @JvmField var lpszClassName: WString = WString("")
    @JvmField var hIconSm: HICON = HICON()
}

@Structure.FieldOrder("hwnd", "message", "wParam", "lParam", "time", "pt", "lPrivate")
internal class TrayMsg : Structure() {
    @JvmField var hwnd: HWND = HWND()
    @JvmField var message: Int = 0
    @JvmField var wParam: WPARAM = WPARAM(0)
    @JvmField var lParam: LPARAM = LPARAM(0)
    @JvmField var time: Int = 0
    @JvmField var pt: POINT = POINT()
    @JvmField var lPrivate: Int = 0
}

@Structure.FieldOrder("fIcon", "xHotspot", "yHotspot", "hbmMask", "hbmColor")
internal class TrayIconInfo : Structure() {
    @JvmField var fIcon: Int = 1
    @JvmField var xHotspot: Int = 0
    @JvmField var yHotspot: Int = 0
    @JvmField var hbmMask: HBITMAP = HBITMAP()
    @JvmField var hbmColor: HBITMAP = HBITMAP()
}

@Structure.FieldOrder(
    "biSize", "biWidth", "biHeight", "biPlanes", "biBitCount", "biCompression",
    "biSizeImage", "biXPelsPerMeter", "biYPelsPerMeter", "biClrUsed", "biClrImportant",
)
internal class TrayBitmapInfoHeader(width: Int = 0, height: Int = 0) : Structure() {
    @JvmField var biSize: Int = 0
    @JvmField var biWidth: Int = width
    @JvmField var biHeight: Int = -height // top-down
    @JvmField var biPlanes: Short = 1
    @JvmField var biBitCount: Short = 32
    @JvmField var biCompression: Int = 0 // BI_RGB
    @JvmField var biSizeImage: Int = 0
    @JvmField var biXPelsPerMeter: Int = 0
    @JvmField var biYPelsPerMeter: Int = 0
    @JvmField var biClrUsed: Int = 0
    @JvmField var biClrImportant: Int = 0

    init {
        biSize = size()
    }
}

@Structure.FieldOrder("bmiHeader", "bmiColors")
internal class TrayBitmapInfo(width: Int = 0) : Structure() {
    @JvmField var bmiHeader: TrayBitmapInfoHeader = TrayBitmapInfoHeader(width, width)
    @JvmField var bmiColors: IntArray = IntArray(1)
}
