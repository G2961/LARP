package ru.larp.warp.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import ru.larp.warp.ui.theme.TextPrimary
import ru.larp.warp.ui.theme.Accent
import ru.larp.warp.ui.theme.Sheet
import ru.larp.warp.ui.theme.TextDim
import ru.larp.warp.BuildConfig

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
                modifier = Modifier.clickable { showHelpDialog = true }.padding(horizontal = 4.dp),
            )
            Burger(onClick = onOpenSettings)
        }
    }
    if (showHelpDialog) {
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            containerColor = Sheet,
            title = { Text("LARP ${BuildConfig.VERSION_NAME}", color = TextPrimary) },
            text = {
                Text(
                    "Клиент WireGuard/AmneziaWG с импортом конфигураций и автоматической регистрацией WARP. " +
                        "Роли в интерфейсе — шутка, а не оценка защищённости соединения.",
                    color = TextDim,
                )
            },
            confirmButton = {
                TextButton(onClick = { showHelpDialog = false }) { Text("Понятно", color = Accent) }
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
