package ru.larp.desktop

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// --- Цветовая палитра larp.html и Android-клиента ---
val Bg = Color(0xFF000000)
val Sheet = Color(0xFF1C1C1C)
val Card = Color(0xFF141414)
val CardMode = Color(0xFF262626)
val Off = Color(0xFF1F1F1F)
val TextPrimary = Color(0xFFFFFFFF)
val TextDim = Color(0xFFA8A8A8)
val TextFaint = Color(0xFF555555)
val Accent = Color(0xFFFF6B35)
val AccentDark = Color(0xFFF0501F)
val StripeOff = Color(0xFF6B6B6B)
val StripeOffDark = Color(0xFF585858)
val BarTrack = Color(0xFF2A2A2A)
val CardBorder = Color(0xFF242424)
val InputBg = Color(0xFF0C0C0C)
val CardActiveBg = Color(0xFF1A1410)
val BadgeBg = Color(0xFF2B1912)
val DangerDim = Color(0xFFE05555)
val DotBorder = Color(0xFF5A5A5A)
val StatusOk = Color(0xFF7FDC7F)
val StatusError = Color(0xFFFF6B6B)
val Remove = Color(0xFF666666)
val ConfigText = Color(0xFFEEEEEE)

// Палитра экрана настроек (SettingsScreen)
object SettingsPalette {
    val ScreenBg = Color(0xFF12151C)

    val TopBarButtonBg = Color(0xFF262A33)
    val TopBarButtonText = Color(0xFFE3E5EC)

    val SectionHeader = Color(0xFFA8C7FA)
    val TextPrimary = Color(0xFFE3E5EC)
    val TextSecondary = Color(0xFFA9ADB8)
    val TextTertiary = Color(0xFF7F8593)

    val ActiveCardBg = Color(0xFF313A4A)
    val ActiveCardBorder = Color.Transparent

    val GroupCardBg = Color(0xFF262A33)
    val GroupCardBorder = Color.Transparent
    val Divider = Color.Transparent

    val RadioActive = Color(0xFFA8C7FA)
    val RadioInactive = Color(0xFF575D6A)

    val StatusConnected = Color(0xFF9BDFAC)

    val SheetBg = Color(0xFF1C202A)
    val DragHandle = Color(0xFF575D6A)
    val SheetIcon = Color(0xFFA8C7FA)

    val InputBg = Color(0xFF191D26)
    val InputBorder = Color(0xFF3A404E)
    val ButtonSubmit = Color(0xFFA8C7FA)

    val ChipNeutralBg = Color(0xFF323743)
    val ChipNeutralText = Color(0xFFA9ADB8)
    val ChipOkBg = Color(0xFF263A2E)
    val ChipErrorBg = Color(0xFF3D2727)
    val ChipErrorText = Color(0xFFF2B8B5)
    val StatusSlow = Color(0xFFE8D48B)

    val InfoBg = Color(0xFF1E222C)

    val IconPastelBlue = Color(0xFFA8C7FA)
    val IconPastelPink = Color(0xFFF2B8C6)
    val IconPastelOrange = Color(0xFFF7C599)
    val IconPastelGreen = Color(0xFFB7DCA9)
    val IconGlyph = Color(0xFF1C202A)
    val IconTonalBg = Color(0xFF333947)
}

/** cubic-bezier(.3,.9,.3,1) из larp.html. */
val LarpEasing = CubicBezierEasing(0.3f, 0.9f, 0.3f, 1f)

/** tabular-nums для числовых значений в карточках статов. */
val TabularNumbers = TextStyle(
    fontFeatureSettings = "tnum",
    fontWeight = FontWeight.Bold,
    fontSize = 14.sp,
)

val MonoConfig = TextStyle(
    fontFamily = FontFamily.Monospace,
    fontSize = 12.5.sp,
    lineHeight = 17.sp,
    color = Color(0xFFEEEEEE),
)

val LarpTypography = Typography()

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
