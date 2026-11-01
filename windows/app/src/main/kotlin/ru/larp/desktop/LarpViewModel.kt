package ru.larp.desktop

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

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

data class ScanState(
    val running: Boolean = false,
    val currentIndex: Int = 0,
    val totalCount: Int = 0,
    val results: Map<String, EndpointProbe> = emptyMap(),
)

class LarpViewModel(
    val scope: CoroutineScope,
    val profileStore: ProfileStore = ProfileStore(),
    val serviceTunnel: ServiceTunnel = ServiceTunnel(scope),
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO,
    private val monotonicMs: () -> Long = { System.nanoTime() / 1_000_000 },
) {

    val profiles: StateFlow<List<Profile>> = profileStore.profilesFlow
    val activeProfileId: StateFlow<String?> = profileStore.activeIdFlow
    val warpEndpoint: StateFlow<String?> = profileStore.warpEndpointFlow
    val warpDns: StateFlow<String?> = profileStore.warpDnsFlow
    val warpDnsCustom: StateFlow<String> = profileStore.warpDnsCustomFlow

    private val _toggleState = MutableStateFlow(ToggleState.OFF)
    val toggleState: StateFlow<ToggleState> = _toggleState.asStateFlow()

    private val _stats = MutableStateFlow(LarpStats())
    val stats: StateFlow<LarpStats> = _stats.asStateFlow()

    private val _connectAttempt = MutableStateFlow(1)
    val connectAttempt: StateFlow<Int> = _connectAttempt.asStateFlow()

    private val _scanState = MutableStateFlow(ScanState())
    val scanState: StateFlow<ScanState> = _scanState.asStateFlow()

    private val _importStatus = MutableStateFlow<ImportStatus?>(null)
    val importStatus: StateFlow<ImportStatus?> = _importStatus.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun clearError() {
        _errorMessage.value = null
    }

    private var scanJob: Job? = null
    private var watchdogJob: Job? = null
    private val commands = TunnelCommandQueue(scope)
    @Volatile private var commandGeneration = 0L
    private var requestedUp: Boolean? = null
    private val recoveryBudget = RecoveryBudget()
    private val settingsMutex = Mutex()
    @Volatile private var currentEndpoint: String? = null
    private var currentRole: String = Roles.random()

    init {
        // Подписка на статус службы
        scope.launch {
            serviceTunnel.status.collectLatest { tunnelStatus ->
                // Статус старой остановки не должен сбивать уже запрошенный start.
                if (requestedUp == null) applyTunnelStatus(tunnelStatus)
            }
        }

        // Подписка на статистику трафика
        scope.launch {
            serviceTunnel.stats.collectLatest { s ->
                val ep = if (s.endpoint.isNotBlank()) s.endpoint else getActiveEndpoint()
                _stats.value = LarpStats(
                    role = currentRole,
                    downKb = s.rxBytes / 1024f,
                    upKb = s.txBytes / 1024f,
                    endpoint = ep,
                    colo = s.colo,
                )
            }
        }

        // Обеспечиваем наличие базового профиля при старте
        scope.launch {
            if (profiles.value.isEmpty()) {
                runCatching { profileStore.ensureDefaultProfile() }
            }
        }
    }

    private fun getActiveEndpoint(): String {
        val active = profiles.value.firstOrNull { it.id == activeProfileId.value }
        if (active != null) {
            val ep = WarpEndpoints.extractEndpoint(active.text)
            if (!ep.isNullOrBlank()) return ep
        }
        return warpEndpoint.value ?: WarpRegistrar.DEFAULT_ENDPOINT
    }

    fun onToggle() {
        val wantsUp = requestedUp ?: (_toggleState.value != ToggleState.OFF)
        if (wantsUp) {
            stopConnection()
        } else {
            startConnection()
        }
    }

    private fun applyTunnelStatus(tunnelStatus: TunnelStatus) {
        when (tunnelStatus) {
            is TunnelStatus.Up -> {
                if (_toggleState.value != ToggleState.ON) recoveryBudget.connected(monotonicMs())
                _toggleState.value = ToggleState.ON
                _errorMessage.value = null
                startWatchdog()
            }
            is TunnelStatus.Connecting -> _toggleState.value = ToggleState.CONNECTING
            is TunnelStatus.Down -> {
                val wasUp = _toggleState.value == ToggleState.ON
                _toggleState.value = ToggleState.OFF
                watchdogJob?.cancel()
                if (wasUp) {
                    val generation = commandGeneration
                    scope.launch {
                        if (generation == commandGeneration && requestedUp == null && serviceTunnel.status.value is TunnelStatus.Down) {
                            recoverConnection()
                        }
                    }
                }
            }
            is TunnelStatus.Failed -> {
                _toggleState.value = ToggleState.OFF
                watchdogJob?.cancel()
                _errorMessage.value = tunnelStatus.error
                _importStatus.value = ImportStatus.Error(tunnelStatus.error)
            }
        }
    }

    private fun submitCommand(up: Boolean, action: suspend () -> Unit) {
        requestedUp = up
        val generation = ++commandGeneration
        watchdogJob?.cancel()
        _toggleState.value = if (up) ToggleState.CHECKING else ToggleState.OFF
        commands.replace {
            try {
                action()
            } finally {
                if (generation == commandGeneration) {
                    requestedUp = null
                    applyTunnelStatus(serviceTunnel.status.value)
                }
            }
        }
    }

    private fun stopConnection() = submitCommand(up = false) {
        // Начатую остановку нельзя бросить при следующем клике на тумблер.
        withContext(NonCancellable) { serviceTunnel.disconnect() }
    }

    private fun startWatchdog() {
        watchdogJob?.cancel()
        val generation = commandGeneration
        watchdogJob = scope.launch(ioDispatcher) {
            val monitor = DataChannelMonitor(monotonicMs(), serviceTunnel.stats.value)
            var endpointCommitted = false

            while (isActive && _toggleState.value == ToggleState.ON) {
                delay(1_000)
                if (generation != commandGeneration) break
                val before = serviceTunnel.stats.value
                // Эндпоинт запоминаем ТОЛЬКО когда через него реально пошли
                // данные: handshake сам по себе ничего не доказывает.
                if (!endpointCommitted && before.rxBytes > 0) {
                    endpointCommitted = true
                    commitWorkingEndpoint()
                }
                val level = monitor.probeLevel(monotonicMs(), before)
                if (level == ProbeLevel.NONE) {
                    if (monitor.failureCount() == 0) recoveryBudget.healthy(monotonicMs())
                    else recoveryBudget.unhealthy(monotonicMs())
                    continue
                }
                val alive = serviceTunnel.isDataChannelAlive(level)
                kotlin.coroutines.coroutineContext.ensureActive()
                val after = serviceTunnel.currentPayloadSnapshot()
                if (generation != commandGeneration) break
                if (alive || after.rxBytes > before.rxBytes) recoveryBudget.healthy(monotonicMs())
                else recoveryBudget.unhealthy(monotonicMs())
                val reconnect = monitor.finishProbe(monotonicMs(), before.rxBytes, after, alive)
                serviceTunnel.logDataChannelDecision(level, monitor.failureCount(), alive, before.rxBytes, after.rxBytes, reconnect)
                if (!reconnect) continue

                // Дата-канал не отвечает — переподключаемся, пропуская текущий эндпоинт
                val active = profiles.value.firstOrNull { it.id == activeProfileId.value }
                val isAuto = active?.source == WarpRegistrar.AUTO_SOURCE
                val failed = if (isAuto) currentEndpoint
                    ?: before.endpoint.takeIf { it.isNotBlank() && it != "—" }
                    ?: warpEndpoint.value ?: WarpRegistrar.DEFAULT_ENDPOINT else null
                val ordered = if (failed == null) emptyList()
                else serviceTunnel.recoveryEndpoints(
                    WarpEndpoints.attemptOrder(warpEndpoint.value ?: WarpRegistrar.DEFAULT_ENDPOINT, failed),
                    failed,
                )
                if (isAuto && ordered.isEmpty()) {
                    // Все кандидаты — тот же узел: не рвём сессию вхолостую.
                    serviceTunnel.logWatchdogNoAlternative(failed)
                    monitor.defer(monotonicMs(), 30_000)
                    continue
                }
                // Очередь команд принадлежит UI; старый watchdog не должен
                // оживлять туннель после пользовательского отключения.
                scope.launch {
                    if (generation == commandGeneration && requestedUp == null && _toggleState.value == ToggleState.ON) {
                        serviceTunnel.logWatchdogReconnect(failed)
                        recoverConnection(skipEndpoint = failed)
                    }
                }
                break
            }
        }
    }

    private suspend fun commitWorkingEndpoint() {
        val active = profiles.value.firstOrNull { it.id == activeProfileId.value } ?: return
        if (active.source != WarpRegistrar.AUTO_SOURCE) return
        val endpoint = currentEndpoint ?: return
        val chosen = warpEndpoint.value ?: WarpRegistrar.DEFAULT_ENDPOINT
        if (endpoint == chosen) return
        runCatching {
            profileStore.setWarpEndpoint(endpoint)
            serviceTunnel.logEndpointCommit(endpoint)
        }
    }

    private fun recoverConnection(skipEndpoint: String? = null) {
        if (!recoveryBudget.allowRecovery()) {
            _errorMessage.value = "Туннель не отвечает после нескольких переподключений. VPN отключён."
            if (serviceTunnel.status.value is TunnelStatus.Up) stopConnection()
            return
        }
        _errorMessage.value = "Восстанавливаю соединение..."
        startConnection(skipEndpoint, recovering = true)
    }

    private fun startConnection(skipEndpoint: String? = null, recovering: Boolean = false) {
        if (!recovering) recoveryBudget.reset()
        submitCommand(up = true) {
            _importStatus.value = null
            if (!recovering) _errorMessage.value = null
            currentRole = Roles.random()

            // Проверяем / создаем активный профиль
            var active = profiles.value.firstOrNull { it.id == activeProfileId.value }
            if (active == null) {
                active = runCatching { profileStore.ensureDefaultProfile() }.getOrNull()
            }
            kotlin.coroutines.coroutineContext.ensureActive()
            if (active == null) {
                _toggleState.value = ToggleState.OFF
                _importStatus.value = ImportStatus.Error("Не удалось получить профиль WARP")
                return@submitCommand
            }

            val isAuto = active.source == WarpRegistrar.AUTO_SOURCE
            val baseText = active.text

            fun buildConf(endpoint: String?): String {
                var conf = baseText
                if (!isAuto) return conf
                if (!endpoint.isNullOrBlank()) conf = WarpEndpoints.applyEndpoint(conf, endpoint)
                val servers = when (val chosenDns = warpDns.value) {
                    null -> WarpDns.DEFAULT_SERVERS
                    WarpDns.CUSTOM_ID -> WarpDns.parseServers(warpDnsCustom.value) ?: WarpDns.DEFAULT_SERVERS
                    else -> WarpDns.PRESETS.firstOrNull { it.id == chosenDns }?.servers ?: WarpDns.DEFAULT_SERVERS
                }
                return WarpDns.applyDns(conf, servers)
            }

            val chosen = warpEndpoint.value ?: WarpRegistrar.DEFAULT_ENDPOINT
            val endpoints: List<String?> =
                if (isAuto) {
                    val candidates = WarpEndpoints.attemptOrder(chosen, skipEndpoint)
                    if (skipEndpoint == null) candidates else serviceTunnel.recoveryEndpoints(candidates, skipEndpoint)
                } else listOf(null)
            val attempts = endpoints.map { ServiceTunnel.ConnectAttempt(it, buildConf(it)) }

            // Сразу CONNECTING: «Подключено» появится только после реального handshake
            _toggleState.value = ToggleState.CONNECTING
            _connectAttempt.value = _connectAttempt.value + 1

            val winner = serviceTunnel.connectWithFallback(attempts, handshakeTimeoutMs = 7_000) { index, attempt ->
                if (index > 0) {
                    _connectAttempt.value = _connectAttempt.value + 1
                    _errorMessage.value = if (attempt.endpoint != null) {
                        "Повторная попытка: ${attempt.endpoint}..."
                    } else "Повторяю запуск туннеля..."
                }
            }
            if (winner != null) {
                currentEndpoint = winner.endpoint
                _errorMessage.value = null
                // Запоминание эндпоинта перенесено в watchdog: оно происходит
                // только после подтверждённого payload-трафика (см. commitWorkingEndpoint).
            }
        }
    }

    fun setActiveProfile(id: String) {
        scope.launch {
            profileStore.setActiveId(id)
            if (_toggleState.value == ToggleState.ON) {
                // Переподключение с новым профилем (служба сама перезапускается)
                startConnection()
            }
        }
    }

    fun renameProfile(id: String, newName: String) {
        scope.launch {
            profileStore.renameProfile(id, newName.trim())
        }
    }

    fun removeProfile(id: String) {
        scope.launch {
            val wasActive = activeProfileId.value == id
            profileStore.removeProfile(id)
            if (wasActive && _toggleState.value == ToggleState.ON) {
                stopConnection()
            }
        }
    }

    fun selectWarpEndpoint(endpoint: String?) {
        scope.launch {
            settingsMutex.withLock {
                if (endpoint == warpEndpoint.value) return@withLock
                profileStore.setWarpEndpoint(endpoint)
                restartWarpIfRunning()
            }
        }
    }

    fun selectWarpDns(id: String?) {
        scope.launch {
            settingsMutex.withLock {
                if (id == warpDns.value) return@withLock
                profileStore.setWarpDns(id)
                restartWarpIfRunning()
            }
        }
    }

    fun setWarpDnsCustom(servers: String) {
        scope.launch {
            settingsMutex.withLock {
                if (servers.trim() == warpDnsCustom.value) return@withLock
                profileStore.setWarpDnsCustom(servers)
                if (warpDns.value == WarpDns.CUSTOM_ID) restartWarpIfRunning()
            }
        }
    }

    private fun restartWarpIfRunning() {
        val active = profiles.value.firstOrNull { it.id == activeProfileId.value }
        if (active?.source == WarpRegistrar.AUTO_SOURCE && requestedUp != false && _toggleState.value != ToggleState.OFF) {
            startConnection()
        }
    }

    fun importConfig(rawText: String, sourceName: String): Boolean {
        val text = rawText.trim()
        if (text.isEmpty()) {
            _importStatus.value = ImportStatus.Error("Конфигурация пуста")
            return false
        }
        val hasInterface = text.contains("[Interface]", ignoreCase = true)
        val hasPeer = text.contains("[Peer]", ignoreCase = true)
        if (!hasInterface || !hasPeer) {
            _importStatus.value = ImportStatus.Error("Неверный формат: отсутствуют секции [Interface] или [Peer]")
            return false
        }

        // Извлекаем имя из комментария или файла
        val commentName = Regex("^[#;]\\s*Name\\s*=\\s*([^\\n]+)", RegexOption.MULTILINE)
            .find(text)?.groupValues?.get(1)?.trim()
        val name = when {
            !commentName.isNullOrBlank() -> commentName
            sourceName.isNotBlank() && !sourceName.contains("буфер") && !sourceName.contains("вручную") -> {
                sourceName.removeSuffix(".conf").removeSuffix(".conf.txt")
            }
            else -> "Туннель #${profiles.value.size + 1}"
        }

        scope.launch {
            val p = profileStore.addProfile(name = name, source = sourceName, text = text)
            profileStore.setActiveId(p.id)
            _importStatus.value = ImportStatus.Ok("Туннель «$name» добавлен")
        }
        return true
    }

    fun startEndpointScan() {
        scanJob?.cancel()
        scanJob = scope.launch(ioDispatcher) {
            val candidates = WarpEndpoints.CANDIDATES
            _scanState.value = ScanState(
                running = true,
                currentIndex = 0,
                totalCount = candidates.size,
                results = emptyMap(),
            )
            val res = mutableMapOf<String, EndpointProbe>()
            for ((index, candidate) in candidates.withIndex()) {
                if (!isActive) break
                _scanState.value = _scanState.value.copy(currentIndex = index + 1)
                val probe = serviceTunnel.probeCandidate(candidate.endpoint)
                res[candidate.endpoint] = probe
                _scanState.value = _scanState.value.copy(results = res.toMap())
            }
            _scanState.value = _scanState.value.copy(running = false)
        }
    }

    fun cancelEndpointScan() {
        scanJob?.cancel()
        _scanState.value = _scanState.value.copy(running = false)
    }
}
