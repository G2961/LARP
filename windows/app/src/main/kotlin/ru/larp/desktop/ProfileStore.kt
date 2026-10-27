package ru.larp.desktop

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.nio.file.Files
import java.nio.file.Path
import java.util.UUID

/**
 * Хранилище профилей туннелей и пользовательских настроек на Windows (%APPDATA%\LARP).
 */
class ProfileStore {

    private val profilesFile: Path = Store.appDir.resolve("profiles.json")

    private val _profilesFlow = MutableStateFlow<List<Profile>>(emptyList())
    val profilesFlow: StateFlow<List<Profile>> = _profilesFlow.asStateFlow()

    private val _activeIdFlow = MutableStateFlow<String?>(null)
    val activeIdFlow: StateFlow<String?> = _activeIdFlow.asStateFlow()

    private val _warpEndpointFlow = MutableStateFlow<String?>(null)
    val warpEndpointFlow: StateFlow<String?> = _warpEndpointFlow.asStateFlow()

    private val _warpDnsFlow = MutableStateFlow<String?>(null)
    val warpDnsFlow: StateFlow<String?> = _warpDnsFlow.asStateFlow()

    private val _warpDnsCustomFlow = MutableStateFlow("")
    val warpDnsCustomFlow: StateFlow<String> = _warpDnsCustomFlow.asStateFlow()

    init {
        loadFromDisk()
    }

    @Synchronized
    private fun loadFromDisk() {
        Store.ensureDirs()
        _warpEndpointFlow.value = Store.loadProp("warp_endpoint")
        _warpDnsFlow.value = Store.loadProp("warp_dns")
        _warpDnsCustomFlow.value = Store.loadProp("warp_dns_custom") ?: ""

        val list = if (Files.isRegularFile(profilesFile)) {
            runCatching {
                val json = Files.readString(profilesFile)
                deserializeJson(json)
            }.getOrDefault(emptyList())
        } else {
            // Если profiles.json ещё нет, но есть legacy warp.conf
            val legacy = Store.loadConf()
            if (!legacy.isNullOrBlank()) {
                val p = Profile(
                    id = UUID.randomUUID().toString(),
                    name = "Основной",
                    source = WarpRegistrar.AUTO_SOURCE,
                    text = legacy,
                )
                listOf(p).also { saveJson(it) }
            } else {
                emptyList()
            }
        }

        val normalizedList = list.map { p ->
            if (p.source == WarpRegistrar.AUTO_SOURCE && p.text.contains("AllowedIPs = 0.0.0.0/0, ::/0")) {
                p.copy(text = p.text.replace("AllowedIPs = 0.0.0.0/0, ::/0", "AllowedIPs = 0.0.0.0/1, 128.0.0.0/1, ::/1, 8000::/1"))
            } else p
        }
        if (normalizedList != list) {
            saveJson(normalizedList)
        }

        _profilesFlow.value = normalizedList
        val savedActive = Store.loadProp("active_id")
        _activeIdFlow.value = when {
            list.any { it.id == savedActive } -> savedActive
            list.isNotEmpty() -> list.first().id.also { Store.saveProp("active_id", it) }
            else -> null
        }
    }

    suspend fun ensureDefaultProfile(): Profile = withContext(Dispatchers.IO) {
        val current = _profilesFlow.value
        val existing = current.firstOrNull { it.source == WarpRegistrar.AUTO_SOURCE }
        if (existing != null) return@withContext existing

        val configText = WarpRegistrar.registerAndBuild().getOrThrow()
        Store.saveConf(configText)
        val profile = Profile(
            id = UUID.randomUUID().toString(),
            name = "Основной",
            source = WarpRegistrar.AUTO_SOURCE,
            text = configText,
        )
        val updated = listOf(profile) + current
        persistProfiles(updated)
        if (_activeIdFlow.value == null) {
            setActiveId(profile.id)
        }
        profile
    }

    suspend fun addProfile(name: String, source: String, text: String): Profile = withContext(Dispatchers.IO) {
        val profile = Profile(
            id = UUID.randomUUID().toString(),
            name = name,
            source = source,
            text = text,
        )
        val updated = _profilesFlow.value + profile
        persistProfiles(updated)
        if (_activeIdFlow.value == null) {
            setActiveId(profile.id)
        }
        profile
    }

    suspend fun removeProfile(id: String) = withContext(Dispatchers.IO) {
        val updated = _profilesFlow.value.filterNot { it.id == id }
        persistProfiles(updated)
        if (_activeIdFlow.value == id) {
            val nextActive = updated.firstOrNull()?.id
            setActiveId(nextActive)
        }
    }

    suspend fun renameProfile(id: String, newName: String) = withContext(Dispatchers.IO) {
        val updated = _profilesFlow.value.map {
            if (it.id == id) it.copy(name = newName) else it
        }
        persistProfiles(updated)
    }

    suspend fun setActiveId(id: String?) = withContext(Dispatchers.IO) {
        _activeIdFlow.value = id
        Store.saveProp("active_id", id)
    }

    suspend fun setWarpEndpoint(endpoint: String?) = withContext(Dispatchers.IO) {
        _warpEndpointFlow.value = endpoint
        Store.saveProp("warp_endpoint", endpoint)
    }

    suspend fun setWarpDns(dnsId: String?) = withContext(Dispatchers.IO) {
        _warpDnsFlow.value = dnsId
        Store.saveProp("warp_dns", dnsId)
    }

    suspend fun setWarpDnsCustom(servers: String) = withContext(Dispatchers.IO) {
        val sanitized = servers.trim()
        _warpDnsCustomFlow.value = sanitized
        Store.saveProp("warp_dns_custom", sanitized)
    }

    private fun persistProfiles(list: List<Profile>) {
        _profilesFlow.value = list
        saveJson(list)
    }

    private fun saveJson(list: List<Profile>) {
        val array = JSONArray()
        for (p in list) {
            val obj = JSONObject()
            obj.put("id", p.id)
            obj.put("name", p.name)
            obj.put("source", p.source)
            obj.put("text", p.text)
            array.put(obj)
        }
        Files.writeString(profilesFile, array.toString(2))
    }

    private fun deserializeJson(json: String): List<Profile> {
        return runCatching {
            val array = JSONArray(json)
            val result = ArrayList<Profile>(array.length())
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                result.add(
                    Profile(
                        id = obj.getString("id"),
                        name = obj.getString("name"),
                        source = obj.getString("source"),
                        text = obj.getString("text"),
                    )
                )
            }
            result
        }.getOrDefault(emptyList())
    }
}
