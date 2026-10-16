package ru.larp.warp.ui.main

import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import ru.larp.warp.R
import ru.larp.warp.data.Profile
import ru.larp.warp.data.WarpEndpoints
import ru.larp.warp.data.WarpRegistrar
import ru.larp.warp.ui.theme.Accent
import ru.larp.warp.ui.theme.BadgeBg
import ru.larp.warp.ui.theme.Bg
import ru.larp.warp.ui.theme.Card
import ru.larp.warp.ui.theme.CardActiveBg
import ru.larp.warp.ui.theme.CardBorder
import ru.larp.warp.ui.theme.DangerDim
import ru.larp.warp.ui.theme.DotBorder
import ru.larp.warp.ui.theme.MonoConfig
import ru.larp.warp.ui.theme.StatusError
import ru.larp.warp.ui.theme.TabularNumbers
import ru.larp.warp.ui.theme.TextDim
import ru.larp.warp.ui.theme.TextFaint
import ru.larp.warp.ui.theme.TextPrimary

@Composable
fun SettingsScreen(viewModel: LarpViewModel, onBack: () -> Unit) {
    val profiles by viewModel.profiles.collectAsState()
    val activeId by viewModel.activeProfileId.collectAsState()
    val status by viewModel.importStatus.collectAsState()
    val toggleState by viewModel.toggleState.collectAsState()
    val masqueProtocol by viewModel.masqueProtocol.collectAsState()
    val masqueConfig by viewModel.masqueConfig.collectAsState()
    val masqueHttp2 by viewModel.masqueHttp2.collectAsState()
    val masqueSni by viewModel.masqueSni.collectAsState()
    val masqueEndpoint by viewModel.masqueEndpoint.collectAsState()

    var manualInputExpanded by rememberSaveable { mutableStateOf(false) }
    var configText by rememberSaveable { mutableStateOf("") }
    var profileToDelete by remember { mutableStateOf<Profile?>(null) }
    var profileToRename by remember { mutableStateOf<Profile?>(null) }
    var renameText by remember { mutableStateOf("") }

    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val scope = rememberCoroutineScope()

    val filePicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            scope.launch(Dispatchers.IO) {
                val fileName = queryFileName(context, uri) ?: "файл.conf"
                val text = runCatching {
                    context.contentResolver.openInputStream(uri)?.use { stream ->
                        val maxBytes = 512 * 1024
                        val bytes = stream.readNBytes(maxBytes + 1)
                        if (bytes.size > maxBytes) null else String(bytes, Charsets.UTF_8)
                    }
                }.getOrNull()

                if (text == null) {
                    viewModel.importConfig("", "файл превышает 512 КБ")
                } else {
                    viewModel.importConfig(text, fileName)
                }
            }
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Bg,
        contentColor = TextPrimary,
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
        ) {
            Spacer(Modifier.height(10.dp))

            // Верхняя навигационная панель
            SettingsHeader(onBack = onBack)

            Spacer(Modifier.height(20.dp))

            // Блок статуса импорта (если есть)
            ImportStatusBanner(status = status)

            // Секция добавления конфига (быстрые кнопки)
            SectionTitle(title = "Добавить конфигурацию")
            Spacer(Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                ActionCard(
                    title = "Выбрать .conf",
                    subtitle = "Открыть файл",
                    icon = Icons.Default.Description,
                    onClick = { filePicker.launch(arrayOf("*/*")) },
                    modifier = Modifier.weight(1f),
                )
                ActionCard(
                    title = "Из буфера",
                    subtitle = "Вставить текст",
                    icon = Icons.Default.ContentPaste,
                    onClick = {
                        val clip = clipboardManager.getText()?.text.orEmpty().trim()
                        if (clip.isNotEmpty()) {
                            viewModel.importConfig(clip, "буфер обмена")
                        } else {
                            viewModel.importConfig("", "Буфер обмена пуст")
                        }
                    },
                    modifier = Modifier.weight(1f),
                )
            }

            Spacer(Modifier.height(12.dp))

            // Переключатель ручного ввода
            ManualInputToggle(
                expanded = manualInputExpanded,
                onToggle = { manualInputExpanded = !manualInputExpanded },
            )

            // Раскрывающееся терминальное поле ввода
            AnimatedVisibility(
                visible = manualInputExpanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically(),
            ) {
                Column(Modifier.padding(top = 10.dp)) {
                    ManualConfigInput(
                        value = configText,
                        onValueChange = { configText = it },
                        onSubmit = {
                            val ok = viewModel.importConfig(configText, "вставлен вручную")
                            if (ok) {
                                configText = ""
                                manualInputExpanded = false
                            }
                        },
                    )
                }
            }

            Spacer(Modifier.height(28.dp))

            // Секция списка профилей
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                SectionTitle(title = "Импортированные туннели")
                if (profiles.isNotEmpty()) {
                    Text(
                        text = "${profiles.size}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDim,
                    )
                }
            }
            Spacer(Modifier.height(10.dp))

            if (profiles.isEmpty()) {
                EmptyProfilesCard(onPickFile = { filePicker.launch(arrayOf("*/*")) })
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    profiles.forEach { profile ->
                        val isActive = profile.id == activeId
                        ProfileCard(
                            profile = profile,
                            isActive = isActive,
                            tunnelUp = toggleState == ToggleState.ON,
                            onSelect = { viewModel.setActiveProfile(profile.id) },
                            onDelete = { profileToDelete = profile },
                            onRename = {
                                renameText = profile.name
                                profileToRename = profile
                            },
                        )
                    }
                }
            }

            Spacer(Modifier.height(32.dp))

            // Выбор протокола основного туннеля
            ProtocolSection(
                masqueProtocol = masqueProtocol,
                masqueRegistered = !masqueConfig.isNullOrEmpty(),
                masqueHttp2 = masqueHttp2,
                masqueSni = masqueSni,
                masqueEndpoint = masqueEndpoint,
                onSetProtocol = viewModel::setMasqueProtocol,
                onRegister = { viewModel.registerMasque(android.os.Build.MODEL ?: "Android") },
                onSetHttp2 = viewModel::setMasqueHttp2,
                onSetSni = viewModel::setMasqueSni,
                onSetEndpoint = viewModel::setMasqueEndpoint,
            )

            Spacer(Modifier.height(32.dp))

            // Секция точки выхода WARP (эндпоинт + колокация)
            EndpointSection(viewModel)

            Spacer(Modifier.height(32.dp))

            DiagnosticsSection()

            Spacer(Modifier.height(32.dp))
        }

        // Диалог переименования профиля
        profileToRename?.let { target ->
            AlertDialog(
                onDismissRequest = { profileToRename = null },
                containerColor = Color(0xFF1A1A1A),
                title = {
                    Text(
                        text = "Переименовать туннель",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                    )
                },
                text = {
                    Column {
                        Text(
                            text = "Название видно только в приложении и не меняет сам конфиг.",
                            fontSize = 13.sp,
                            color = TextDim,
                            lineHeight = 17.sp,
                        )
                        Spacer(Modifier.height(12.dp))
                        BasicTextField(
                            value = renameText,
                            onValueChange = { renameText = it },
                            textStyle = androidx.compose.ui.text.TextStyle(
                                fontSize = 14.sp,
                                color = TextPrimary,
                            ),
                            cursorBrush = SolidColor(Accent),
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFF0C0C0C))
                                .border(1.dp, Color(0xFF1E1E1E), RoundedCornerShape(10.dp))
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                        )
                    }
                },
                confirmButton = {
                    TextButton(
                        enabled = renameText.isNotBlank(),
                        onClick = {
                            viewModel.renameProfile(target.id, renameText)
                            profileToRename = null
                        },
                    ) {
                        Text(text = "Сохранить", color = Accent, fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { profileToRename = null }) {
                        Text(text = "Отмена", color = TextDim)
                    }
                },
            )
        }

        // Диалог подтверждения удаления профиля
        profileToDelete?.let { target ->
            AlertDialog(
                onDismissRequest = { profileToDelete = null },
                containerColor = Color(0xFF1A1A1A),
                title = {
                    Text(
                        text = "Удалить туннель?",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                    )
                },
                text = {
                    Text(
                        text = "Конфигурация «${target.name}» будет безвозвратно удалена из памяти приложения.",
                        fontSize = 14.sp,
                        color = TextDim,
                    )
                },
                confirmButton = {
                    TextButton(onClick = {
                        viewModel.removeProfile(target.id)
                        profileToDelete = null
                    }) {
                        Text(text = "Удалить", color = DangerDim, fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { profileToDelete = null }) {
                        Text(text = "Отмена", color = TextDim)
                    }
                },
            )
        }
    }
}

