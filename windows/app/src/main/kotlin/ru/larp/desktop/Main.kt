@file:OptIn(androidx.compose.ui.ExperimentalComposeUiApi::class)

package ru.larp.desktop

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.sun.jna.Platform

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

fun main() = application {
    val windowState = rememberWindowState(width = 440.dp, height = 760.dp)
    Window(
        onCloseRequest = ::exitApplication,
        title = "LARP",
        state = windowState,
        decoration = appWindowDecoration,
    ) {
        LarpTheme {
            App(
                windowState = windowState,
                onClose = ::exitApplication,
            )
        }
    }
}

@Composable
fun FrameWindowScope.App(
    windowState: WindowState,
    onClose: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val viewModel = remember { LarpViewModel(scope) }
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Main) }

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
