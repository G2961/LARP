package ru.larp.warp.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Фирменный логотип LARP: анимированная надпись с живой облачной заливкой
 * (порт LogoView из 1.1.1.1). В выключенном состоянии — приглушённый
 * монохром, при подключении — насыщенный яркий.
 */
@Composable
fun LarpLogo(active: Boolean, modifier: Modifier = Modifier) {
    NebulaLogo(active = active, modifier = modifier)
}

@Composable
fun Eyebrow(active: Boolean, modifier: Modifier = Modifier) {
    // Надпись «играешь роль…» убрана по фидбеку: оставлен пустой распор,
    // чтобы лого не прыгало при смене состояния
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 14.dp),
    )
}