@Composable
private fun SettingsHeader(onBack: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color(0xFF161616))
                .border(1.dp, CardBorder, CircleShape)
                .clickable(onClick = onBack),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Назад",
                tint = TextPrimary,
                modifier = Modifier.size(20.dp),
            )
        }
        Spacer(Modifier.width(16.dp))
        Column {
            Text(
                text = "Туннели и конфиги",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                color = TextPrimary,
            )
            Spacer(Modifier.height(1.dp))
            Text(
                text = "AmneziaWG / WireGuard",
                fontSize = 12.sp,
                color = TextDim,
            )
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 15.sp,
        fontWeight = FontWeight.SemiBold,
        fontFamily = FontFamily.SansSerif,
        color = TextPrimary,
    )
}

@Composable
private fun ActionCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Card)
            .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Accent,
            modifier = Modifier.size(22.dp),
        )
        Column {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
            )
            Spacer(Modifier.height(1.dp))
            Text(
                text = subtitle,
                fontSize = 11.5.sp,
                color = TextDim,
            )
        }
    }
}

@Composable
private fun ManualInputToggle(expanded: Boolean, onToggle: () -> Unit) {
    // Плавный поворот стрелки: вниз (свёрнуто) -> вверх (развёрнуто)
    val rotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = tween(durationMillis = 220),
        label = "manualArrow",
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onToggle)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = if (expanded) "Скрыть ввод текста" else "Ввести конфигурацию вручную",
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = Accent,
        )
        Icon(
            imageVector = Icons.Default.KeyboardArrowDown,
            contentDescription = null,
            tint = Accent,
            modifier = Modifier
                .size(18.dp)
                .graphicsLayer { rotationZ = rotation },
        )
    }
}

