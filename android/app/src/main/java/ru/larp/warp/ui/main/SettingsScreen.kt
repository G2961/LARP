package ru.larp.warp.ui.main

import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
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
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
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
import ru.larp.warp.data.WarpDns
import ru.larp.warp.data.WarpEndpoints
import ru.larp.warp.data.WarpRegistrar
import ru.larp.warp.ui.theme.DangerDim
import ru.larp.warp.ui.theme.MonoConfig
import ru.larp.warp.ui.theme.StatusError
import ru.larp.warp.ui.theme.TabularNumbers

/** Накопленная дельта скролла (px), после которой закреплённая панель прячется/показывается. */
private const val HEADER_SCROLL_THRESHOLD_PX = 36f

private object SettingsPalette {
    val ScreenBg = Color(0xFF12151C)

    val TopBarButtonBg = Color(0xFF262A33)
    val TopBarButtonText = Color(0xFFE3E5EC)

    val SectionHeader = Color(0xFFA8C7FA)
    val TextPrimary = Color(0xFFE3E5EC)
    val TextSecondary = Color(0xFFA9ADB8)
    val TextTertiary = Color(0xFF7F8593)

    val ActiveCardBg = Color(0xFF313A4A)
    val ActiveCardBorder = Color.Transparent

    val GroupCardBg = Color(0xFF262A33)
    val GroupCardBorder = Color.Transparent
    val Divider = Color.Transparent

    val RadioActive = Color(0xFFA8C7FA)
    val RadioInactive = Color(0xFF575D6A)

    val StatusConnected = Color(0xFF9BDFAC)

    val SheetBg = Color(0xFF1C202A)
    val DragHandle = Color(0xFF575D6A)
    val SheetIcon = Color(0xFFA8C7FA)

    val InputBg = Color(0xFF191D26)
    val InputBorder = Color(0xFF3A404E)
    val ButtonSubmit = Color(0xFFA8C7FA)

    // Чипы статусов справа от строк
    val ChipNeutralBg = Color(0xFF323743)
    val ChipNeutralText = Color(0xFFA9ADB8)
    val ChipOkBg = Color(0xFF263A2E)
    val ChipErrorBg = Color(0xFF3D2727)
    val ChipErrorText = Color(0xFFF2B8B5)
    val StatusSlow = Color(0xFFE8D48B)

    // Фон информационных подсказок — чуть темнее обычных плашек
    val InfoBg = Color(0xFF1E222C)

    // Пастельные подложки иконок с тёмным глифом
    val IconPastelBlue = Color(0xFFA8C7FA)
    val IconPastelPink = Color(0xFFF2B8C6)
    val IconPastelOrange = Color(0xFFF7C599)
    val IconPastelGreen = Color(0xFFB7DCA9)
    val IconGlyph = Color(0xFF1C202A)
    val IconTonalBg = Color(0xFF333947)
}

