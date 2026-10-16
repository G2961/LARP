package ru.larp.warp.ui.main

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import ru.larp.warp.ui.theme.Accent
import ru.larp.warp.ui.theme.LarpEasing
import ru.larp.warp.ui.theme.Off
import ru.larp.warp.ui.theme.TextPrimary

// Геометрия из larp.html: тумблер 194×97, рычаг 81, ход 97.
private val TrackWidth = 194.dp
private val TrackHeight = 97.dp
private val KnobSize = 81.dp
private val KnobMargin = 8.dp
private val KnobTravel = 97.dp
private val TrackRadius = 49.dp

/**
 * Плоский тумблер: off — тёмный, в активных состояниях (checking/connecting/on) — акцентный.
 */
@Composable
fun BigToggle(
    active: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val knobOffset by animateDpAsState(
        targetValue = if (active) KnobTravel else 0.dp,
        animationSpec = tween(durationMillis = 300, easing = LarpEasing),
        label = "knob",
    )
    val trackColor by animateColorAsState(
        targetValue = if (active) Accent else Off,
        animationSpec = tween(durationMillis = 250),
        label = "track",
    )
    Box(
        modifier = modifier
            .size(width = TrackWidth, height = TrackHeight)
            .clip(RoundedCornerShape(TrackRadius))
            .background(trackColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            ),
        contentAlignment = Alignment.TopStart,
    ) {
        Box(
            Modifier
                .offset(x = KnobMargin + knobOffset, y = KnobMargin)
                .size(KnobSize)
                .clip(CircleShape)
                .background(TextPrimary),
        )
    }
}