@Composable
private fun ManualConfigInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSubmit: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Card)
            .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
            .padding(14.dp),
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(Color(0xFF0C0C0C))
                .border(1.dp, Color(0xFF1E1E1E), RoundedCornerShape(10.dp))
                .padding(12.dp),
        ) {
            // Плейсхолдер под текстовым полем
            if (value.isEmpty()) {
                Text(
                    text = "[Interface]\nPrivateKey = ...\nAddress = 10.0.0.2/32\n\n[Peer]\nPublicKey = ...\nEndpoint = server:port",
                    style = MonoConfig,
                    color = Color(0xFF4A4A4A),
                    lineHeight = 17.sp,
                    modifier = Modifier.matchParentSize(),
                )
            }
            // Поле на всю высоту области: тап в любое место ставит курсор туда,
            // куда нажали, а не только в первую строку
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = MonoConfig,
                cursorBrush = SolidColor(Accent),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 120.dp, max = 240.dp),
            )
        }
        Spacer(Modifier.height(12.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Accent)
                .clickable(enabled = value.isNotBlank(), onClick = onSubmit)
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "Импортировать в туннели",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
            )
        }
    }
}

@Composable
private fun ProfileCard(
    profile: Profile,
    isActive: Boolean,
    tunnelUp: Boolean,
    onSelect: () -> Unit,
    onDelete: () -> Unit,
    onRename: () -> Unit,
) {
    val endpoint = extractEndpoint(profile.text)
    val isBuiltIn = profile.source == WarpRegistrar.AUTO_SOURCE
    var menuExpanded by remember { mutableStateOf(false) }

    // Плавная анимация при переключении активного туннеля:
    // предыдущий выбранный слегка сжимается, новый — расширяется до нормального
    val cardScale by animateFloatAsState(
        targetValue = if (isActive) 1f else 0.985f,
        animationSpec = tween(durationMillis = 220),
        label = "profileCardScale",
    )
    val cardBg by animateColorAsState(
        targetValue = if (isActive) CardActiveBg else Card,
        animationSpec = tween(durationMillis = 220),
        label = "profileCardBg",
    )
    val cardBorder by animateColorAsState(
        targetValue = if (isActive) Accent else CardBorder,
        animationSpec = tween(durationMillis = 220),
        label = "profileCardBorder",
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = cardScale
                scaleY = cardScale
            }
            .clip(RoundedCornerShape(16.dp))
            .background(cardBg)
            .border(
                width = 1.dp,
                color = cardBorder,
                shape = RoundedCornerShape(16.dp),
            )
            .clickable(onClick = onSelect)
            .padding(horizontal = 16.dp, vertical = 14.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Иконка файла-конфигурации
            Icon(
                imageVector = Icons.Default.Description,
                contentDescription = null,
                tint = Accent,
                modifier = Modifier.size(22.dp),
            )

            // Название, протокол и эндпоинт
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = profile.name,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    Image(
                        painter = painterResource(id = R.drawable.ic_larp_logo),
                        contentDescription = "AWG",
                        modifier = Modifier.size(20.dp),
                    )
                }

                Spacer(Modifier.height(3.dp))

                Text(
                    text = endpoint,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.SansSerif,
                    style = TabularNumbers,
                    color = TextDim,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            // Меню карточки: основной туннель удалять нельзя
            if (!isBuiltIn) {
                Box {
                    IconButton(onClick = { menuExpanded = true }, modifier = Modifier.size(28.dp)) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Меню",
                            tint = TextDim,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false },
                        containerColor = Color(0xFF1A1A1A),
                    ) {
                        DropdownMenuItem(
                            text = { Text(text = "Переименовать", fontSize = 14.sp, color = TextPrimary) },
                            onClick = {
                                menuExpanded = false
                                onRename()
                            },
                        )
                        DropdownMenuItem(
                            text = { Text(text = "Удалить", fontSize = 14.sp, color = DangerDim) },
                            onClick = {
                                menuExpanded = false
                                onDelete()
                            },
                        )
                    }
                }
            }
        }

        // Статус активного туннеля
        if (isActive && tunnelUp) {
            Spacer(Modifier.height(10.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Icon(
                    imageVector = Icons.Default.Link,
                    contentDescription = null,
                    tint = Accent,
                    modifier = Modifier.size(14.dp),
                )
                Text(
                    text = "Подключён",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Accent,
                )
                Spacer(Modifier.weight(1f))
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = TextFaint,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}

@Composable
private fun EmptyProfilesCard(onPickFile: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Card)
            .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Нет добавленных профилей",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "Загрузите файл .conf или вставьте готовый ключ из буфера обмена выше.",
            fontSize = 13.sp,
            color = TextDim,
            textAlign = TextAlign.Center,
            lineHeight = 18.sp,
        )
    }
}

