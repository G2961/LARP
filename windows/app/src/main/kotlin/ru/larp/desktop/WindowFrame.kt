package ru.larp.desktop

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.FrameWindowScope
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.WindowState
import com.sun.jna.Platform
import java.awt.Frame

/**
 * Базовая кнопка управления окном (свернуть, развернуть, закрыть) с hover-эффектом.
 */
@Composable
fun WindowControlButton(
    onClick: () -> Unit,
    hoverBackground: Color = Color(0x1FFFFFFF),
    pressedBackground: Color = Color(0x33FFFFFF),
    iconColor: Color = TextDim,
    hoverIconColor: Color = TextPrimary,
    modifier: Modifier = Modifier,
    drawIcon: DrawScope.(color: Color) -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()

    val currentBg = when {
        isPressed -> pressedBackground
        isHovered -> hoverBackground
        else -> Color.Transparent
    }
    val currentIconColor = if (isHovered || isPressed) hoverIconColor else iconColor

    Box(
        modifier = modifier
            .width(42.dp)
            .height(34.dp)
            .background(currentBg)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.size(10.dp)) {
            drawIcon(currentIconColor)
        }
    }
}

/**
 * Кнопка «Свернуть».
 */
@Composable
fun MinimizeButton(onClick: () -> Unit) {
    WindowControlButton(onClick = onClick) { color ->
        val stroke = 1.3.dp.toPx()
        val y = size.height * 0.75f
        drawLine(
            color = color,
            start = Offset(0f, y),
            end = Offset(size.width, y),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
    }
}

/**
 * Кнопка «Развернуть / Восстановить».
 */
@Composable
fun MaximizeButton(isMaximized: Boolean, onClick: () -> Unit) {
    WindowControlButton(onClick = onClick) { color ->
        val stroke = 1.2.dp.toPx()
        if (isMaximized) {
            val s = size.width * 0.72f
            val offsetBack = size.width * 0.28f
            // Задний квадрат
            drawRoundRect(
                color = color,
                topLeft = Offset(offsetBack, 0f),
                size = Size(s, s),
                cornerRadius = CornerRadius(1.2.dp.toPx()),
                style = Stroke(width = stroke),
            )
            // Передний квадрат
            drawRoundRect(
                color = color,
                topLeft = Offset(0f, offsetBack),
                size = Size(s, s),
                cornerRadius = CornerRadius(1.2.dp.toPx()),
                style = Stroke(width = stroke),
            )
        } else {
            drawRoundRect(
                color = color,
                topLeft = Offset.Zero,
                size = size,
                cornerRadius = CornerRadius(1.5.dp.toPx()),
                style = Stroke(width = stroke),
            )
        }
    }
}

/**
 * Кнопка «Закрыть» с фирменным красным hover в стиле LARP DangerDim.
 */
@Composable
fun CloseButton(onClick: () -> Unit) {
    WindowControlButton(
        onClick = onClick,
        hoverBackground = DangerDim,
        pressedBackground = Color(0xFFC04040),
        hoverIconColor = Color.White,
    ) { color ->
        val stroke = 1.3.dp.toPx()
        drawLine(
            color = color,
            start = Offset(0f, 0f),
            end = Offset(size.width, size.height),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = color,
            start = Offset(size.width, 0f),
            end = Offset(0f, size.height),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
    }
}

/**
 * Кастомный заголовок окна LARP со встроенной областью перетаскивания и кнопками управления.
 *
 * В Windows перетаскивание и снап делает сама ОС (см. [Win32WindowCustomizer]),
 * поэтому ручной setLocation там отключён — именно он вызывал тряску окна.
 */
@Composable
fun FrameWindowScope.CustomTitleBar(
    windowState: WindowState,
    titleBarBg: Color = Bg,
    onClose: () -> Unit,
) {
    val isMaximized = windowState.placement == WindowPlacement.Maximized ||
        (window.extendedState and Frame.MAXIMIZED_BOTH != 0)

    val titleBarDragModifier = if (Platform.isWindows()) {
        Modifier
    } else {
        Modifier
            .pointerInput(window) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    val loc = window.location
                    window.setLocation(
                        (loc.x + dragAmount.x).toInt(),
                        (loc.y + dragAmount.y).toInt(),
                    )
                }
            }
            .pointerInput(windowState) {
                detectTapGestures(
                    onDoubleTap = {
                        windowState.placement =
                            if (windowState.placement == WindowPlacement.Maximized) {
                                WindowPlacement.Floating
                            } else {
                                WindowPlacement.Maximized
                            }
                    },
                )
            }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(34.dp)
            .background(titleBarBg),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .then(titleBarDragModifier),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(Accent),
                )
                Text(
                    text = "LARP",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.SansSerif,
                    color = TextDim,
                    letterSpacing = 0.08.em,
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            MinimizeButton(onClick = { windowState.isMinimized = true })
            MaximizeButton(
                isMaximized = isMaximized,
                onClick = {
                    windowState.placement = if (isMaximized) {
                        WindowPlacement.Floating
                    } else {
                        WindowPlacement.Maximized
                    }
                },
            )
            CloseButton(onClick = onClose)
        }
    }
}

/**
 * Оболочка окна: кастомный заголовок и контент.
 *
 * На Windows подключается нативная обработка рамки (Aero Snap, ресайз, перетаскивание),
 * на остальных платформах ресайз обеспечивает Compose Desktop.
 */
@Composable
fun FrameWindowScope.WindowFrame(
    windowState: WindowState,
    titleBarBg: Color = Bg,
    onClose: () -> Unit,
    content: @Composable () -> Unit,
) {
    DisposableEffect(window) {
        val customizer = if (Platform.isWindows()) {
            Win32WindowCustomizer(window).also { it.install() }
        } else {
            null
        }
        onDispose { customizer?.uninstall() }
    }

    val isMaximized = windowState.placement == WindowPlacement.Maximized ||
        (window.extendedState and Frame.MAXIMIZED_BOTH != 0)
    val borderModifier = if (!isMaximized) {
        Modifier.border(1.dp, CardBorder)
    } else {
        Modifier
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .then(borderModifier)
            .background(Bg),
    ) {
        CustomTitleBar(
            windowState = windowState,
            titleBarBg = titleBarBg,
            onClose = onClose,
        )
        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            content()
        }
    }
}
