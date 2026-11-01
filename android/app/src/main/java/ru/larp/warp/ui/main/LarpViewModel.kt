package ru.larp.warp.ui.main

import android.app.Application
import android.content.Intent
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.first
import ru.larp.warp.data.Profile
import ru.larp.warp.data.ProfileStore
import ru.larp.warp.data.Roles
import ru.larp.warp.data.WarpDns
import ru.larp.warp.data.WarpEndpoints
import ru.larp.warp.data.WarpRegistrar
import ru.larp.warp.tunnel.EndpointProbe
import ru.larp.warp.tunnel.LarpTunnelManager
import ru.larp.warp.tunnel.TunnelStatus
import ru.larp.warp.tunnel.TunnelCommandQueue

enum class ToggleState { OFF, CHECKING, CONNECTING, ON }

data class LarpStats(
    val role: String = "—",
    val downKb: Float = 0f,
    val upKb: Float = 0f,
    val endpoint: String = "—",
    val colo: String? = null,
)

sealed interface ImportStatus {
    data class Ok(val message: String) : ImportStatus
    data class Error(val message: String) : ImportStatus
}

/** Прогресс сканера эндпоинтов. */
data class ScanState(
    val running: Boolean = false,
    val currentIndex: Int = 0,
    val totalCount: Int = 0,
    val results: Map<String, EndpointProbe> = emptyMap(),
)

class LarpViewModel(app: Application) : AndroidViewModel(app) {

    private val profileStore = ProfileStore(app)
    private val tunnelManager = LarpTunnelManager.getInstance(app)
    private val tunnelCommands = TunnelCommandQueue(viewModelScope)