@Composable
private fun ImportStatusBanner(status: ImportStatus?) {
    val error = status as? ImportStatus.Error ?: return

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF281313))
            .border(1.dp, Color(0xFF5E2626), RoundedCornerShape(12.dp))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Icon(
            imageVector = Icons.Default.Close,
            contentDescription = null,
            tint = StatusError,
            modifier = Modifier.size(16.dp),
        )
        Text(
            text = error.message,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = StatusError,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun DiagnosticsSection() {
    // Перечитываем при каждом входе на экран
    var crash by remember { mutableStateOf(ru.larp.warp.LarpApp.lastCrashSummary()) }
    var anr by remember { mutableStateOf(ru.larp.warp.util.Diagnostics.lastAnr()) }
    var events by remember { mutableStateOf(ru.larp.warp.util.Diagnostics.tail()) }

    SectionTitle(title = "Диагностика")
    Spacer(Modifier.height(10.dp))
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Card)
            .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp),
    ) {
        if (crash != null) {
            Text(
                text = "Последний сбой:",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = TextDim,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = crash.orEmpty(),
                fontSize = 12.sp,
                fontFamily = FontFamily.Monospace,
                color = StatusError,
                lineHeight = 15.sp,
            )
            Spacer(Modifier.height(10.dp))
        }
        if (anr != null) {
            Text(
                text = "Последнее зависание UI:",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = TextDim,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = anr.orEmpty(),
                fontSize = 12.sp,
                fontFamily = FontFamily.Monospace,
                color = StatusError,
                lineHeight = 15.sp,
                maxLines = 4,
            )
            Spacer(Modifier.height(10.dp))
        }
        if (events != null) {
            Text(
                text = "События:",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = TextDim,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = events.orEmpty(),
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                color = TextDim,
                lineHeight = 14.sp,
            )
            Spacer(Modifier.height(10.dp))
        }
        if (crash == null && anr == null && events == null) {
            Text(
                text = "Сбоев не зафиксировано.",
                fontSize = 13.sp,
                color = TextFaint,
            )
        }
        Text(
            text = "Очистить логи",
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = Accent,
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable {
                    ru.larp.warp.LarpApp.clearCrashLog()
                    ru.larp.warp.util.Diagnostics.clearAll()
                    crash = null
                    anr = null
                    events = null
                }
                .padding(vertical = 4.dp),
        )
    }
}

