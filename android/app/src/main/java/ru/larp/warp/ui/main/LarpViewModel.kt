package ru.larp.warp.ui.main

import android.app.Application
import android.content.Intent
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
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
import kotlinx.coroutines.flow.first
import ru.larp.warp.data.Profile
import ru.larp.warp.data.ProfileStore
import ru.larp.warp.data.Roles
import ru.larp.warp.data.WarpDns
import ru.larp.warp.data.WarpEndpoints
import ru.larp.warp.data.WarpRegistrar
import ru.larp.warp.tunnel.EndpointProbe
import ru.larp.warp.tunnel.LarpTunnelManager
import ru.larp.warp.tunnel.MasqueManager
import ru.larp.warp.tunnel.RealStats
import ru.larp.warp.tunnel.TunnelStatus

enum class ToggleState { OFF, CHECKING, CONNECTING, ON }

data class MaskMode(
    val name: String,
    val description: String,
    val roles: List<String>,
)

data class LarpStats(
    val role: String = "—",
    val believabilityPct: Int = 0,
    val downKb: Float = 0f,
    val upKb: Float = 0f,
    val endpoint: String = "—",
    val colo: String? = null,
)

sealed interface ImportStatus {
    data class Ok(val message: String) : ImportStatus
    data class Error(val message: String) : ImportStatus
}

sealed interface UserNotice {
    data class Error(val text: String) : UserNotice
    data class Info(val text: String) : UserNotice
}

/** Прогресс сканера эндпоинтов. */
data class ScanState(
    val running: Boolean = false,
    val currentIndex: Int = 0,
    val totalCount: Int = 0,
    val results: Map<String, EndpointProbe> = emptyMap(),
)

class LarpViewModel(app: Application) : AndroidViewModel(app) {

    val modes: List<MaskMode> = buildModes()

    private val profileStore = ProfileStore(app)
    private val tunnelManager = LarpTunnelManager.getInstance(app)
    private val masqueManager = MasqueManager(app)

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

