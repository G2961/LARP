package ru.larp.warp.tunnel

/** Состояние туннеля для UI. */
sealed interface TunnelStatus {
    data object Down : TunnelStatus
    data object Preparing : TunnelStatus
    data class Connecting(val endpoint: String = "", val attempt: Int = 1) : TunnelStatus
    data class Up(val endpoint: String) : TunnelStatus
    data class Failed(val error: String) : TunnelStatus
}

/** Реальная статистика нативного ядра AmneziaWG, без демонстрационных значений. */
data class RealStats(
    val rxBytes: Long = 0L,
    val txBytes: Long = 0L,
    val lastHandshakeSec: Long = -1L,
    val endpoint: String = "—",
    val colo: String? = null,
)

/** Результат пробы одного эндпоинта сканером. */
data class EndpointProbe(
    val endpoint: String,
    val reachable: Boolean,
    val latencyMs: Long,
    val colo: String?,
    val error: String?,
)

/**
 * Один срез счётчиков ядра.
 *
 * Отдельный тип нужен, чтобы «нет данных» ([TunnelStatsReader.read] вернул null)
 * не превращалось в нули: нули затирали бы показания и ломали вотчдог.
 */
internal data class TunnelSample(
    val rxBytes: Long,
    val txBytes: Long,
    val lastHandshakeSec: Long,
    val backendDown: Boolean,
)