@Composable
private fun ProtocolSection(
    masqueProtocol: Boolean,
    masqueRegistered: Boolean,
    masqueHttp2: Boolean,
    masqueSni: String?,
    masqueEndpoint: String?,
    onSetProtocol: (Boolean) -> Unit,
    onRegister: () -> Unit,
    onSetHttp2: (Boolean) -> Unit,
    onSetSni: (String) -> Unit,
    onSetEndpoint: (String) -> Unit,
) {
    var editingSni by remember { mutableStateOf(false) }
    var editingEndpoint by remember { mutableStateOf(false) }

    SectionTitle(title = "Протокол туннеля")
    Spacer(Modifier.height(10.dp))
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Card)
            .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
            .padding(horizontal = 6.dp, vertical = 6.dp),
    ) {
        ProtocolRow(
            title = "AmneziaWG",
            note = "WireGuard с обфускацией, конфиги .conf",
            selected = !masqueProtocol,
            onClick = { onSetProtocol(false) },
        )
        ProtocolRow(
            title = "MASQUE",
            note = "временно отключён: конфликт Go-рантаймов, будет возвращён",
            selected = false,
            enabled = false,
            onClick = { },
        )
        if (false) {
            ProtocolRow(
                title = "MASQUE",
                note = if (masqueRegistered) {
                    "CONNECT-IP поверх HTTP/3, маскируется под HTTPS"
                } else {
                    "требуется регистрация устройства"
                },
                selected = masqueProtocol,
                enabled = masqueRegistered,
                onClick = { onSetProtocol(true) },
            )
            if (!masqueRegistered) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(onClick = onRegister)
                        .padding(horizontal = 10.dp, vertical = 9.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        tint = Accent,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = "Зарегистрировать MASQUE-устройство",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = Accent,
                    )
                }
            }

            // Обход DPI: доступны при выбранном MASQUE
            if (masqueProtocol && masqueRegistered) {
                ProtocolToggleRow(
                    title = "TCP fallback (HTTP/2)",
                    note = "если провайдер режет UDP/QUIC",
                    enabled = masqueHttp2,
                    onClick = { onSetHttp2(!masqueHttp2) },
                )
                ProtocolToggleRow(
                    title = "Endpoint IP",
                    note = masqueEndpoint?.takeIf { it.isNotBlank() } ?: "по умолчанию из регистрации",
                    enabled = false,
                    onClick = { editingEndpoint = true },
                )
                ProtocolToggleRow(
                    title = "SNI",
                    note = masqueSni?.takeIf { it.isNotBlank() } ?: "consumer-masque.cloudflareclient.com",
                    enabled = false,
                    onClick = { editingSni = true },
                )
            }
        }
    }

    if (editingEndpoint) {
        TextFieldDialog(
            title = "Endpoint IP",
            hint = "например 162.159.198.2",
            initialValue = masqueEndpoint.orEmpty(),
            onDismiss = { editingEndpoint = false },
            onConfirm = {
                onSetEndpoint(it)
                editingEndpoint = false
            },
        )
    }
    if (editingSni) {
        TextFieldDialog(
            title = "SNI",
            hint = "любой домен, например www.wikipedia.org",
            initialValue = masqueSni.orEmpty(),
            onDismiss = { editingSni = false },
            onConfirm = {
                onSetSni(it)
                editingSni = false
            },
        )
    }
}