/** Форма плашки в группе: внешние углы крупные, внутренние стыки мелкие. */
private fun groupShape(index: Int, count: Int): RoundedCornerShape {
    val big = 28.dp
    val small = 5.dp
    return RoundedCornerShape(
        topStart = if (index == 0) big else small,
        topEnd = if (index == 0) big else small,
        bottomEnd = if (index == count - 1) big else small,
        bottomStart = if (index == count - 1) big else small,
    )
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun SettingsScreen(viewModel: LarpViewModel, onBack: () -> Unit) {
    val profiles by viewModel.profiles.collectAsState()
    val activeId by viewModel.activeProfileId.collectAsState()
    val status by viewModel.importStatus.collectAsState()
    val toggleState by viewModel.toggleState.collectAsState()

    var showAddSheet by rememberSaveable { mutableStateOf(false) }
    var manualEntry by rememberSaveable { mutableStateOf(false) }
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

    fun openAddSheet() {
        manualEntry = false
        showAddSheet = true
    }

    val scrollState = rememberScrollState()

    // Закреплённая верхняя панель: скролл вниз — уезжает вверх,
    // скролл вверх — возвращается. Направление считаем по дельтам nested scroll:
    // они приходят на каждый кадр жеста, в отличие от snapshotFlow по значению
    // scrollState, который при резком флинге схлопывает кадры и панель не прятал.
    var headerVisible by remember { mutableStateOf(true) }
    val headerScrollConnection = remember {
        object : NestedScrollConnection {
            var accumulated = 0f
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                accumulated += available.y
                if (accumulated < -HEADER_SCROLL_THRESHOLD_PX) {
                    headerVisible = false
                    accumulated = 0f
                } else if (accumulated > HEADER_SCROLL_THRESHOLD_PX) {
                    headerVisible = true
                    accumulated = 0f
                }
                return Offset.Zero
            }
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = SettingsPalette.ScreenBg,
        contentColor = SettingsPalette.TextPrimary,
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .nestedScroll(headerScrollConnection)
                .padding(horizontal = 20.dp),
        ) {
            Spacer(Modifier.height(10.dp))

            // Верхняя панель: назад + «+ Добавить» — закреплена, реагирует на направление скролла
            AnimatedVisibility(
                visible = headerVisible,
                enter = expandVertically(tween(200)) + fadeIn(tween(200)),
                exit = shrinkVertically(tween(200)) + fadeOut(tween(200)),
            ) {
                HeaderBar(onBack = onBack, onAdd = ::openAddSheet)
            }

            Spacer(Modifier.height(24.dp))

            Column(
                Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(scrollState),
            ) {
                // Блок ошибки импорта (если есть)
                ImportStatusBanner(status = status, modifier = Modifier.padding(bottom = 16.dp))

                // Секция списка профилей
                SectionTitle(title = "Импортированные туннели")
                Spacer(Modifier.height(12.dp))

                if (profiles.isEmpty()) {
                    EmptyProfilesCard(onAdd = ::openAddSheet)
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        profiles.forEachIndexed { index, profile ->
                            TunnelCard(
                                profile = profile,
                                isActive = profile.id == activeId,
                                index = index,
                                count = profiles.size,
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

            Spacer(Modifier.height(28.dp))

                // Секция точки выхода WARP (эндпоинт + колокация)
                EndpointSection(viewModel)

                Spacer(Modifier.height(28.dp))

                // Секция DNS-резолвера (обход геоблокировок нейросетей)
                DnsSection(viewModel)

                Spacer(Modifier.height(28.dp))
            }
        }

        // Bottom sheet «Добавить конфигурацию»
        if (showAddSheet) {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { showAddSheet = false },
                sheetState = sheetState,
                containerColor = SettingsPalette.SheetBg,
                dragHandle = {
                    Box(
                        modifier = Modifier
                            .padding(top = 10.dp, bottom = 10.dp)
                            .size(width = 36.dp, height = 4.dp)
                            .clip(CircleShape)
                            .background(SettingsPalette.DragHandle),
                    )
                },
            ) {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(bottom = 28.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = if (manualEntry) "Ввести вручную" else "Добавить конфигурацию",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = SettingsPalette.TextPrimary,
                        )
                        IconButton(
                            onClick = {
                                if (manualEntry) {
                                    manualEntry = false
                                } else {
                                    showAddSheet = false
                                }
                            },
                            modifier = Modifier.size(28.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Закрыть",
                                tint = SettingsPalette.TextSecondary,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }

                    Spacer(Modifier.height(12.dp))

                    if (manualEntry) {
                        ManualConfigInput(
                            value = configText,
                            onValueChange = { configText = it },
                            onSubmit = {
                                val ok = viewModel.importConfig(configText, "вставлен вручную")
                                if (ok) {
                                    configText = ""
                                    manualEntry = false
                                    showAddSheet = false
                                }
                            },
                        )
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            SheetActionRow(
                                icon = Icons.Default.Description,
                                iconBg = SettingsPalette.IconPastelBlue,
                                title = "Выбрать .conf",
                                subtitle = "Открыть файл",
                                onClick = {
                                    showAddSheet = false
                                    filePicker.launch(arrayOf("*/*"))
                                },
                            )
                            SheetActionRow(
                                icon = Icons.Default.ContentPaste,
                                iconBg = SettingsPalette.IconPastelGreen,
                                title = "Из буфера",
                                subtitle = "Вставить текст",
                                onClick = {
                                    showAddSheet = false
                                    val clip = clipboardManager.getText()?.text.orEmpty().trim()
                                    if (clip.isNotEmpty()) {
                                        viewModel.importConfig(clip, "буфер обмена")
                                    } else {
                                        viewModel.importConfig("", "Буфер обмена пуст")
                                    }
                                },
                            )
                            SheetActionRow(
                                icon = Icons.Default.Edit,
                                iconBg = SettingsPalette.IconPastelOrange,
                                title = "Ввести вручную",
                                subtitle = "Ввести параметры конфигурации",
                                onClick = { manualEntry = true },
                            )
                        }
                    }
                }
            }
        }

        // Диалог переименования профиля
        profileToRename?.let { target ->
            AlertDialog(
                onDismissRequest = { profileToRename = null },
                containerColor = SettingsPalette.SheetBg,
                title = {
                    Text(
                        text = "Переименовать туннель",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = SettingsPalette.TextPrimary,
                    )
                },
                text = {
                    Column {
                        Text(
                            text = "Название видно только в приложении и не меняет сам конфиг.",
                            fontSize = 13.sp,
                            color = SettingsPalette.TextSecondary,
                            lineHeight = 17.sp,
                        )
                        Spacer(Modifier.height(12.dp))
                        BasicTextField(
                            value = renameText,
                            onValueChange = { renameText = it },
                            textStyle = TextStyle(
                                fontSize = 14.sp,
                                color = SettingsPalette.TextPrimary,
                            ),
                            cursorBrush = SolidColor(SettingsPalette.RadioActive),
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(SettingsPalette.InputBg)
                                .border(1.dp, SettingsPalette.InputBorder, RoundedCornerShape(10.dp))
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
                        Text(text = "Сохранить", color = SettingsPalette.RadioActive, fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { profileToRename = null }) {
                        Text(text = "Отмена", color = SettingsPalette.TextSecondary)
                    }
                },
            )
        }

        // Диалог подтверждения удаления профиля
        profileToDelete?.let { target ->
            AlertDialog(
                onDismissRequest = { profileToDelete = null },
                containerColor = SettingsPalette.SheetBg,
                title = {
                    Text(
                        text = "Удалить туннель?",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = SettingsPalette.TextPrimary,
                    )
                },
                text = {
                    Text(
                        text = "Конфигурация «${target.name}» будет безвозвратно удалена из памяти приложения.",
                        fontSize = 14.sp,
                        color = SettingsPalette.TextSecondary,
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
                        Text(text = "Отмена", color = SettingsPalette.TextSecondary)
                    }
                },
            )
        }
    }
}

@Composable
private fun HeaderBar(onBack: () -> Unit, onAdd: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(SettingsPalette.TopBarButtonBg)
                .clickable(onClick = onBack),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Назад",
                tint = SettingsPalette.TextPrimary,
                modifier = Modifier.size(22.dp),
            )
        }
        Text(
            text = "Настройки",
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium,
            color = SettingsPalette.TextPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(SettingsPalette.TopBarButtonBg)
                .clickable(onClick = onAdd)
                .padding(horizontal = 16.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null,
                tint = SettingsPalette.TopBarButtonText,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = "Добавить",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = SettingsPalette.TopBarButtonText,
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
        color = SettingsPalette.SectionHeader,
    )
}

@Composable
private fun RadioDot(selected: Boolean) {
    Box(
        modifier = Modifier
            .size(22.dp)
            .border(
                width = 2.dp,
                color = if (selected) SettingsPalette.RadioActive else SettingsPalette.RadioInactive,
                shape = CircleShape,
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (selected) {
            Box(
                Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(SettingsPalette.RadioActive),
            )
        }
    }
}

/**
 * Карточка туннеля: отдельная плашка с позицией в группе (index/count),
 * выбранный профиль подсвечен тонально.
 */
@Composable
private fun TunnelCard(
    profile: Profile,
    isActive: Boolean,
    index: Int,
    count: Int,
    onSelect: () -> Unit,
    onDelete: () -> Unit,
    onRename: () -> Unit,
) {
    val endpoint = extractEndpoint(profile.text)
    val isBuiltIn = profile.source == WarpRegistrar.AUTO_SOURCE
    var menuExpanded by remember { mutableStateOf(false) }

    val cardBg by animateColorAsState(
        targetValue = if (isActive) SettingsPalette.ActiveCardBg else SettingsPalette.GroupCardBg,
        animationSpec = tween(durationMillis = 200),
        label = "tunnelCardBg",
    )

    val shape = groupShape(index, count)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(cardBg)
            .border(
                width = 1.dp,
                color = if (isActive) SettingsPalette.RadioActive.copy(alpha = 0.3f) else Color.Transparent,
                shape = shape,
            )
            .clickable(onClick = onSelect)
            .padding(horizontal = 18.dp, vertical = 14.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            RadioDot(selected = isActive)

            // Логотип в тональном круге
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(SettingsPalette.IconTonalBg),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_larp_logo),
                    contentDescription = "AWG",
                    modifier = Modifier.size(22.dp),
                )
            }

            // Название и эндпоинт
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = profile.name,
                    fontSize = 16.sp,
                    fontWeight = if (isActive) FontWeight.Medium else FontWeight.Normal,
                    color = SettingsPalette.TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = endpoint,
                    fontSize = 14.sp,
                    style = TabularNumbers,
                    color = SettingsPalette.TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            // Меню карточки: только для кастомных туннелей (основной нельзя переименовывать и удалять)
            if (!isBuiltIn) {
                Box {
                    IconButton(onClick = { menuExpanded = true }, modifier = Modifier.size(28.dp)) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Меню",
                            tint = SettingsPalette.TextSecondary,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false },
                        containerColor = SettingsPalette.SheetBg,
                    ) {
                        DropdownMenuItem(
                            text = { Text(text = "Переименовать", fontSize = 14.sp, color = SettingsPalette.TextPrimary) },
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
    }
}

@Composable
private fun EmptyProfilesCard(onAdd: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(SettingsPalette.GroupCardBg)
            .clickable(onClick = onAdd)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Нет добавленных профилей",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = SettingsPalette.TextPrimary,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "Нажмите «Добавить», чтобы открыть .conf, вставить ключ из буфера или ввести конфигурацию вручную.",
            fontSize = 13.sp,
            color = SettingsPalette.TextSecondary,
            textAlign = TextAlign.Center,
            lineHeight = 18.sp,
        )
    }
}

