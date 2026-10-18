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
 * Адреса проверены живыми запросами 2026-10-18 (nslookup с открытой сети:
 * chatgpt.com/notion.so отвечают адресами прокси-узлов). Проекты мигрируют —
 * у каждого пресета есть siteUrl для сверки, плюс в настройках есть свой список.
 */
object WarpDns {

    data class Preset(
        val id: String,
        val title: String,
        val note: String,
        val servers: List<String>,
        val siteUrl: String,
    )

    /** Идентификатор пресета «свой список» (серверы лежат отдельно). */
    const val CUSTOM_ID = "custom"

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
            note = "Нейросети без ошибки региона, блок рекламы и трекеров",
            servers = listOf("83.220.169.155", "212.109.195.93", "195.133.25.16"),
            siteUrl = "https://www.comss.ru/page.php?id=7315",
        ),
        Preset(
            id = "geohide",
            title = "GeoHide",
            note = "Самый широкий список: ChatGPT, Grok, Notion, Canva…",
            servers = listOf("5.175.161.3", "5.175.161.40", "45.13.237.213"),
            siteUrl = "https://geohide.ru/",
        ),
        Preset(
            id = "astracat",
            title = "AstraCat",
            note = "Преемник Xbox DNS: консоли, игры и AI-сервисы",
            servers = listOf("135.106.217.200", "135.106.197.22"),
            siteUrl = "https://astracat.network/",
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
