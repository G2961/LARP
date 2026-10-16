package ru.larp.warp.data

/**
 * Импортированный профиль WireGuard/AmneziaWG.
 * Персистентность — через [ProfileStore] (DataStore, приватное хранилище приложения):
 * в репозиторий рабочие конфиги и секреты не попадают.
 */
data class Profile(
    val id: String,
    val name: String,
    val source: String,
    val text: String,
)
