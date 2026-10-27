package ru.larp.desktop

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

@Composable
fun MainScreen(viewModel: LarpViewModel, onOpenSettings: () -> Unit) {
    val state by viewModel.toggleState.collectAsState()
    val stats by viewModel.stats.collectAsState()
    val connectAttempt by viewModel.connectAttempt.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Bg,
        contentColor = TextPrimary,
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(horizontal = 22.dp)
                .padding(top = 16.dp, bottom = 20.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            TopBar(onOpenSettings = onOpenSettings)

            Spacer(Modifier.height(20.dp))
            Column(
                Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Eyebrow(active = state != ToggleState.OFF)
                Spacer(Modifier.height(8.dp))
                LarpLogo(active = state != ToggleState.OFF)
            }

            Spacer(Modifier.height(24.dp))
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                BigToggle(
                    active = state != ToggleState.OFF,
                    onClick = viewModel::onToggle,
                    connectAttempt = connectAttempt,
                )
            }

            Spacer(Modifier.height(18.dp))
            StatusBlock(state)

            if (!errorMessage.isNullOrBlank()) {
                Spacer(Modifier.height(14.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF281313))
                        .border(1.dp, Color(0xFF5E2626), RoundedCornerShape(12.dp))
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Закрыть",
                        tint = StatusError,
                        modifier = Modifier.size(16.dp).clickable { viewModel.clearError() },
                    )
                    Text(
                        text = errorMessage ?: "",
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Medium,
                        color = StatusError,
                        lineHeight = 16.sp,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            // Распорка прижимает карточки статов к низу экрана (как margin-top: auto в larp.html)
            Spacer(Modifier.weight(1f))
            Spacer(Modifier.height(24.dp))

            StatsCards(visible = state == ToggleState.ON, stats = stats)
        }
    }
}

@Composable
private fun StatusBlock(state: ToggleState) {
    val alpha = remember { Animatable(1f) }
    var current by remember { mutableStateOf(state) }

    LaunchedEffect(state) {
        if (current != state) {
            alpha.animateTo(0f, tween(150))
            current = state
            alpha.animateTo(1f, tween(150))
        }
    }

    val title = when (current) {
        ToggleState.OFF -> "Отключено"
        ToggleState.CHECKING -> "Проверка соединения"
        ToggleState.CONNECTING -> "Подключение"
        ToggleState.ON -> "Подключено"
    }
    val sub: AnnotatedString = when (current) {
        ToggleState.OFF -> AnnotatedString("Ты выглядишь подозрительно.")
        ToggleState.CHECKING -> AnnotatedString("Проверка конфигурации…")
        ToggleState.CONNECTING -> AnnotatedString("Ожидание handshake с сервером…")
        ToggleState.ON -> buildAnnotatedString {
            append("Добро пожаловать в ")
            withStyle(SpanStyle(color = Accent, fontWeight = FontWeight.Bold)) {
                append("демократию")
            }
            append("!")
        }
    }

    Column(
        Modifier
            .fillMaxWidth()
            .alpha(alpha.value),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = title,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            color = TextPrimary,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(10.dp))
        Box(
            modifier = Modifier.heightIn(min = 26.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = sub,
                fontSize = 19.sp,
                lineHeight = 25.sp,
                fontFamily = FontFamily.SansSerif,
                color = TextPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp),
            )
        }
    }
}

@Composable
private fun StatsCards(visible: Boolean, stats: LarpStats) {
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(300),
        label = "cardsAlpha",
    )
    val ty by animateDpAsState(
        targetValue = if (visible) 0.dp else 12.dp,
        animationSpec = tween(300),
        label = "cardsTy",
    )
    Column(
        Modifier
            .fillMaxWidth()
            .alpha(alpha)
            .offset(y = ty),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        RoleCard(role = stats.role)
        StatCard(
            label = "Статистика",
            value = "↓ ${fmtTraffic(stats.downKb)} · ↑ ${fmtTraffic(stats.upKb)}",
        )
        ExitPointCard(
            label = "Точка выхода",
            endpoint = stats.endpoint,
            colo = stats.colo,
        )
    }
}

@Composable
private fun RoleCard(role: String) {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Card)
            .padding(horizontal = 16.dp, vertical = 12.dp),
    ) {
        Text(
            text = "Текущая роль",
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = FontFamily.SansSerif,
            color = TextDim,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = role,
            fontSize = if (role.length > 34) 14.sp else 15.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            color = TextPrimary,
            lineHeight = 20.sp,
        )
    }
}

@Composable
private fun ExitPointCard(label: String, endpoint: String, colo: String?) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Card)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = FontFamily.SansSerif,
                color = TextDim,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = endpoint,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                color = TextPrimary,
                style = TabularNumbers,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        if (colo != null) {
            Spacer(Modifier.width(12.dp))
            Text(
                text = colo,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                color = Accent,
                style = TabularNumbers,
            )
        }
    }
}

@Composable
private fun StatCard(label: String, value: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Card)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = FontFamily.SansSerif,
            color = TextDim,
            modifier = Modifier.padding(end = 12.dp),
        )
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            color = TextPrimary,
            style = TabularNumbers,
            textAlign = TextAlign.Right,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false),
        )
    }
}

private fun fmtTraffic(kb: Float): String {
    return when {
        kb < 1024f -> String.format(Locale.US, "%.1f КБ", kb)
        kb < 1024f * 1024f -> String.format(Locale.US, "%.1f МБ", kb / 1024f)
        else -> String.format(Locale.US, "%.1f ГБ", kb / (1024f * 1024f))
    }
}
