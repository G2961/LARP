package ru.larp.warp.data

/**
 * Встроенные DNS-резолверы для обхода геоблокировок (нейросети и не только)
 * и подмена строки DNS в WARP-конфиге.
 *
 * Все пресеты — обычный UDP/53: поле DNS в WG-конфиге принимает только IP,
 * шифрованные транспорты (DoH/DoT/DoQ) движок туннеля не перехватывает.
 * Поэтому резолверы с закрытым 53-м портом (например dns-ai.ru) сюда не годятся —
 * через них DNS в туннеле просто умрёт.
 *
 * GeoHide EU проверен 2026-11-09 запросами UDP/53 через WARP с Android:
 * github.com, chatgpt.com, gemini.google.com, claude.ai. Проекты мигрируют —
 * у каждого пресета есть siteUrl для сверки, плюс в настройках есть свой список.
 */
object WarpDns {

    data class Preset(
        val id: String,
        val title: String,
        val note: String,
        val servers: List<String>,
        val siteUrl: String,
        val available: Boolean = true,
    )

    /** Идентификатор пресета «свой список» (серверы лежат отдельно). */
    const val CUSTOM_ID = "custom"
    const val CATALOG_REVIEWED_ON = "09.11.2026"

    /** Нейтральный дефолт без гео-обхода: Cloudflare + Google. */
    val DEFAULT_SERVERS: List<String> = listOf(
        "1.1.1.1",
        "8.8.8.8",
        "2606:4700:4700::1111",
        "2001:4860:4860::8888",
    )

    val PRESETS: List<Preset> = listOf(
        Preset(
            id = "comss",
            title = "Comss.one",
            note = "Архив: поддержка ИИ прекращена; старые UDP-адреса нестабильны",
            servers = listOf("83.220.169.155", "212.109.195.93", "195.133.25.16"),
            siteUrl = "https://www.comss.ru/page.php?id=7315",
            available = false,
        ),
        Preset(
            id = "geohide",
            title = "GeoHide EU",
            note = "Smart DNS для ИИ и других сайтов из списка проекта",
            servers = listOf("5.175.161.40", "143.20.64.192"),
            siteUrl = "https://geohide.ru/",
        ),
        Preset(
            id = "magicdns",
            title = "MagicDNS",
            note = "Smart DNS для ИИ и игровых сервисов из списка проекта",
            servers = listOf("109.120.177.170", "45.88.163.92"),
            siteUrl = "https://magicdns.ru/",
        ),
        Preset(
            id = "adguard",
            title = "AdGuard DNS",
            note = "Фильтрация рекламы и трекеров, без обхода регионов",
            servers = listOf("94.140.14.14", "94.140.15.15"),
            siteUrl = "https://adguard-dns.io/en/public-dns.html",
        ),
        Preset(
            id = "astracat",
            title = "AstraCat",
            note = "Архив: работа указанных UDP-адресов не подтверждена",
            servers = listOf("135.106.217.200", "135.106.197.22"),
            siteUrl = "https://astracat.network/",
            available = false,
        ),
    )

    /** Разбор введённого вручную списка: разделители запятая/пробел/перевод строки. */
    fun parseServers(raw: String?): List<String>? {
        val servers = raw
            ?.split(",", " ", "\n", ";")
            ?.map { it.trim() }
            ?.filter { it.isNotEmpty() }
            ?.distinct()
            ?: emptyList()
        return servers.ifEmpty { null }
    }

    private val DNS_LINE = Regex("(?m)^DNS\\s*=\\s*[^\\n]+$", RegexOption.IGNORE_CASE)
    private val PEER_HEADER = Regex("(?m)^\\[Peer]\\s*$", RegexOption.IGNORE_CASE)

    /**
     * Конфиг с подменённым списком DNS (остальное — без изменений).
     * Строки DNS нет — добавляем в секцию [Interface] перед [Peer]:
     * в хвосте конфига DNS парсер отнёс бы к секции Peer.
     */
    fun applyDns(configText: String, servers: List<String>): String {
        require(servers.isNotEmpty()) { "Пустой список DNS" }
        val line = "DNS = " + servers.joinToString(", ")
        return if (DNS_LINE.containsMatchIn(configText)) {
            DNS_LINE.replaceFirst(configText, line)
        } else {
            val peer = PEER_HEADER.find(configText)
            if (peer != null) {
                val before = configText.substring(0, peer.range.first).trimEnd()
                val after = configText.substring(peer.range.first)
                "$before\n$line\n\n$after"
            } else {
                configText.trimEnd() + "\n" + line + "\n"
            }
        }
    }
}
