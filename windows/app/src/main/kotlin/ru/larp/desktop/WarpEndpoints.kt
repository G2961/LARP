package ru.larp.desktop

/**
 * Кандидаты эндпоинтов WARP-эджа и работа с полем Endpoint в конфиге.
 */
object WarpEndpoints {

    data class Candidate(val endpoint: String, val note: String)

    val CANDIDATES: List<Candidate> = listOf(
        Candidate("engage.cloudflareclient.com:4500", "порт по умолчанию"),
        Candidate("engage.cloudflareclient.com:2408", "альтернативный порт"),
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
     * Возвращает конфиг с подменённым эндпоинтом.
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

    /** Текущий эндпоинт из конфига. */
    fun extractEndpoint(configText: String): String? {
        return Regex("Endpoint\\s*=\\s*([^\\s\\n]+)", RegexOption.IGNORE_CASE)
            .find(configText)?.groupValues?.get(1)?.trim()
    }
}
