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
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

private sealed interface Screen {
    data object Main : Screen
    data object Settings : Screen
}

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "LARP ${System.getProperty("larp.version", "dev")}",
        state = rememberWindowState(width = 440.dp, height = 760.dp),
    ) {
        LarpTheme {
            App()
        }
    }
}

@Composable
fun App() {
    val scope = rememberCoroutineScope()
    val viewModel = remember { LarpViewModel(scope) }
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Main) }

    Box(modifier = Modifier.fillMaxSize().background(Bg)) {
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