    /** JSON конфига MASQUE-устройства (null — не зарегистрировано). */
    val masqueConfig: StateFlow<String?> = profileStore.masqueConfigFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    /** true — основной туннель через MASQUE, false — AmneziaWG. */
    val masqueProtocol: StateFlow<Boolean> = profileStore.masqueProtocolFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    /** Подменный SNI / endpoint / TCP-fallback для MASQUE (обход DPI). */
    val masqueSni: StateFlow<String?> = profileStore.masqueSniFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)
    val masqueEndpoint: StateFlow<String?> = profileStore.masqueEndpointFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)
    val masqueHttp2: StateFlow<Boolean> = profileStore.masqueHttp2Flow
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    private val _scanState = MutableStateFlow(ScanState())
    val scanState: StateFlow<ScanState> = _scanState.asStateFlow()

    private var pendingScan = false
    private var pendingMasqueStart = false

    private val _modeIndex = MutableStateFlow(0)
    val modeIndex: StateFlow<Int> = _modeIndex.asStateFlow()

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
        // MASQUE временно выключен из-за конфликта двух Go-рантаймов в одном
        // процессе (AWG + gomobile): сбрасываем протокол, чтобы рантайм
        // libgojni.so никогда не загружался и AWG оставался стабильным
        viewModelScope.launch { profileStore.setMasqueProtocol(false) }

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
                        "Автогенерация WARP не удалась: ${t.message}. Проверьте сеть — профиль создастся при следующем запуске.",
                    )
                }
        }
        // Подхват выжившего туннеля: после убийства процесса приложения
        // VpnService на уровне системы может остаться поднятым — показываем
        // «Подключено» и тихо возвращаем туннель под управление процесса.
        // Менеджер — синглтон процесса: если процесс пережил свайп, туннель
        // и так жив под управлением прежнего инстанса — счётчики не сбрасываем
        viewModelScope.launch {
            profiles.first { it.isNotEmpty() }
            if (tunnelManager.status.value is TunnelStatus.Up) {
                runningProfileId = getActiveProfile()?.id
            } else {
                adoptOrphanedTunnel()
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
        // Роли маскировки для MASQUE-туннеля (статусы у него свои)
        viewModelScope.launch {
            masqueManager.status.collect { status ->
                when (status) {
                    is TunnelStatus.Preparing, is TunnelStatus.Connecting -> {
                        _currentRole.value = Roles.random()
                    }
                    is TunnelStatus.Up -> {
                        if (_currentRole.value == "—") {
                            _currentRole.value = Roles.random()
                        }
                    }
                    is TunnelStatus.Failed, is TunnelStatus.Down -> {
                        _currentRole.value = "—"
                    }
                }
            }
        }
    }

    val toggleState: StateFlow<ToggleState> = combine(
        tunnelManager.status,
        masqueManager.status,
        _errorMessage,
        masqueProtocol,
    ) { wgStatus, masqueStatus, error, masqueOn ->
        when {
            error != null -> ToggleState.OFF
            else -> {
                val status = if (masqueOn) masqueStatus else wgStatus
                when (status) {
                    is TunnelStatus.Down -> ToggleState.OFF
                    is TunnelStatus.Preparing -> ToggleState.CHECKING
                    is TunnelStatus.Connecting -> ToggleState.CONNECTING
                    is TunnelStatus.Up -> ToggleState.ON
                    is TunnelStatus.Failed -> ToggleState.OFF
                    else -> ToggleState.OFF
                }
            }
        }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, ToggleState.OFF)

    // Показатели туннеля: для MASQUE — свои (коло из trace, трафик не меряем),
    // для AmneziaWG — честная статистика из нативного ядра
    val stats: StateFlow<LarpStats> = combine(
        tunnelManager.stats,
        tunnelManager.status,
        _currentRole,
        masqueManager.status,
        masqueManager.colo,
    ) { realStats, status, currentRole, masqueStatus, masqueColo ->
        val masqueUp = masqueStatus is TunnelStatus.Up
        if (masqueUp) {
            LarpStats(
                role = currentRole,
                believabilityPct = 100,
                downKb = 0f,
                upKb = 0f,
                endpoint = MasqueManager.ENDPOINT_LABEL,
                colo = masqueColo,
            )
        } else when (status) {
            is TunnelStatus.Up -> {
                // Честный расчёт правдоподобности/статуса:
                // 100% если хендшейк свежий (менее 135 сек назад), иначе статус падает
                val nowSec = System.currentTimeMillis() / 1000L
                val diff = if (realStats.lastHandshakeSec > 0) nowSec - realStats.lastHandshakeSec else 999L
                val believability = when {
                    diff < 135L -> 100
                    diff < 200L -> 70
                    else -> 35
                }
                LarpStats(
                    role = currentRole,
                    believabilityPct = believability,
                    downKb = realStats.rxBytes / 1024f,
                    upKb = realStats.txBytes / 1024f,
                    endpoint = if (realStats.endpoint.isNotEmpty()) realStats.endpoint else status.endpoint,
                    colo = realStats.colo,
                )
            }
            is TunnelStatus.Connecting, is TunnelStatus.Preparing -> {
                LarpStats(
                    role = currentRole,
                    believabilityPct = 0,
                    downKb = 0f,
                    upKb = 0f,
                    endpoint = "Ожидание handshake…",
                )
            }
            else -> LarpStats(
                role = "—",
                believabilityPct = 0,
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
            _errorMessage.value = "Идёт скан эндпоинтов — подожди или отмени его в настройках."
            return
        }

        // --- MASQUE-режим: свой старт/стоп, минуя AWG-бэкенд ---
        if (masqueProtocol.value) {
            val masqueStatus = masqueManager.status.value
            if (masqueStatus !is TunnelStatus.Down) {
                masqueManager.stop()
                return
            }
            val configJson = masqueConfig.value
            if (configJson.isNullOrEmpty()) {
                _errorMessage.value = "MASQUE не зарегистрирован — зарегистрируй устройство в настройках туннелей."
                return
            }
            val permissionIntent = masqueManager.checkVpnPermission()
            if (permissionIntent != null) {
                pendingMasqueStart = true
                viewModelScope.launch { _vpnPermissionRequest.emit(permissionIntent) }
                return
            }
            startMasque(configJson)
            return
        }

        val currentStatus = tunnelManager.status.value

        if (currentStatus is TunnelStatus.Up || currentStatus is TunnelStatus.Connecting || currentStatus is TunnelStatus.Preparing) {
            viewModelScope.launch {
                tunnelManager.stop()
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
        val masqueWasPending = pendingMasqueStart
        pendingScan = false
        pendingMasqueStart = false
        if (!granted) {
            _errorMessage.value = "Разрешение на VPN отклонено пользователем."
            return
        }
        if (masqueWasPending) {
            val configJson = masqueConfig.value
            if (!configJson.isNullOrEmpty()) {
                startMasque(configJson)
            }
            return
        }
        if (scanWasPending) {
            val autoProfile = profiles.value.firstOrNull { it.source == WarpRegistrar.AUTO_SOURCE }
            if (autoProfile != null) {
                viewModelScope.launch { runEndpointScan(autoProfile.text) }
            }
            return
        }
        val activeProfile = getActiveProfile()
        if (activeProfile != null) {
            startActiveTunnel(activeProfile)
        }
    }

    fun selectWarpEndpoint(endpoint: String?) {
        // Эндпоинт применяется только к WARP-профилю; кастомные конфиги не трогаем.
        val active = profiles.value.firstOrNull { it.id == activeProfileId.value }
        if (active != null && active.source != WarpRegistrar.AUTO_SOURCE) return
        viewModelScope.launch {
            profileStore.setWarpEndpoint(endpoint)
        }
    }

    /** Список DNS-серверов для подмены по id пресета (null — нейтральный дефолт). */
    fun warpDnsServers(id: String?): List<String> = when (id) {
        null -> WarpDns.DEFAULT_SERVERS
        WarpDns.CUSTOM_ID -> WarpDns.parseServers(warpDnsCustom.value) ?: WarpDns.DEFAULT_SERVERS
        else -> WarpDns.PRESETS.firstOrNull { it.id == id }?.servers ?: WarpDns.DEFAULT_SERVERS
    }

    fun selectWarpDns(id: String?) {
        val active = profiles.value.firstOrNull { it.id == activeProfileId.value } ?: return
        if (active.source != WarpRegistrar.AUTO_SOURCE) return
        viewModelScope.launch {
            profileStore.setWarpDns(id)
            applyDnsLive(active)
        }
    }

    fun setWarpDnsCustom(raw: String) {
        viewModelScope.launch {
            profileStore.setWarpDnsCustom(raw)
            val active = profiles.value.firstOrNull { it.id == activeProfileId.value } ?: return@launch
            if (active.source == WarpRegistrar.AUTO_SOURCE && warpDns.value == WarpDns.CUSTOM_ID) {
                applyDnsLive(active)
            }
        }
    }

    /** Живое применение смены DNS: поднятый WARP-туннель гасим и поднимаем заново. */
    private suspend fun applyDnsLive(profile: Profile) {
        val status = tunnelManager.status.value
        if (status !is TunnelStatus.Up) return
        if (_scanState.value.running) return
        tunnelManager.stop()
        startActiveTunnel(profile)
    }

    /** Переключение протокола основного туннеля (AmneziaWG <-> MASQUE). */
    fun setMasqueProtocol(enabled: Boolean) {
        viewModelScope.launch {
            // Гасим туннель другого протокола, чтобы не осталось двух VPN
            if (enabled && tunnelManager.status.value !is TunnelStatus.Down) {
                tunnelManager.stop()
            }
            if (!enabled && masqueManager.status.value !is TunnelStatus.Down) {
                masqueManager.stop()
            }
            profileStore.setMasqueProtocol(enabled)
        }
    }

    fun setMasqueSni(value: String) {
        viewModelScope.launch { profileStore.setMasqueSni(value) }
    }

    fun setMasqueEndpoint(value: String) {
        viewModelScope.launch { profileStore.setMasqueEndpoint(value) }
    }

    fun setMasqueHttp2(enabled: Boolean) {
        viewModelScope.launch { profileStore.setMasqueHttp2(enabled) }
    }

    /** Разовая регистрация MASQUE-устройства в WARP (идёт в Cloudflare API). */
    fun registerMasque(deviceModel: String) {
        viewModelScope.launch(Dispatchers.IO) {
            runCatching {
                ru.larp.warp.masque.masque.Masque.register(deviceModel, "LARP")
            }.onSuccess { json ->
                profileStore.setMasqueConfig(json)
                _importStatus.value = ImportStatus.Ok("MASQUE-устройство зарегистрировано.")
            }.onFailure { t ->
                _importStatus.value = ImportStatus.Error(
                    "Регистрация MASQUE не удалась: ${t.message}. Проверь сеть — Cloudflare может ограничивать частые регистрации.",
                )
            }
        }
    }

    private fun startMasque(configJson: String) {
        viewModelScope.launch {
            val sni = masqueSni.value.orEmpty()
            val useHttp2 = masqueHttp2.value

            // Подменяем endpoint в конфиге, если пользователь задал свой:
            // для H3 это endpoint_v4, для H2 — endpoint_h2_v4
            var json = configJson
            val endpointOverride = masqueEndpoint.value?.trim().orEmpty()
            if (endpointOverride.isNotEmpty()) {
                runCatching {
                    val obj = org.json.JSONObject(json)
                    if (useHttp2) obj.put("endpoint_h2_v4", endpointOverride) else obj.put("endpoint_v4", endpointOverride)
                    json = obj.toString()
                }
            }

            masqueManager.start(json, sni, useHttp2).onFailure { t ->
                _errorMessage.value = t.localizedMessage ?: "Не удалось поднять MASQUE-туннель"
            }
        }
    }

    fun startEndpointScan() {
        if (_scanState.value.running) return
        if (masqueProtocol.value) {
            _importStatus.value = ImportStatus.Error("Скан эндпоинтов работает только с протоколом AmneziaWG.")
            return
        }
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
                "Нет профиля «Основной» — включи сеть и перезапусти приложение, чтобы он сгенерировался.",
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
            runEndpointScan(autoProfile.text)
        }
    }

    fun cancelEndpointScan() {
        _scanState.value = _scanState.value.copy(running = false)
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
        } finally {
            _scanState.value = _scanState.value.copy(running = false)
        }
    }

    fun selectMode(index: Int) {
        _modeIndex.value = index.coerceIn(modes.indices)
    }

    // --- Импорт и управление профилями ---

    fun importConfig(text: String?, source: String): Boolean {
        val trimmed = text?.trim().orEmpty()
        if (trimmed.isEmpty()) {
            _importStatus.value = ImportStatus.Error("Пустой конфиг — нечего импортировать.")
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

            // MASQUE не зависит от профилей: просто сохраняем выбор
            if (masqueProtocol.value) return@launch

            // Живое переключение: если туннель поднят — гасим и поднимаем
            // сразу с новым профилем. Во время соединения не трогаем,
            // чтобы не пересекаться с идущим запуском.
            val status = tunnelManager.status.value
            if (id == null || id == runningProfileId || status !is TunnelStatus.Up) return@launch
            if (_scanState.value.running) {
                _importStatus.value = ImportStatus.Error(
                    "Идёт скан эндпоинтов — новый туннель включится после его завершения."
                )
                return@launch
            }
            val target = profiles.value.firstOrNull { it.id == id } ?: return@launch
            tunnelManager.stop()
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
     * Подхват выжившего туннеля: VpnService на уровне системы может остаться
     * поднятым после смерти процесса приложения. Без подхвата UI показывает
     * «Отключено», хотя трафик реально идёт через VPN.
     */
    private fun adoptOrphanedTunnel() {
        if (tunnelManager.status.value !is TunnelStatus.Down) return
        if (masqueProtocol.value) return
        if (!tunnelManager.isSystemVpnActive()) return
        val active = getActiveProfile() ?: return
        val isAuto = active.source == WarpRegistrar.AUTO_SOURCE
        val text = buildStartText(active)
        val label = WarpEndpoints.extractEndpoint(text) ?: "—"
        // Ползунок «Подключено» сразу: на уровне системы VPN и правда поднят
        tunnelManager.showAdopted(label)
        viewModelScope.launch {
            val expectedExitHost = if (isAuto) {
                null
            } else {
                Regex("Endpoint\\s*=\\s*([^\\s\\n:]+)", RegexOption.IGNORE_CASE)
                    .find(text)?.groupValues?.get(1)?.trim()
            }
            tunnelManager.adopt(text, expectedExitHost)
                .onSuccess { runningProfileId = active.id }
                .onFailure {
                    _errorMessage.value =
                        "Туннель пережил закрытие приложения, но подхватить его не удалось — включи VPN заново."
                }
        }
    }

    /**
     * Текст конфига для запуска WARP-профиля: подмена эндпоинта и DNS-резолвера
     * выбранными в настройках. DNS управляется настройками всегда (даже с
     * нейтральным дефолтом) — это заодно лечит старые профили с мёртвыми
     * xbox-dns внутри. Кастомные конфиги возвращаем как есть.
     */
    private fun buildStartText(profile: Profile): String {
        if (profile.source != WarpRegistrar.AUTO_SOURCE) return profile.text
        var text = profile.text
        warpEndpoint.value?.let { text = WarpEndpoints.applyEndpoint(text, it) }
        text = WarpDns.applyDns(text, warpDnsServers(warpDns.value))
        return text
    }

    private fun startActiveTunnel(profile: Profile) {
        viewModelScope.launch {
            // Выбранный в настройках эндпоинт действует только на автосгенерированный
            // WARP-профиль: чужие конфиги трогать нельзя.
            val isAuto = profile.source == WarpRegistrar.AUTO_SOURCE
            if (isAuto) {
                // WARP: сначала сохранённый эндпоинт, при неудаче — автофоллбэк
                // до первого живого; выигрышный запоминаем как выбранную точку.
                val override = warpEndpoint.value
                val text = buildStartText(profile)
                tunnelManager.startWithAutoFallback(
                    text,
                    WarpEndpoints.CANDIDATES.map { it.endpoint },
                ).onSuccess { winner ->
                    runningProfileId = profile.id
                    if (winner != override) {
                        selectWarpEndpoint(winner)
                    }
                }.onFailure { t ->
                    if (t.message != "Подключение отменено") {
                        _errorMessage.value = t.localizedMessage ?: "Не удалось поднять VPN-туннель"
                    }
                }
                return@launch
            }
            // Для кастомных конфигов сверяем exit-IP trace с сервером из Endpoint,
            // чтобы не показывать колокацию, если трафик утекает мимо туннеля.
            val expectedExitHost = Regex("Endpoint\\s*=\\s*([^\\s\\n:]+)", RegexOption.IGNORE_CASE)
                .find(profile.text)?.groupValues?.get(1)?.trim()
            val result = tunnelManager.start(profile.text, expectedExitHost)
            if (result.isFailure) {
                _errorMessage.value = result.exceptionOrNull()?.localizedMessage
                    ?: "Не удалось поднять VPN-туннель"
            } else {
                runningProfileId = profile.id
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

    private fun buildModes(): List<MaskMode> {
        val boring = MaskMode(
            name = "Скучный",
            description = "Обычный пользователь. Никто не смотрит.",
            roles = listOf(
                "Подписчик дзен.ру",
                "Покупатель на Авито",
                "Пользователь мессенджера скаМ",
                "Участник движухи",
            ),
        )
        val cotton = MaskMode(
            name = "Ватный",
            description = "Рутуб, федеральное ТВ и полное доверие источникам.",
            roles = listOf(
                "Ватный Рутубер",
                "Голосовавший за «Единую Россию»",
                "Зритель федерального ТВ",
            ),
        )
        val granny = MaskMode(
            name = "Бабушкин",
            description = "Одноклассники, рецепты и открытки по четвергам.",
            roles = listOf(
                "Пенсионер в Одноклассниках",
                "Последний выживший в VK",
                "Беженец из Instagram",
            ),
        )
        val paranoid = MaskMode(
            name = "Параноидальный",
            description = "Максимум шума. Скорость не гарантируем.",
            roles = listOf(boring, cotton, granny).flatMap { it.roles },
        )
        return listOf(boring, cotton, granny, paranoid)
    }

    private companion object {
        val REGEX_INTERFACE = Regex("\\[Interface\\]", RegexOption.IGNORE_CASE)
        val REGEX_PEER = Regex("\\[Peer\\]", RegexOption.IGNORE_CASE)
        val REGEX_NAME = Regex("#\\s*Name\\s*[:=]\\s*(.+)", RegexOption.IGNORE_CASE)
        val REGEX_ADDRESS = Regex("\\[Interface\\][^\\[]*Address\\s*=\\s*([^\\n]+)", RegexOption.IGNORE_CASE)
    }
}
