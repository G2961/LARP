package ru.larp.desktop

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import kotlinx.coroutines.launch
import java.awt.Desktop
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths

private object Pal {
    val Bg = Color(0xFF12151C)
    val Card = Color(0xFF262A33)
    val TextPrimary = Color(0xFFE3E5EC)
    val TextSecondary = Color(0xFFA9ADB8)
    val TextTertiary = Color(0xFF7F8593)
    val Accent = Color(0xFFA8C7FA)
    val Error = Color(0xFFF2B8B5)
    val Glyph = Color(0xFF12151C)
}

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "LARP", state = rememberWindowState(width = 420.dp, height = 640.dp)) {
        App()
    }
}

@Composable
fun App() {
    val scope = rememberCoroutineScope()
    var conf by remember { mutableStateOf<String?>(null) }
    var registerError by remember { mutableStateOf<String?>(null) }
    var dnsIndex by remember { mutableStateOf(0) }
    var exportedPath by remember { mutableStateOf<String?>(null) }
    val scroll = rememberScrollState()

    LaunchedEffect(Unit) {
        dnsIndex = Store.loadProp("dns_index")?.toIntOrNull() ?: 0
        conf = Store.loadConf()
    }

    val dnsServers = when (val id = Store.loadProp("dns")) {
        null -> WarpDns.DEFAULT_SERVERS
        WarpDns.CUSTOM_ID -> WarpDns.parseServers(Store.loadProp("dns_custom")) ?: WarpDns.DEFAULT_SERVERS
        else -> WarpDns.PRESETS.firstOrNull { it.id == id }?.servers ?: WarpDns.DEFAULT_SERVERS
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Pal.Bg)
            .padding(20.dp)
            .verticalScroll(scroll),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("LARP", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Pal.TextPrimary)
            Spacer(Modifier.weight(1f))
            Text("desktop", fontSize = 13.sp, color = Pal.TextTertiary)
        }

        Spacer(Modifier.height(20.dp))

        // --- Профиль WARP ---
        Card {
            Text("Профиль WARP", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Pal.Accent)
            Spacer(Modifier.height(8.dp))
            when {
                conf == null -> {
                    Text(
                        "Профиль не создан. Регистрация в Cloudflare: генерируется ключ и адрес, ничего больше не отправляется.",
                        fontSize = 13.sp, color = Pal.TextSecondary, lineHeight = 18.sp,
                    )
                    Spacer(Modifier.height(10.dp))
                    AccentButton("Создать WARP-профиль") {
                        registerError = null
                        scope.launch {
                            WarpRegistrar.registerAndBuild()
                                .onSuccess {
                                    Store.saveConf(it)
                                    conf = it
                                }
                                .onFailure { registerError = it.message ?: "Регистрация не удалась" }
                        }
                    }
                }
                else -> Text("Готов. Конфиг: warp.conf", fontSize = 13.sp, color = Pal.TextSecondary)
            }
            registerError?.let {
                Spacer(Modifier.height(8.dp))
                Text(it, fontSize = 12.sp, color = Pal.Error)
            }
        }

        Spacer(Modifier.height(12.dp))

        // --- DNS-резолвер ---
        Card {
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
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    options[dnsIndex.coerceIn(options.indices)],
                    fontSize = 13.sp,
                    color = Pal.TextPrimary,
                    modifier = Modifier.weight(1f),
                )
                CycleArrow("◀") {
                    dnsIndex = (dnsIndex - 1 + options.size) % options.size
                    Store.saveProp("dns_index", dnsIndex.toString())
                }
                Spacer(Modifier.width(8.dp))
                CycleArrow("▶") {
                    dnsIndex = (dnsIndex + 1) % options.size
                    Store.saveProp("dns_index", dnsIndex.toString())
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        // --- Экспорт конфига для официального клиента ---
        Card {
            Text("Подключение", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Pal.Accent)
            Spacer(Modifier.height(8.dp))
            Text(
                "Туннель на Windows поднимает официальный клиент AmneziaWG. Экспортируй конфиг и импортируй его в клиент один раз.",
                fontSize = 13.sp, color = Pal.TextSecondary, lineHeight = 18.sp,
            )
            Spacer(Modifier.height(10.dp))
            AccentButton(
                label = if (conf != null) "Экспортировать конфиг на рабочий стол" else "Сначала создай профиль",
                enabled = conf != null,
            ) {
                val text = WarpDns.applyDns(conf ?: return@AccentButton, dnsServers)
                val desktop = Paths.get(System.getProperty("user.home"), "Desktop")
                Files.createDirectories(desktop)
                val target: Path = desktop.resolve("LARP-warp.conf")
                Files.writeString(target, text)
                exportedPath = target.toString()
                runCatching {
                    Desktop.getDesktop().open(target.parent.toFile())
                }
            }
            exportedPath?.let {
                Spacer(Modifier.height(8.dp))
                Text("Сохранено: $it", fontSize = 12.sp, color = Pal.TextSecondary)
            }
            Spacer(Modifier.height(10.dp))
            Text(
                "Как подключиться:\n" +
                    "1. Установи AmneziaWG для Windows: amnezia.org → Downloads.\n" +
                    "2. В клиенте: Import tunnel(s) from file → LARP-warp.conf.\n" +
                    "3. Connect. Готово — тот же обход, что на телефоне.",
                fontSize = 12.sp,
                color = Pal.TextTertiary,
                lineHeight = 17.sp,
            )
        }
    }
}

@Composable
private fun Card(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Pal.Card, RoundedCornerShape(16.dp))
            .padding(16.dp),
    ) {
        content()
    }
}

@Composable
private fun AccentButton(label: String, enabled: Boolean = true, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(if (enabled) Pal.Accent else Pal.TextTertiary.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(vertical = 10.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(label, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Pal.Glyph)
    }
}

@Composable
private fun CycleArrow(glyph: String, onClick: () -> Unit) {
    Text(
        glyph,
        fontSize = 16.sp,
        color = Pal.Accent,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 4.dp),
    )
}
