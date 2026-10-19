package ru.larp.desktop

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import kotlinx.coroutines.launch

// Палитра — как в мобильном приложении
private object Pal {
    val Bg = Color(0xFF12151C)
    val Card = Color(0xFF262A33)
    val CardSelected = Color(0xFF313A4A)
    val TextPrimary = Color(0xFFE3E5EC)
    val TextSecondary = Color(0xFFA9ADB8)
    val TextTertiary = Color(0xFF7F8593)
    val Accent = Color(0xFFA8C7FA)
    val Error = Color(0xFFF2B8B5)
    val Off = Color(0xFF1C202A)
}

enum class ToggleState { OFF, CONNECTING, ON }

fun main() = application {
    Window(
        onCloseRequest = {
            engineRef?.shutdownSync() // закрытие окна гасит туннель
            exitApplication()
        },
        title = "LARP",
        state = rememberWindowState(width = 400.dp, height = 660.dp),
    ) {
        App()
    }
}

/** Ссылка на контроллер для закрытия окна (см. main). */
private var engineRef: EngineController? = null

@Composable
fun App() {
    val scope = rememberCoroutineScope()
    val controller = remember { EngineController(scope) }
    engineRef = controller

    var conf by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(true) }
    var registerError by remember { mutableStateOf<String?>(null) }
    var dnsIndex by remember { mutableStateOf(0) }

    val status by controller.status.collectAsState()
    val stats by controller.stats.collectAsState()

    fun loadConf() {
        conf = Store.loadConf()
        loading = false
    }

    LaunchedEffect(Unit) {
        dnsIndex = Store.loadProp("dns_index")?.toIntOrNull() ?: 0
        loadConf()
    }

    val toggle = when (status) {
        is TunnelStatus.Up -> ToggleState.ON
        is TunnelStatus.Connecting -> ToggleState.CONNECTING
        else -> ToggleState.OFF
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Pal.Bg)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "LARP",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Pal.TextPrimary,
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = "desktop",
                fontSize = 13.sp,
                color = Pal.TextTertiary,
            )
        }

        Spacer(Modifier.height(48.dp))

        BigToggle(
            state = toggle,
            enabled = conf != null,
            onClick = {
                val text = conf ?: return@BigToggle
                val servers = when (val id = Store.loadProp("dns")) {
                    null -> WarpDns.DEFAULT_SERVERS
                    WarpDns.CUSTOM_ID -> WarpDns.parseServers(Store.loadProp("dns_custom")) ?: WarpDns.DEFAULT_SERVERS
                    else -> WarpDns.PRESETS.firstOrNull { it.id == id }?.servers ?: WarpDns.DEFAULT_SERVERS
                }
                val confText = WarpDns.applyDns(text, servers)
                when (toggle) {
                    ToggleState.OFF -> controller.connect(confText)
                    else -> controller.disconnect()
                }
            },
        )

        Spacer(Modifier.height(20.dp))

        val statusLabel = when (toggle) {
            ToggleState.ON -> "Подключено"
            ToggleState.CONNECTING -> "Подключаю…"
            ToggleState.OFF -> "Отключено"
        }
        val statusColor = when (toggle) {
            ToggleState.ON -> Pal.Accent
            ToggleState.CONNECTING -> Pal.TextSecondary
            ToggleState.OFF -> Pal.TextSecondary
        }
        Text(statusLabel, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = statusColor)

        val failed = status as? TunnelStatus.Failed
        if (failed != null) {
            Spacer(Modifier.height(8.dp))
            Text(
                failed.error,
                fontSize = 12.sp,
                color = Pal.Error,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        Spacer(Modifier.height(24.dp))

        if (toggle == ToggleState.ON) {
            Text(
                "↓ ${formatBytes(stats.rxBytes)}   ↑ ${formatBytes(stats.txBytes)}",
                fontSize = 14.sp,
                color = Pal.TextSecondary,
            )
            Spacer(Modifier.height(6.dp))
            Text(
                "handshake: " + if (stats.lastHandshakeSec > 0) {
                    val ago = (System.currentTimeMillis() / 1000 - stats.lastHandshakeSec)
                    if (ago < 180) "${ago}с назад" else "${ago / 60}м назад"
                } else "нет",
                fontSize = 12.sp,
                color = Pal.TextTertiary,
            )
            Spacer(Modifier.height(4.dp))
            Text("endpoint: ${stats.endpoint}", fontSize = 12.sp, color = Pal.TextTertiary)
            Spacer(Modifier.height(20.dp))
        }

        Spacer(Modifier.weight(1f))

        // Профиль
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Pal.Card, RoundedCornerShape(16.dp))
                .padding(16.dp),
        ) {
            Text("Профиль WARP", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Pal.Accent)
            Spacer(Modifier.height(8.dp))
            when {
                loading -> Text("Загрузка…", fontSize = 13.sp, color = Pal.TextSecondary)
                conf == null -> {
                    Text(
                        "Профиль не создан. Нужна регистрация в Cloudflare (создаётся ключ и адрес, ничего больше не отправляется).",
                        fontSize = 13.sp,
                        color = Pal.TextSecondary,
                        lineHeight = 18.sp,
                    )
                    Spacer(Modifier.height(10.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Pal.Accent, RoundedCornerShape(12.dp))
                            .clickable {
                                registerError = null
                                scope.launch {
                                    val result = WarpRegistrar.registerAndBuild()
                                    result.onSuccess {
                                        Store.saveConf(it)
                                        loadConf()
                                    }.onFailure { e ->
                                        registerError = e.message ?: "Регистрация не удалась"
                                    }
                                }
                            }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("Создать WARP-профиль", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Pal.Bg)
                    }
                }
                else -> Text(
                    text = "Готов. Конфиг: warp.conf",
                    fontSize = 13.sp,
                    color = Pal.TextSecondary,
                )
            }
            registerError?.let {
                Spacer(Modifier.height(8.dp))
                Text(it, fontSize = 12.sp, color = Pal.Error)
            }
        }

        Spacer(Modifier.height(12.dp))

        // DNS-резолвер
        if (conf != null) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Pal.Card, RoundedCornerShape(16.dp))
                    .padding(16.dp),
            ) {
                Text("DNS-резолвер", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Pal.Accent)
                Spacer(Modifier.height(8.dp))
                val options = buildList {
                    add("Нейтральный (Cloudflare + Google)")
                    WarpDns.PRESETS.forEach { add(it.title) }
                    add("Свой список")
                }
                val ids = buildList {
                    add(null)
                    WarpDns.PRESETS.forEach { add(it.id) }
                    add(WarpDns.CUSTOM_ID)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        options[dnsIndex.coerceIn(options.indices)],
                        fontSize = 13.sp,
                        color = Pal.TextPrimary,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        "◀",
                        fontSize = 16.sp,
                        color = Pal.Accent,
                        modifier = Modifier
                            .clickable {
                                dnsIndex = (dnsIndex - 1 + options.size) % options.size
                                Store.saveProp("dns_index", dnsIndex.toString())
                            }
                            .padding(8.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "▶",
                        fontSize = 16.sp,
                        color = Pal.Accent,
                        modifier = Modifier
                            .clickable {
                                dnsIndex = (dnsIndex + 1) % options.size
                                Store.saveProp("dns_index", dnsIndex.toString())
                            }
                            .padding(8.dp),
                    )
                }
                Text(
                    "Применится при следующем включении VPN",
                    fontSize = 11.sp,
                    color = Pal.TextTertiary,
                )
            }
        }
    }
}

