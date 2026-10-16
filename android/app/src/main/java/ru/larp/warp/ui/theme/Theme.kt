package ru.larp.warp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val LarpColorScheme = darkColorScheme(
    primary = Accent,
    secondary = AccentDark,
    background = Bg,
    onBackground = TextPrimary,
    surface = Sheet,
    onSurface = TextPrimary,
)

@Composable
fun LarpTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LarpColorScheme,
        typography = LarpTypography,
        content = content,
    )
}