@Composable
private fun ProtocolToggleRow(
    title: String,
    note: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = FontFamily.SansSerif,
                color = TextPrimary,
            )
            Text(
                text = note,
                fontSize = 11.sp,
                color = TextFaint,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Icon(
            imageVector = if (enabled) Icons.Default.Check else Icons.Default.Close,
            contentDescription = null,
            tint = if (enabled) Accent else TextFaint,
            modifier = Modifier.size(16.dp),
        )
    }
}

@Composable
private fun TextFieldDialog(
    title: String,
    hint: String,
    initialValue: String,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit,
) {
    var text by remember { mutableStateOf(initialValue) }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFF1A1A1A),
        title = {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
            )
        },
        text = {
            Column {
                Text(
                    text = hint,
                    fontSize = 13.sp,
                    color = TextDim,
                    lineHeight = 17.sp,
                )
                Spacer(Modifier.height(12.dp))
                BasicTextField(
                    value = text,
                    onValueChange = { text = it },
                    textStyle = androidx.compose.ui.text.TextStyle(
                        fontSize = 14.sp,
                        color = TextPrimary,
                    ),
                    cursorBrush = SolidColor(Accent),
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFF0C0C0C))
                        .border(1.dp, Color(0xFF1E1E1E), RoundedCornerShape(10.dp))
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(text.trim()) }) {
                Text(text = "Сохранить", color = Accent, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = "Отмена", color = TextDim)
            }
        },
    )
}

