package ru.larp.warp.ui.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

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
