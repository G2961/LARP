@file:OptIn(androidx.compose.ui.ExperimentalComposeUiApi::class)

package ru.larp.desktop

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.FrameWindowScope
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowDecoration
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.sun.jna.Platform
import javax.swing.SwingUtilities

private sealed interface Screen {
    data object Main : Screen
    data object Settings : Screen
}

/**
 * На Windows ресайз делает Win32 (см. Win32WindowCustomizer),
 * поэтому встроенные 8dp-зоны Compose отключаем — иначе они перехватывают клики у кнопок.
 */
private val appWindowDecoration: WindowDecoration
    get() = if (Platform.isWindows()) {
        WindowDecoration.Undecorated(resizerThickness = 0.dp)
    } else {
        WindowDecoration.Undecorated()
    }

/**
 * Окно и системный трей.
 *
 * Закрытие (крестик, Alt+F4) сворачивает клиент в трей, а не завершает его —
 * полный выход только из меню трея (как у типичных VPN-клиентов).
 */
fun main() {
    WindowsSingleInstance.acquire()?.use { instance -> runApplication(instance) }
}

private fun runApplication(instance: WindowsSingleInstance) = application {
    val windowState = rememberWindowState(width = 440.dp, height = 760.dp)
    var windowVisible by remember { mutableStateOf(true) }
    var trayAvailable by remember { mutableStateOf(false) }

    Window(
        onCloseRequest = { if (trayAvailable) windowVisible = false else windowState.isMinimized = true },
        visible = windowVisible,
        title = "LARP",
        state = windowState,
        decoration = appWindowDecoration,
    ) {
        val restoreWindow: () -> Unit = {
            windowState.isMinimized = false
            windowState.placement = WindowPlacement.Maximized
            windowVisible = true
            // toFront — после recomposition, который реально показывает окно.
            SwingUtilities.invokeLater {
                window.isVisible = true
                window.toFront()
                window.requestFocus()
            }
        }
        DisposableEffect(instance) {
            val registration = instance.onActivation {
                SwingUtilities.invokeLater { restoreWindow() }
            }
            onDispose { registration.close() }
        }
        LarpTheme {
            App(
                windowState = windowState,
                onClose = { if (trayAvailable) windowVisible = false else windowState.isMinimized = true },
                onRestore = restoreWindow,
                isWindowVisible = { windowVisible },
                onExit = ::exitApplication,
                onTrayAvailable = { trayAvailable = it },
            )
        }
    }
}

@Composable
fun FrameWindowScope.App(
    windowState: WindowState,
    onClose: () -> Unit,
    onRestore: () -> Unit,
    isWindowVisible: () -> Boolean,
    onExit: () -> Unit,
    onTrayAvailable: (Boolean) -> Unit,
) {
    val scope = rememberCoroutineScope()
    val viewModel = remember { LarpViewModel(scope) }
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Main) }

    val tray = remember {
        if (Platform.isWindows()) {
            LarpTray(object : LarpTray.Listener {
                override fun onOpen() {
                    SwingUtilities.invokeLater { onRestore() }
                }

                override fun onToggle() {
                    SwingUtilities.invokeLater { viewModel.onToggle() }
                }

                override fun onExit() {
                    SwingUtilities.invokeLater { onExit() }
                }
            })
        } else {
            null
        }
    }

    DisposableEffect(tray) {
        onTrayAvailable(tray?.start() == true)
        onDispose { tray?.dispose() }
    }

    // Иконка окна/таскбара: Painter от BufferedImage в Compose не передать,
    // поэтому ставим напрямую через AWT.
    DisposableEffect(Unit) {
        window.iconImage = TrayIcons.windowIcon()
        onDispose { window.iconImage = null }
    }

    // Синхронизация иконки/подсказки трея с тумблером; тосты — только при скрытом окне.
    LaunchedEffect(tray) {
        val trayApi = tray ?: return@LaunchedEffect
        var last: ToggleState? = null
        viewModel.toggleState.collect { state ->
            trayApi.setState(TrayUi.stateOf(state))
            if (!isWindowVisible() && last != null && state != last) {
                when {
                    state == ToggleState.ON -> trayApi.showBalloon("LARP", "Подключено")
                    state == ToggleState.OFF && last == ToggleState.ON ->
                        trayApi.showBalloon("LARP", "Туннель отключён")
                    state == ToggleState.OFF && viewModel.errorMessage.value != null ->
                        trayApi.showBalloon("LARP", "Не удалось подключиться")
                }
            }
            last = state
        }
    }

    val titleBarBg = when (currentScreen) {
        is Screen.Main -> Bg
        is Screen.Settings -> SettingsPalette.ScreenBg
    }

    WindowFrame(
        windowState = windowState,
        titleBarBg = titleBarBg,
        onClose = onClose,
    ) {
        Box(modifier = Modifier.fillMaxSize().background(titleBarBg)) {
            Crossfade(
                targetState = currentScreen,
                animationSpec = tween(durationMillis = 200),
                label = "screen_transition",
            ) { screen ->
                when (screen) {
                    is Screen.Main -> {
                        MainScreen(
                            viewModel = viewModel,
                            onOpenSettings = { currentScreen = Screen.Settings },
                        )
                    }
                    is Screen.Settings -> {
                        SettingsScreen(
                            viewModel = viewModel,
                            onBack = { currentScreen = Screen.Main },
                        )
                    }
                }
            }
        }
    }
}
