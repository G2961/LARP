package ru.larp.warp.data

/**
 * Кандидаты эндпоинтов WARP-эджа и работа с полем Endpoint в конфиге.
 *
 * Cloudflare не умеет выбирать колокацию через API — WARP-эдж это anycast
 * (162.159.192.0/24, 162.159.193.0/24, v6 2606:4700:d0::/48 и d1::/48).
 * Ключ регистрации не привязан к эндпоинту: одна и та же регистрация работает
 * с любым IP WARP-эджа, а в какой PoP попадёт трафик — решает anycast-маршрутизация
 * конкретного IP:порта с конкретной сети. Поэтому «выбор колокации» — это просто
 * подстановка другого Endpoint в [Peer], а фактическую коло показывает скан
 * (handshake + cdn-cgi/trace через туннель).
 */
object WarpEndpoints {

    /** Кандидаты для сканера. Порты — из ответа API (ports: [2408,500,1701,4500]). */
    data class Candidate(val endpoint: String, val note: String)

    val CANDIDATES: List<Candidate> = listOf(
        Candidate("engage.cloudflareclient.com:4500", "порт по умолчанию"),
        Candidate("engage.cloudflareclient.com:2408", "порт по умолчанию WARP"),
        Candidate("engage.cloudflareclient.com:500", "альтернативный порт"),
        Candidate("engage.cloudflareclient.com:1701", "альтернативный порт"),
        Candidate("162.159.192.1:2408", "anycast v4, группа d0"),
        Candidate("162.159.192.1:4500", "anycast v4, группа d0"),
        Candidate("162.159.192.3:2408", "anycast v4 (адрес из ответа API)"),
        Candidate("162.159.192.3:4500", "anycast v4 (адрес из ответа API)"),
        Candidate("162.159.193.1:2408", "anycast v4, группа d1"),
        Candidate("162.159.193.1:4500", "anycast v4, группа d1"),
        Candidate("162.159.193.3:2408", "anycast v4, группа d1"),
        Candidate("[2606:4700:d0::a29f:c001]:2408", "anycast v6, группа d0"),
        Candidate("[2606:4700:d1::a29f:c101]:2408", "anycast v6, группа d1"),
    )

    private val ENDPOINT_LINE = Regex(
        "(?m)^Endpoint\\s*=\\s*[^\\n]+$",
        RegexOption.IGNORE_CASE,
    )

    /**
     * Возвращает конфиг с подменённым эндпоинтом (остальное — без изменений).
     * Если строки Endpoint нет, добавляет её в конец секции [Peer].
     */
    fun applyEndpoint(configText: String, endpoint: String): String {
        val sanitized = endpoint.trim()
        require(sanitized.isNotEmpty()) { "Пустой эндпоинт" }
        return if (ENDPOINT_LINE.containsMatchIn(configText)) {
            ENDPOINT_LINE.replaceFirst(configText, "Endpoint = $sanitized")
        } else {
            configText.trimEnd() + "\nEndpoint = $sanitized\n"
        }
    }

    /** Текущий эндпоинт из конфига (первая строка Endpoint). */
    fun extractEndpoint(configText: String): String? {
        return Regex("Endpoint\\s*=\\s*([^\\s\\n]+)", RegexOption.IGNORE_CASE)
            .find(configText)?.groupValues?.get(1)?.trim()
    }
}