@Composable
private fun ImportStatusBanner(status: ImportStatus?, modifier: Modifier = Modifier) {
    val error = status as? ImportStatus.Error ?: return

    Row(
        modifier = modifier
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
private fun SheetActionRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconBg: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(SettingsPalette.GroupCardBg)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(iconBg),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = SettingsPalette.IconGlyph,
                modifier = Modifier.size(20.dp),
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                color = SettingsPalette.TextPrimary,
            )
            Spacer(Modifier.height(1.dp))
            Text(
                text = subtitle,
                fontSize = 14.sp,
                color = SettingsPalette.TextSecondary,
                lineHeight = 19.sp,
            )
        }
    }
}

@Composable
private fun ManualConfigInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSubmit: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(SettingsPalette.InputBg)
                .border(1.dp, SettingsPalette.InputBorder, RoundedCornerShape(10.dp))
                .padding(12.dp),
        ) {
            if (value.isEmpty()) {
                Text(
                    text = "[Interface]\nPrivateKey = ...\nAddress = 10.0.0.2/32\n\n[Peer]\nPublicKey = ...\nEndpoint = server:port",
                    style = MonoConfig,
                    color = SettingsPalette.TextTertiary,
                    lineHeight = 17.sp,
                    modifier = Modifier.matchParentSize(),
                )
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = MonoConfig,
                cursorBrush = SolidColor(SettingsPalette.RadioActive),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 120.dp, max = 240.dp),
            )
        }
        Spacer(Modifier.height(12.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(SettingsPalette.ButtonSubmit)
                .clickable(enabled = value.isNotBlank(), onClick = onSubmit)
                .padding(vertical = 13.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "Импортировать в туннели",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = SettingsPalette.IconGlyph,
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

    val activeProfile = profiles.firstOrNull { it.id == activeId }
    val endpointSelectable = activeProfile?.source == WarpRegistrar.AUTO_SOURCE
    val tunnelBusy = toggleState == ToggleState.ON ||
        toggleState == ToggleState.CONNECTING || toggleState == ToggleState.CHECKING

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SectionTitle(title = "Точка выхода (колокация)")
        if (!scan.running) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(enabled = !tunnelBusy, onClick = viewModel::startEndpointScan)
                    .alpha(if (tunnelBusy) 0.45f else 1f)
                    .padding(horizontal = 4.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    tint = SettingsPalette.SectionHeader,
                    modifier = Modifier.size(16.dp),
                )
                Text(
                    text = "Обновить пинг",
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = SettingsPalette.SectionHeader,
                )
            }
        }
    }
    Spacer(Modifier.height(12.dp))
    InfoCard(
        text = "WARP использует anycast, поэтому фактическая точка выхода зависит от маршрута " +
            "до выбранного IP-порта. DME-узел может жёстко фильтровать трафик в сторону Telegram " +
            "MTProto, поэтому при проблемах с Telegram рекомендуется выбирать альтернативную точку " +
            "колокации, если она доступна. Например, ARN-узел не имеет такой фильтрации, поэтому " +
            "Telegram-трафик через него проходит нормально.",
    )
    AnimatedVisibility(
        visible = !endpointSelectable,
        enter = fadeIn() + expandVertically(),
        exit = fadeOut() + shrinkVertically(),
    ) {
        Column {
            Spacer(Modifier.height(8.dp))
            InfoCard(text = "Доступно только для туннеля «Основной»: активен кастомный конфиг со своим сервером.")
        }
    }
    Spacer(Modifier.height(10.dp))

    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        WarpEndpoints.CANDIDATES.forEachIndexed { index, candidate ->
            val isSelected = selected == candidate.endpoint ||
                (selected == null && candidate.endpoint == WarpRegistrar.DEFAULT_ENDPOINT)
            val probe = scan.results[candidate.endpoint]
            val shape = groupShape(index, WarpEndpoints.CANDIDATES.size)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape)
                    .background(if (isSelected) SettingsPalette.ActiveCardBg else SettingsPalette.GroupCardBg)
                    .border(
                        width = 1.dp,
                        color = if (isSelected) SettingsPalette.RadioActive.copy(alpha = 0.3f) else Color.Transparent,
                        shape = shape,
                    )
                    .clickable(enabled = endpointSelectable) { viewModel.selectWarpEndpoint(candidate.endpoint) }
                    .padding(horizontal = 18.dp, vertical = 14.dp)
                    .alpha(if (endpointSelectable) 1f else 0.45f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                RadioDot(selected = isSelected)

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = candidate.endpoint,
                        fontSize = 16.sp,
                        fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal,
                        color = SettingsPalette.TextPrimary,
                        style = TabularNumbers,
                        lineHeight = 20.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = candidate.note,
                        fontSize = 14.sp,
                        color = SettingsPalette.TextSecondary,
                        lineHeight = 19.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                // Результат последнего скана: цветная точка и пинг; до проверки — ничего
                when {
                    probe != null && probe.reachable -> {
                        val tint = when {
                            probe.latencyMs < 100 -> SettingsPalette.StatusConnected
                            probe.latencyMs < 300 -> SettingsPalette.StatusSlow
                            else -> SettingsPalette.ChipErrorText
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Box(Modifier.size(7.dp).clip(CircleShape).background(tint))
                            Text(
                                text = buildString {
                                    append(probe.latencyMs)
                                    append(" ms")
                                    probe.colo?.let { append(" · ").append(it) }
                                },
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Medium,
                                color = tint,
                                style = TabularNumbers,
                                maxLines = 1,
                            )
                        }
                    }
                    probe != null -> Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Box(Modifier.size(7.dp).clip(CircleShape).background(SettingsPalette.ChipErrorText))
                        Text(
                            text = "нет ответа",
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Medium,
                            color = SettingsPalette.ChipErrorText,
                            maxLines = 1,
                        )
                    }
                    scan.running -> Box(
                        modifier = Modifier.padding(end = 4.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(14.dp),
                            strokeWidth = 2.dp,
                            color = SettingsPalette.SectionHeader,
                        )
                    }
                }
            }
        }
    }

    if (scan.running) {
        Spacer(Modifier.height(10.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(SettingsPalette.GroupCardBg)
                .border(1.dp, SettingsPalette.GroupCardBorder, RoundedCornerShape(12.dp))
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = "Скан: проверка ${scan.currentIndex}/${scan.totalCount}…",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = SettingsPalette.SectionHeader,
                style = TabularNumbers,
            )
            Text(
                text = "Отменить",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = SettingsPalette.TextSecondary,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = viewModel::cancelEndpointScan)
                    .padding(4.dp),
            )
        }
    }
}

