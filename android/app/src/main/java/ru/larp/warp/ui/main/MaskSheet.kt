package ru.larp.warp.ui.main

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import ru.larp.warp.ui.theme.Accent
import ru.larp.warp.ui.theme.CardMode
import ru.larp.warp.ui.theme.DotBorder
import ru.larp.warp.ui.theme.LarpEasing
import ru.larp.warp.ui.theme.Sheet
import ru.larp.warp.ui.theme.TextDim
import ru.larp.warp.ui.theme.TextPrimary
import kotlin.math.abs
import kotlin.math.roundToInt

/** Видимая высота шторки в свёрнутом состоянии поверх навигационной панели. */
val SheetPeekDp = 104.dp

@Composable
fun MaskSheet(
    modes: List<MaskMode>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    var isDragging by remember { mutableStateOf(false) }
    var dragDelta by remember { mutableFloatStateOf(0f) }
    var sheetHeight by remember { mutableIntStateOf(0) }
    val density = LocalDensity.current
    val scope = rememberCoroutineScope()

    val navBarBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    val navBarPx = with(density) { navBarBottom.toPx() }
    val peekContentPx = with(density) { SheetPeekDp.toPx() }
    val totalVisibleCollapsedPx = peekContentPx + navBarPx
    val collapsedOffset = (sheetHeight - totalVisibleCollapsedPx).coerceAtLeast(0f)
    val offset = remember { Animatable(0f) }

    LaunchedEffect(expanded, collapsedOffset) {
        if (!isDragging) {
            val target = if (expanded) 0f else collapsedOffset
            offset.animateTo(target, tween(350, easing = LarpEasing))
        }
    }

    Column(
        modifier
            .fillMaxWidth()
            .onSizeChanged { sheetHeight = it.height }
            .alpha(if (sheetHeight == 0) 0f else 1f)
            .offset { IntOffset(0, offset.value.roundToInt()) }
            .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
            .background(Sheet)
            .pointerInput(Unit) {
                detectTapGestures { expanded = !expanded }
            }
            .pointerInput(collapsedOffset) {
                detectVerticalDragGestures(
                    onDragStart = {
                        dragDelta = 0f
                        isDragging = true
                    },
                    onVerticalDrag = { change, delta ->
                        change.consume()
                        dragDelta += delta
                        scope.launch {
                            offset.snapTo((collapsedOffset + dragDelta).coerceIn(0f, collapsedOffset))
                        }
                    },
                    onDragEnd = {
                        isDragging = false
                        val movedPx = with(density) { 6.dp.toPx() }
                        val openPx = with(density) { 60.dp.toPx() }
                        val closePx = with(density) { 80.dp.toPx() }
                        expanded = if (abs(dragDelta) <= movedPx) {
                            !expanded
                        } else if (expanded) {
                            dragDelta < closePx
                        } else {
                            dragDelta < -openPx
                        }
                    },
                    onDragCancel = { isDragging = false },
                )
            }
            .padding(bottom = navBarBottom),
    ) {
        Spacer(Modifier.height(14.dp))
        Box(
            Modifier
                .align(Alignment.CenterHorizontally)
                .width(26.dp)
                .height(3.dp)
                .clip(CircleShape)
                .background(TextPrimary),
        )
        Spacer(Modifier.height(16.dp))

        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom,
        ) {
            Text(
                text = "Режим маскировки",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                color = TextPrimary,
            )
            Text(
                text = modes.getOrNull(selectedIndex)?.name.orEmpty(),
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                color = Accent,
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(
            text = "Выбери, кем притворяться. Роль подбирается под режим.",
            fontSize = 14.sp,
            lineHeight = 19.sp,
            fontFamily = FontFamily.SansSerif,
            color = TextDim,
            modifier = Modifier.padding(horizontal = 22.dp),
        )
        Spacer(Modifier.height(16.dp))
        Column(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            modes.forEachIndexed { index, mode ->
                ModeRow(
                    mode = mode,
                    selected = index == selectedIndex,
                    onClick = { onSelect(index) },
                )
            }
        }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun ModeRow(mode: MaskMode, selected: Boolean, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(CardMode)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            Modifier
                .size(22.dp)
                .clip(CircleShape)
                .background(if (selected) Accent else Color.Transparent)
                .border(2.dp, if (selected) Accent else DotBorder, CircleShape)
                .padding(4.dp),
            contentAlignment = Alignment.Center,
        ) {
            if (selected) {
                Box(
                    Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                        .background(CardMode),
                )
            }
        }
        Column(Modifier.weight(1f)) {
            Text(
                text = mode.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                color = TextPrimary,
            )
            Spacer(Modifier.height(3.dp))
            Text(
                text = mode.description,
                fontSize = 13.sp,
                lineHeight = 17.sp,
                fontFamily = FontFamily.SansSerif,
                color = TextDim,
            )
        }
    }
}