    val profiles: StateFlow<List<Profile>> = profileStore.profilesFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val activeProfileId: StateFlow<String?> = profileStore.activeIdFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    /** Выбранный в настройках эндпоинт WARP (null — дефолт engage:4500). */
    val warpEndpoint: StateFlow<String?> = profileStore.warpEndpointFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    /** Пресет DNS-резолвера (null — нейтральный Cloudflare+Google). */
    val warpDns: StateFlow<String?> = profileStore.warpDnsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    /** DNS-серверы, введённые вручную (действуют для пресета «custom»). */
    val warpDnsCustom: StateFlow<String> = profileStore.warpDnsCustomFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, "")

    private val _scanState = MutableStateFlow(ScanState())
    val scanState: StateFlow<ScanState> = _scanState.asStateFlow()

    private var pendingScan = false
    private var pendingConnect = false

    private val _importStatus = MutableStateFlow<ImportStatus?>(null)
    val importStatus: StateFlow<ImportStatus?> = _importStatus.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _currentRole = MutableStateFlow("—")

    /** Текущая попытка подключения (для тумблера и надписи «Подключение»). */
    private val _connectAttempt = MutableStateFlow(1)
    val connectAttempt: StateFlow<Int> = _connectAttempt.asStateFlow()

    /** Какой профиль сейчас поднят в VPN (для живого переключения). */
    private var runningProfileId: String? = null

    // Запрос системного разрешения VPN к UI (Activity)
    private val _vpnPermissionRequest = MutableSharedFlow<Intent>()
    val vpnPermissionRequest: SharedFlow<Intent> = _vpnPermissionRequest.asSharedFlow()

    init {
        viewModelScope.launch {
            profiles.collect { list ->
                if (list.isNotEmpty()) {
                    // Нормализуем старые некрасивые имена (сырые IP)
                    val sanitized = list.map { sanitizeProfileName(it) }
                    if (sanitized != list) {
                        profileStore.setProfiles(sanitized)
                    }
                    if (activeProfileId.value == null) {
                        profileStore.setActiveId(sanitized.first().id)
                    }
                }
            }
        }
        // Автогенерация WARP-профиля при первом запуске: регистрация в Cloudflare,
        // затем сборка конфига. При следующих запусках профиль уже есть — не генерим.
        viewModelScope.launch {
            val existing = profileStore.profilesFlow.first()
            if (existing.any { it.source == WarpRegistrar.AUTO_SOURCE }) return@launch
            WarpRegistrar.registerAndBuild()
                .onSuccess { text -> importConfig(text, WarpRegistrar.AUTO_SOURCE) }
                .onFailure { t ->
                    android.util.Log.w("LarpViewModel", "WARP auto-registration failed", t)
                    _importStatus.value = ImportStatus.Error(
                        "Автогенерация WARP не удалась: ${t.message}. Проверьте сеть, профиль создастся при следующем запуске.",
                    )
                }
        }
        // Singleton retains OUR live backend on Activity recreation. An arbitrary
        // system VPN is not evidence of ownership and must never be adopted.
        viewModelScope.launch {
            profiles.first { it.isNotEmpty() }
            if (tunnelManager.status.value is TunnelStatus.Up) {
                runningProfileId = getActiveProfile()?.id
            }
        }
        // При смене статуса туннеля генерируем новую случайную роль маскировки
        viewModelScope.launch {
            tunnelManager.status.collect { status ->
                when (status) {
                    is TunnelStatus.Preparing -> {
                        _currentRole.value = Roles.random()
                        _connectAttempt.value = 1
                    }
                    is TunnelStatus.Connecting -> {
                        _currentRole.value = Roles.random()
                        _connectAttempt.value = status.attempt
                    }
                    is TunnelStatus.Up -> {
                        _connectAttempt.value = 1
                        if (_currentRole.value == "—") {
                            _currentRole.value = Roles.random()
                        }
                    }
                    is TunnelStatus.Failed -> {
                        _currentRole.value = "—"
                        _connectAttempt.value = 1
                        runningProfileId = null
                        // Причины вроде срабатывания вотчдога показываем пользователю
                        _errorMessage.value = status.error
                    }
                    is TunnelStatus.Down -> {
                        _currentRole.value = "—"
                        _connectAttempt.value = 1
                        runningProfileId = null
                    }
                }
            }
        }
    }

    val toggleState: StateFlow<ToggleState> = combine(
        tunnelManager.status,
        _errorMessage,
    ) { status, _ ->
        when (status) {
            is TunnelStatus.Down, is TunnelStatus.Failed -> ToggleState.OFF
            is TunnelStatus.Preparing -> ToggleState.CHECKING
            is TunnelStatus.Connecting -> ToggleState.CONNECTING
            is TunnelStatus.Up -> ToggleState.ON
        }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, ToggleState.OFF)

    // Статистика из нативного ядра AmneziaWG, без демонстрационных показателей.
    val stats: StateFlow<LarpStats> = combine(
        tunnelManager.stats,
        tunnelManager.status,
        _currentRole,
    ) { realStats, status, currentRole ->
        when (status) {
            is TunnelStatus.Up -> {
                LarpStats(
                    role = currentRole,
                    downKb = realStats.rxBytes / 1024f,
                    upKb = realStats.txBytes / 1024f,
                    endpoint = if (realStats.endpoint.isNotEmpty()) realStats.endpoint else status.endpoint,
                    colo = realStats.colo,
                )
            }
            is TunnelStatus.Connecting, is TunnelStatus.Preparing -> {
                LarpStats(
                    role = currentRole,
                    downKb = 0f,
                    upKb = 0f,
                    endpoint = "Ожидание handshake…",
                )
            }
            else -> LarpStats(
                role = "—",
                downKb = 0f,
                upKb = 0f,
                endpoint = "—",
            )
        }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, LarpStats())

    /**
     * Пользователь нажал тумблер на главном экране.
     */
    fun onToggle() {
        android.util.Log.i("LarpViewModel", "onToggle called, current status=${tunnelManager.status.value}, active=${getActiveProfile()?.name}")
        _errorMessage.value = null

        if (_scanState.value.running) {
            _errorMessage.value = "Идёт скан эндпоинтов. Подожди или отмени его в настройках."
            return
        }

        val currentStatus = tunnelManager.status.value

        if (pendingConnect || tunnelCommands.isBusy() || currentStatus is TunnelStatus.Up || currentStatus is TunnelStatus.Connecting || currentStatus is TunnelStatus.Preparing) {
            pendingConnect = false
            viewModelScope.launch {
                tunnelCommands.run { tunnelManager.stop() }
            }
            return
        }

        // Поиск активного профиля
        val activeProfile = getActiveProfile()
        if (activeProfile == null) {
            _errorMessage.value = "Нет активного профиля. Импортируйте .conf в настройках (кнопка ≡)."
            return
        }

        // Проверка разрешения VpnService
        val permissionIntent = tunnelManager.checkVpnPermission()
        if (permissionIntent != null) {
            pendingConnect = true
            viewModelScope.launch {
                _vpnPermissionRequest.emit(permissionIntent)
            }
            return
        }

        // Разрешение уже есть — поднимаем туннель
        startActiveTunnel(activeProfile)
    }

    /**
     * Результат системного диалога VpnService.prepare.
     * Если ждали разрешения ради сканера — запускаем скан вместо туннеля.
     */
    fun onVpnPermissionResult(granted: Boolean) {
        val scanWasPending = pendingScan
        val connectWasPending = pendingConnect
        pendingScan = false
        pendingConnect = false
        if (!scanWasPending && !connectWasPending) return
        if (!granted) {
            _errorMessage.value = "Разрешение на VPN отклонено пользователем."
            return
        }
        if (scanWasPending) {
            val autoProfile = profiles.value.firstOrNull { it.source == WarpRegistrar.AUTO_SOURCE }
            if (autoProfile != null) {
                viewModelScope.launch { tunnelCommands.run { runEndpointScan(autoProfile.text) } }
            }
            return
        }
        val activeProfile = getActiveProfile()
        if (activeProfile != null) {
            startActiveTunnel(activeProfile)
        }
    }

    fun selectWarpEndpoint(endpoint: String?) {
        applyWarpSettings(endpoint = endpoint)
    }

    /** Список DNS-серверов для подмены по id пресета (null — нейтральный дефолт). */
    fun warpDnsServers(
        id: String? = warpDns.value,
        custom: String = warpDnsCustom.value,
    ): List<String> = when (id) {
        null -> WarpDns.DEFAULT_SERVERS
        WarpDns.CUSTOM_ID -> WarpDns.parseServers(custom) ?: WarpDns.DEFAULT_SERVERS
        else -> WarpDns.PRESETS.firstOrNull { it.id == id }?.servers ?: WarpDns.DEFAULT_SERVERS
    }

    fun selectWarpDns(id: String?) {
        applyWarpSettings(dnsId = id)
    }

    fun setWarpDnsCustom(raw: String) {
        // Ручной ввод применяется только для пресета custom; иначе он просто сохраняется.
        applyWarpSettings(dnsCustom = raw, restart = warpDns.value == WarpDns.CUSTOM_ID)
    }

    /**
     * Сохраняет настройки WARP-эндпоинта/DNS и применяет их к живому туннелю.
     *
     * Значения передаются явно: DataStore обновляется асинхронно, и чтение
     * StateFlow сразу после записи вернуло бы предыдущую настройку — туннель
     * поднимался бы со старым эндпоинтом (или старым DNS).
     */
    private fun applyWarpSettings(
        endpoint: String? = warpEndpoint.value,
        dnsId: String? = warpDns.value,
        dnsCustom: String = warpDnsCustom.value,
        restart: Boolean = true,
    ) {
        // Настройки применяются только к WARP-профилю; кастомные конфиги не трогаем.
        val active = profiles.value.firstOrNull { it.id == activeProfileId.value }
        if (active != null && active.source != WarpRegistrar.AUTO_SOURCE) return

        val endpointChanged = endpoint != warpEndpoint.value
        val dnsChanged = dnsId != warpDns.value
        val customChanged = dnsCustom != warpDnsCustom.value
        if (!endpointChanged && !dnsChanged && !customChanged) return

        viewModelScope.launch {
            if (endpointChanged) profileStore.setWarpEndpoint(endpoint)
            if (dnsChanged) profileStore.setWarpDns(dnsId)
            if (customChanged) profileStore.setWarpDnsCustom(dnsCustom)

            val target = active ?: return@launch
            if (!restart || _scanState.value.running) return@launch
            if (tunnelManager.status.value !is TunnelStatus.Up) return@launch
            // Поднят другой профиль — переключение выполнит setActiveProfile.
            if (runningProfileId != null && runningProfileId != target.id) return@launch
            startActiveTunnel(target, endpoint, dnsId, dnsCustom)
        }
    }

    fun startEndpointScan() {
        if (_scanState.value.running) return
        val status = tunnelManager.status.value
        if (status is TunnelStatus.Up || status is TunnelStatus.Connecting || status is TunnelStatus.Preparing) {
            // Проба рушит состояние бэкенда при поднятом туннеле. Кнопка скана
            // при поднятом туннеле и так недоступна — это защита от гонки,
            // молча выходим. Failed — не занят: скан разрешён.
            return
        }
        val autoProfile = profiles.value.firstOrNull { it.source == WarpRegistrar.AUTO_SOURCE }
        if (autoProfile == null) {
            _importStatus.value = ImportStatus.Error(
                "Нет профиля «Основной». Включи сеть и перезапусти приложение, чтобы он сгенерировался.",
            )
            return
        }
        val permissionIntent = tunnelManager.checkVpnPermission()
        if (permissionIntent != null) {
            pendingScan = true
            viewModelScope.launch {
                _vpnPermissionRequest.emit(permissionIntent)
            }
            return
        }
        viewModelScope.launch {
            tunnelCommands.run { runEndpointScan(autoProfile.text) }
        }
    }

    fun cancelEndpointScan() {
        pendingScan = false
        viewModelScope.launch { tunnelCommands.run { tunnelManager.stop() } }
    }

    private suspend fun runEndpointScan(profileText: String) {
        val status = tunnelManager.status.value
        if (status is TunnelStatus.Up || status is TunnelStatus.Connecting || status is TunnelStatus.Preparing) {
            _importStatus.value = ImportStatus.Error("Скан отменён: туннель был поднят.")
            return
        }
        val candidates = WarpEndpoints.CANDIDATES
        _scanState.value = ScanState(running = true, currentIndex = 0, totalCount = candidates.size)
        try {
            candidates.forEachIndexed { index, candidate ->
                if (!_scanState.value.running) return
                _scanState.value = _scanState.value.copy(currentIndex = index + 1)
                val probe = tunnelManager.probeEndpoint(profileText, candidate.endpoint)
                _scanState.value = _scanState.value.copy(
                    results = _scanState.value.results + (candidate.endpoint to probe),
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            _importStatus.value = ImportStatus.Error("Скан прерван: ${e.localizedMessage ?: "ошибка VPN-службы"}")
        } finally {
            _scanState.value = _scanState.value.copy(running = false)
        }
    }

    // --- Импорт и управление профилями ---

    fun importConfig(text: String?, source: String): Boolean {
        val trimmed = text?.trim().orEmpty()
        if (trimmed.isEmpty()) {
            _importStatus.value = ImportStatus.Error("Пустой конфиг, нечего импортировать.")
            return false
        }
        if (!looksLikeConfig(trimmed)) {
            _importStatus.value = ImportStatus.Error(
                "Не похоже на конфиг WireGuard/AmneziaWG (нет [Interface]/[Peer])."
            )
            return false
        }
        val profile = Profile(
            id = "p" + System.currentTimeMillis(),
            name = extractProfileName(trimmed, source),
            source = source,
            text = trimmed,
        )
        viewModelScope.launch {
            val updated = profiles.value + profile
            profileStore.setProfiles(updated)
            profileStore.setActiveId(profile.id)
            _errorMessage.value = null
        }
        return true
    }

    fun renameProfile(id: String, rawName: String) {
        val name = rawName.trim().take(32)
        if (name.isEmpty()) return
        viewModelScope.launch {
            val updated = profiles.value.map { if (it.id == id) it.copy(name = name) else it }
            profileStore.setProfiles(updated)
        }
    }

    fun removeProfile(id: String) {
        viewModelScope.launch {
            // Автосгенерированный WARP-профиль удалить нельзя: он пересоздастся
            // при следующем запуске и нужен для сканера эндпоинтов.
            val target = profiles.value.firstOrNull { it.id == id } ?: return@launch
            if (target.source == WarpRegistrar.AUTO_SOURCE) return@launch
            val updated = profiles.value.filterNot { it.id == id }
            profileStore.setProfiles(updated)
            if (activeProfileId.value == id) {
                profileStore.setActiveId(updated.firstOrNull()?.id)
            }
        }
    }

    fun setActiveProfile(id: String?) {
        viewModelScope.launch {
            profileStore.setActiveId(id)
            _errorMessage.value = null

            // Живое переключение: если туннель поднят — гасим и поднимаем
            // сразу с новым профилем. Во время соединения не трогаем,
            // чтобы не пересекаться с идущим запуском.
            val status = tunnelManager.status.value
            if (id == null || id == runningProfileId || status !is TunnelStatus.Up) return@launch
            if (_scanState.value.running) {
                _importStatus.value = ImportStatus.Error(
                    "Идёт скан эндпоинтов, новый туннель включится после его завершения."
                )
                return@launch
            }
            val target = profiles.value.firstOrNull { it.id == id } ?: return@launch
            startActiveTunnel(target)
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }

    private fun getActiveProfile(): Profile? {
        val list = profiles.value
        val activeId = activeProfileId.value
        return list.firstOrNull { it.id == activeId } ?: list.firstOrNull()
    }

    /**
     * Текст конфига для запуска WARP-профиля: подмена эндпоинта и DNS-резолвера
     * выбранными в настройках. DNS управляется настройками всегда (даже с
     * нейтральным дефолтом) — это заодно лечит старые профили с мёртвыми
     * xbox-dns внутри. Кастомные конфиги возвращаем как есть.
     */
    private fun buildStartText(profile: Profile, endpoint: String?, dnsServers: List<String>): String {
        if (profile.source != WarpRegistrar.AUTO_SOURCE) return profile.text
        val withEndpoint = WarpEndpoints.applyEndpoint(profile.text, endpoint ?: WarpRegistrar.DEFAULT_ENDPOINT)
        return WarpDns.applyDns(withEndpoint, dnsServers)
    }

    private fun startActiveTunnel(
        profile: Profile,
        endpoint: String? = warpEndpoint.value,
        dnsId: String? = warpDns.value,
        dnsCustom: String = warpDnsCustom.value,
    ) {
        viewModelScope.launch {
            tunnelCommands.run {
                // Подмена Endpoint/DNS и fallback разрешены только авто-WARP.
                val isAuto = profile.source == WarpRegistrar.AUTO_SOURCE
                if (isAuto) {
                    val text = buildStartText(profile, endpoint, warpDnsServers(dnsId, dnsCustom))
                    tunnelManager.startWithAutoFallback(
                        text,
                        WarpEndpoints.CANDIDATES.map { it.endpoint },
                    ).onSuccess { winner ->
                        runningProfileId = profile.id
                        // Победитель fallback запоминается молча: это не выбор
                        // пользователя, повторное переподключение не нужно.
                        if (winner != endpoint) profileStore.setWarpEndpoint(winner)
                    }.onFailure { t ->
                        _errorMessage.value = t.localizedMessage ?: "Не удалось поднять VPN-туннель"
                    }
                    return@run
                }
                // Manager extracts the host through the WG parser (including IPv6).
                val result = tunnelManager.start(profile.text)
                if (result.isFailure) {
                    _errorMessage.value = result.exceptionOrNull()?.localizedMessage
                        ?: "Не удалось поднять VPN-туннель"
                } else {
                    runningProfileId = profile.id
                }
            }
        }
    }

    private fun looksLikeConfig(text: String): Boolean =
        REGEX_INTERFACE.containsMatchIn(text) && REGEX_PEER.containsMatchIn(text)

    private fun sanitizeProfileName(profile: Profile): Profile {
        if (profile.name == "LARP Warp" && profile.source == WarpRegistrar.AUTO_SOURCE) {
            return profile.copy(name = "Основной")
        }
        if (profile.name.contains("/32") || profile.name.contains("::")) {
            val betterName = extractProfileName(profile.text, profile.source)
            return profile.copy(name = betterName)
        }
        return profile
    }

    private fun extractProfileName(text: String, source: String): String {
        val byComment = REGEX_NAME.find(text)?.groupValues?.get(1)?.trim()
        if (!byComment.isNullOrEmpty()) return byComment.take(32)

        val cleanSource = source.removePrefix("файл: ").trim()
        if (cleanSource.isNotEmpty() && cleanSource != "вставлен вручную" && cleanSource != "буфер обмена" && cleanSource != "файл") {
            return cleanSource.removeSuffix(".conf").take(32)
        }

        val ep = Regex("Endpoint\\s*=\\s*([^\\s\\n:]+)", RegexOption.IGNORE_CASE).find(text)?.groupValues?.get(1)?.trim()
        if (!ep.isNullOrEmpty()) {
            return ep.take(32)
        }

        return "Профиль ${profiles.value.size + 1}"
    }

    private companion object {
        val REGEX_INTERFACE = Regex("\\[Interface\\]", RegexOption.IGNORE_CASE)
        val REGEX_PEER = Regex("\\[Peer\\]", RegexOption.IGNORE_CASE)
        val REGEX_NAME = Regex("#\\s*Name\\s*[:=]\\s*(.+)", RegexOption.IGNORE_CASE)
    }
}