private fun extractEndpoint(config: String): String {
    return Regex("Endpoint\\s*=\\s*([^\\s\\n]+)", RegexOption.IGNORE_CASE)
        .find(config)?.groupValues?.get(1)?.trim() ?: "Без эндпоинта"
}

@Composable
private fun DnsSection(viewModel: LarpViewModel) {
    val selected by viewModel.warpDns.collectAsState()
    val customRaw by viewModel.warpDnsCustom.collectAsState()
    val profiles by viewModel.profiles.collectAsState()
    val activeId by viewModel.activeProfileId.collectAsState()

    val activeProfile = profiles.firstOrNull { it.id == activeId }
    val dnsSelectable = activeProfile?.source == WarpRegistrar.AUTO_SOURCE

    SectionTitle(title = "DNS-резолвер")
    Spacer(Modifier.height(12.dp))
    InfoCard(
        text = "Smart DNS обходит ограничения региона только для сайтов из списка проекта. " +
            "Фильтрующий DNS блокирует рекламу и трекеры, но не меняет регион. " +
            "Каталог проверен ${WarpDns.CATALOG_REVIEWED_ON}; доступность может меняться. " +
            "Смена DNS перезапускает поднятый туннель.",
    )
    AnimatedVisibility(
        visible = !dnsSelectable,
        enter = fadeIn() + expandVertically(),
        exit = fadeOut() + shrinkVertically(),
    ) {
        Column {
            Spacer(Modifier.height(8.dp))
            InfoCard(text = "Доступно только для туннеля «Основной»: активен кастомный конфиг со своим DNS.")
        }
    }
    Spacer(Modifier.height(10.dp))

    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        val presets = WarpDns.PRESETS.filter { it.available || it.id == selected }
        if (presets.any { it.id == selected && !it.available }) {
            InfoCard(text = "Сохранён устаревший DNS. Выбери актуальный пресет ниже; автоматически настройки не заменяются.")
            Spacer(Modifier.height(10.dp))
        }
        val rowCount = presets.size + 2
        var rowIndex = 0

        DnsRow(
            title = "Нейтральный (Cloudflare + Google)",
            note = "Обычный DNS, без обхода регионов",
            servers = WarpDns.DEFAULT_SERVERS,
            selected = selected == null,
            enabled = dnsSelectable,
            index = rowIndex,
            count = rowCount,
            onClick = { viewModel.selectWarpDns(null) },
        )
        rowIndex++

        presets.forEach { preset ->
            DnsRow(
                title = preset.title,
                note = preset.note,
                servers = preset.servers,
                selected = selected == preset.id,
                enabled = dnsSelectable && preset.available,
                index = rowIndex,
                count = rowCount,
                onClick = { viewModel.selectWarpDns(preset.id) },
            )
            rowIndex++
        }

        DnsRow(
            title = "Свой список",
            note = "Свои IP, если у проекта они сменились",
            servers = null,
            selected = selected == WarpDns.CUSTOM_ID,
            enabled = dnsSelectable,
            index = rowIndex,
            count = rowCount,
            onClick = { viewModel.selectWarpDns(WarpDns.CUSTOM_ID) },
        )
    }

    // Поле ввода своего списка — только когда пресет выбран
    AnimatedVisibility(
        visible = selected == WarpDns.CUSTOM_ID && dnsSelectable,
        enter = fadeIn() + expandVertically(),
        exit = fadeOut() + shrinkVertically(),
    ) {
        var text by remember(selected) { mutableStateOf(customRaw) }
        Column(modifier = Modifier.fillMaxWidth()) {
            Spacer(Modifier.height(10.dp))
            Box(
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(SettingsPalette.InputBg)
                    .border(1.dp, SettingsPalette.InputBorder, RoundedCornerShape(10.dp))
                    .padding(12.dp),
            ) {
                if (text.isEmpty()) {
                    Text(
                        text = "83.220.169.155, 212.109.195.93",
                        style = MonoConfig,
                        color = SettingsPalette.TextTertiary,
                        modifier = Modifier.matchParentSize(),
                    )
                }
                BasicTextField(
                    value = text,
                    onValueChange = { text = it },
                    textStyle = MonoConfig,
                    cursorBrush = SolidColor(SettingsPalette.RadioActive),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            Spacer(Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(SettingsPalette.ButtonSubmit)
                    .clickable(enabled = WarpDns.parseServers(text) != null) {
                        viewModel.setWarpDnsCustom(text)
                    }
                    .padding(vertical = 13.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "Применить",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = SettingsPalette.IconGlyph,
                )
            }
        }
    }
}

@Composable
private fun DnsRow(
    title: String,
    note: String,
    servers: List<String>?,
    selected: Boolean,
    enabled: Boolean,
    index: Int,
    count: Int,
    onClick: () -> Unit,
) {
    val shape = groupShape(index, count)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(if (selected) SettingsPalette.ActiveCardBg else SettingsPalette.GroupCardBg)
            .border(
                width = 1.dp,
                color = if (selected) SettingsPalette.RadioActive.copy(alpha = 0.3f) else Color.Transparent,
                shape = shape,
            )
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 14.dp)
            .alpha(if (enabled) 1f else 0.45f),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        RadioDot(selected = selected)
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = SettingsPalette.TextPrimary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = note,
                fontSize = 14.sp,
                color = SettingsPalette.TextSecondary,
                lineHeight = 19.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            if (servers != null) {
                Spacer(Modifier.height(3.dp))
                Text(
                    text = servers.joinToString(", "),
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace,
                    color = SettingsPalette.TextTertiary,
                    lineHeight = 16.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

/** Пояснение в виде приглушённой плашки с иконкой (i) и серым текстом. */
@Composable
private fun InfoCard(text: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(SettingsPalette.InfoBg)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Icon(
            imageVector = Icons.Default.Info,
            contentDescription = null,
            tint = SettingsPalette.TextTertiary,
            modifier = Modifier
                .padding(top = 1.dp)
                .size(20.dp),
        )
        Text(
            text = text,
            fontSize = 13.sp,
            color = SettingsPalette.TextSecondary,
            lineHeight = 18.sp,
        )
    }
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
