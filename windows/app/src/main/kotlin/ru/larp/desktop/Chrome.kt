package ru.larp.desktop

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

@Composable
fun TopBar(onOpenSettings: () -> Unit) {
    var showHelpDialog by remember { mutableStateOf(false) }
    val helpInteraction = remember { MutableInteractionSource() }
    val helpHovered by helpInteraction.collectIsHoveredAsState()

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
    ) {
        Column {
            Text(
                text = "LARP",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                letterSpacing = (-0.03).em,
                lineHeight = 30.sp,
                color = TextPrimary,
            )
        }
        Row(
            modifier = Modifier.padding(top = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = "?",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.SansSerif,
                color = if (helpHovered) TextPrimary else TextDim,
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(if (helpHovered) Color(0x1FFFFFFF) else Color.Transparent)
                    .clickable(
                        interactionSource = helpInteraction,
                        indication = null,
                        onClick = { showHelpDialog = true },
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp),
            )
            Burger(onClick = onOpenSettings)
        }
    }

    if (showHelpDialog) {
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            containerColor = Sheet,
            title = {
                Text("LARP", fontWeight = FontWeight.Bold, color = TextPrimary)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "LARP — клиент обхода сетевых ограничений с обфускацией пакетов AmneziaWG.",
                        color = TextDim,
                        fontSize = 14.sp,
                        lineHeight = 19.sp,
                    )
                    Text(
                        "Туннель использует службу Windows и официальный драйвер Wintun. " +
                            "Регистрация в Cloudflare генерирует WARP-профиль с junk-параметрами прямо на клиенте.",
                        color = TextDim,
                        fontSize = 13.sp,
                        lineHeight = 18.sp,
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showHelpDialog = false }) {
                    Text("Понятно", color = Accent, fontWeight = FontWeight.Bold)
                }
            },
        )
    }
}

@Composable
private fun Burger(onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val lineColor = if (isHovered) TextPrimary else TextDim
    val bg = if (isHovered) Color(0x1FFFFFFF) else Color.Transparent

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(bg)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            )
            .padding(horizontal = 8.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .width(24.dp)
                .height(16.dp),
        ) {
            listOf(0.dp, 7.dp, 14.dp).forEach { y ->
                Box(
                    Modifier
                        .offset(y = y)
                        .fillMaxWidth()
                        .height(2.dp)
                        .clip(RoundedCornerShape(1.dp))
                        .background(lineColor),
                )
            }
        }
    }
}
