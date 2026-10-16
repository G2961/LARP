package ru.larp.warp.ui.main

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import ru.larp.warp.R
import ru.larp.warp.ui.theme.Accent

/**
 * Фирменный логотип LARP (неоновый геометрический знак L из icons/icon.jpg).
 * В выключенном состоянии (off) — приглушённый монохром,
 * при подключении (checking/connecting/on) — насыщенный яркий оранжевый.
 */
@Composable
fun LarpLogo(active: Boolean, modifier: Modifier = Modifier) {
    val alpha by animateFloatAsState(if (active) 1f else 0.45f, tween(300), label = "logoAlpha")
    val colorFilter = if (active) {
        null
    } else {
        ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0f) })
    }

    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(id = R.drawable.larp_mark),
            contentDescription = "LARP",
            colorFilter = colorFilter,
            modifier = Modifier
                .size(96.dp)
                .alpha(alpha),
        )
    }
}

@Composable
fun Eyebrow(active: Boolean, modifier: Modifier = Modifier) {
    val alpha by animateFloatAsState(if (active) 1f else 0f, tween(300), label = "eyebrow")
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 14.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "ИГРАЕШЬ РОЛЬ ОБЫЧНОГО ТРАФИКА",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            letterSpacing = 0.3.em,
            color = Accent,
            modifier = Modifier.alpha(alpha),
            textAlign = TextAlign.Center,
        )
    }
}
