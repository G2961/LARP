package ru.larp.desktop

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

@Composable
fun TopBar(onOpenSettings: () -> Unit) {
    var showHelpDialog by remember { mutableStateOf(false) }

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
            modifier = Modifier.padding(top = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(28.dp),
        ) {
            Text(
                text = "?",
                fontSize = 24.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = FontFamily.SansSerif,
                color = TextPrimary,
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .clickable { showHelpDialog = true }
                    .padding(horizontal = 4.dp),
            )
            Burger(onClick = onOpenSettings)
        }
    }

    if (showHelpDialog) {
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            containerColor = Sheet,
            title = {
                Text("LARP ${System.getProperty("larp.version", "dev")}", fontWeight = FontWeight.Bold, color = TextPrimary)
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
    Box(
        modifier = Modifier
            .width(28.dp)
            .height(20.dp)
            .clickable(onClick = onClick),
    ) {
        listOf(0.dp, 9.dp, 18.dp).forEach { y ->
            Box(
                Modifier
                    .offset(y = y)
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(TextPrimary),
            )
        }
    }
}