@Composable
private fun BigToggle(state: ToggleState, enabled: Boolean, onClick: () -> Unit) {
    val on = state == ToggleState.ON
    val connecting = state == ToggleState.CONNECTING

    val track by animateColorAsState(
        targetValue = when {
            on -> Pal.Accent
            connecting -> Pal.CardSelected
            else -> Pal.Off
        },
        animationSpec = tween(200),
        label = "track",
    )
    val knob by animateDpAsState(
        targetValue = if (on) 86.dp else 6.dp,
        animationSpec = tween(200),
        label = "knob",
    )

    Box(
        modifier = Modifier
            .size(width = 200.dp, height = 100.dp)
            .alpha(if (enabled) 1f else 0.4f)
            .background(track, RoundedCornerShape(50.dp))
            .then(if (enabled) Modifier.clickable(onClick = onClick) else Modifier),
        contentAlignment = Alignment.CenterStart,
    ) {
        Box(
            modifier = Modifier
                .padding(start = knob)
                .size(88.dp)
                .background(
                    if (on) Pal.Bg else Color.White,
                    CircleShape,
                ),
        )
    }
}

private fun formatBytes(bytes: Long): String = when {
    bytes >= 1 shl 20 -> "%.1f МБ".format(bytes / 1048576.0)
    bytes >= 1 shl 10 -> "%.1f КБ".format(bytes / 1024.0)
    else -> "$bytes Б"
}