@Composable
private fun ProtocolRow(
    title: String,
    note: String,
    selected: Boolean,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 9.dp)
            .alpha(if (enabled) 1f else 0.45f),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .clip(CircleShape)
                .border(2.dp, if (selected) Accent else DotBorder, CircleShape)
                .padding(4.dp),
            contentAlignment = Alignment.Center,
        ) {
            if (selected) {
                Box(Modifier.fillMaxSize().clip(CircleShape).background(Accent))
            }
        }
        Column {
            Text(
                text = title,
                fontSize = 13.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                fontFamily = FontFamily.SansSerif,
                color = if (selected) TextPrimary else TextDim,
            )
            Text(
                text = note,
                fontSize = 11.sp,
                color = TextFaint,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun EndpointSection(viewModel: LarpViewModel) {
    val selected by viewModel.warpEndpoint.collectAsState()
    val scan by viewModel.scanState.collectAsState()
    val toggleState by viewModel.toggleState.collectAsState()
    val profiles by viewModel.profiles.collectAsState()
    val activeId by viewModel.activeProfileId.collectAsState()
    val masqueProtocol by viewModel.masqueProtocol.collectAsState()

    // Эндпоинт действует только на автосгенерированный WARP-профиль в AWG-режиме:
    // у кастомного конфига свой сервер, а MASQUE выбирает коло сам через anycast.
    val activeProfile = profiles.firstOrNull { it.id == activeId }
    val endpointSelectable = !masqueProtocol && activeProfile?.source == WarpRegistrar.AUTO_SOURCE

    SectionTitle(title = "Точка выхода (колокация)")
    Spacer(Modifier.height(6.dp))
    if (!masqueProtocol) {
        Text(
            text = "WARP использует anycast, поэтому фактическая точка выхода зависит от маршрута " +
                "до выбранного IP:порта. DME-узел может жёстко фильтровать трафик в сторону Telegram " +
                "MTProto, поэтому при проблемах с Telegram выбирайте альтернативную точку колокации, " +
                "если она доступна. Например, ARN-узел не имеет такой фильтрации, и Telegram-трафик " +
                "через него проходит нормально.",
            fontSize = 12.sp,
            color = TextDim,
            lineHeight = 16.sp,
        )
    } else {
        Text(
            text = "В режиме MASQUE точка выхода выбирается Cloudflare автоматически, " +
                "как у официального клиента 1.1.1.1: список эндпоинтов не применяется.",
            fontSize = 12.sp,
            color = TextDim,
            lineHeight = 16.sp,
        )
    }
    AnimatedVisibility(
        visible = !endpointSelectable && !masqueProtocol,
        enter = fadeIn() + expandVertically(),
        exit = fadeOut() + shrinkVertically(),
    ) {
        Column {
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Доступно только для туннеля «Основной»: активен кастомный конфиг со своим сервером.",
                fontSize = 12.sp,
                color = TextFaint,
                lineHeight = 16.sp,
            )
        }
    }
    Spacer(Modifier.height(10.dp))

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Card)
            .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
            .padding(horizontal = 6.dp, vertical = 6.dp),
    ) {
        WarpEndpoints.CANDIDATES.forEach { candidate ->
            val isSelected = selected == candidate.endpoint ||
                (selected == null && candidate.endpoint == WarpRegistrar.DEFAULT_ENDPOINT)
            val probe = scan.results[candidate.endpoint]

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(enabled = endpointSelectable) { viewModel.selectWarpEndpoint(candidate.endpoint) }
                    .padding(horizontal = 10.dp, vertical = 9.dp)
                    .alpha(if (endpointSelectable) 1f else 0.45f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // Радио-индикатор
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .border(2.dp, if (isSelected) Accent else DotBorder, CircleShape)
                        .padding(4.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    if (isSelected) {
                        Box(Modifier.fillMaxSize().clip(CircleShape).background(Accent))
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = candidate.endpoint,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        fontFamily = FontFamily.SansSerif,
                        color = if (isSelected) TextPrimary else TextDim,
                        style = TabularNumbers,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = candidate.note,
                        fontSize = 11.sp,
                        color = TextFaint,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                // Результат последнего скана
                when {
                    probe != null && probe.reachable -> Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Public,
                            contentDescription = null,
                            tint = TextFaint,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = buildString {
                                append(probe.latencyMs)
                                append(" мс")
                                probe.colo?.let { append(" · ").append(it) }
                            },
                            fontSize = 11.sp,
                            color = TextDim,
                            style = TabularNumbers,
                        )
                    }
                    probe != null -> Text(
                        text = probe.error ?: "нет ответа",
                        fontSize = 11.sp,
                        color = StatusError,
                    )
                    else -> Text(
                        text = "— не проверен",
                        fontSize = 11.sp,
                        color = TextFaint,
                    )
                }
            }
        }
    }

    Spacer(Modifier.height(10.dp))

    if (scan.running) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(BadgeBg)
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = "Скан: проверка ${scan.currentIndex}/${scan.totalCount}…",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Accent,
                style = TabularNumbers,
            )
            Text(
                text = "Отменить",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = TextDim,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = viewModel::cancelEndpointScan)
                    .padding(4.dp),
            )
        }
    } else {
        val tunnelBusy = toggleState == ToggleState.ON ||
            toggleState == ToggleState.CONNECTING || toggleState == ToggleState.CHECKING
        val scanDisabled = tunnelBusy || masqueProtocol
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(if (scanDisabled) Card else Accent)
                .clickable(enabled = !scanDisabled, onClick = viewModel::startEndpointScan)
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = when {
                    masqueProtocol -> "Скан работает только с AmneziaWG"
                    tunnelBusy -> "Скан недоступен при включённом туннеле"
                    else -> "Сканировать эндпоинты"
                },
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = if (scanDisabled) TextDim else Color.White,
            )
        }
    }
}

private fun extractEndpoint(config: String): String {
    return Regex("Endpoint\\s*=\\s*([^\\s\\n]+)", RegexOption.IGNORE_CASE)
        .find(config)?.groupValues?.get(1)?.trim() ?: "Без эндпоинта"
}

private fun queryFileName(context: android.content.Context, uri: Uri): String? {
    return runCatching {
        context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
            val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (nameIndex != -1 && cursor.moveToFirst()) {
                cursor.getString(nameIndex)
            } else null
        }
    }.getOrNull()
}
