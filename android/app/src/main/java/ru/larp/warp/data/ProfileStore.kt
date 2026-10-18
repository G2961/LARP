package ru.larp.warp.data

import android.content.Context
import android.util.Log
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.dataStore by preferencesDataStore(name = "larp_profiles")

/**
 * Персистентное хранилище профилей через DataStore.
 * Поддерживает автоматическую миграцию со старого бинарного формата (\u0001/\u0002/\u0003),
 * в котором хранились профили до обновления.
 *
 * Все данные живут строго в приватной директории приложения (/data/data/ru.larp.warp).
 */
class ProfileStore(private val context: Context) {

    private val keyProfilesJson = stringPreferencesKey("profiles_json")
    private val keyProfilesLegacy = stringPreferencesKey("profiles")
    private val keyActive = stringPreferencesKey("active_id")
    private val keyWarpEndpoint = stringPreferencesKey("warp_endpoint")
    private val keyWarpDns = stringPreferencesKey("warp_dns")
    private val keyWarpDnsCustom = stringPreferencesKey("warp_dns_custom")
    private val keyMasqueConfig = stringPreferencesKey("masque_config_json")
    private val keyMasqueProtocol = booleanPreferencesKey("masque_protocol")
    private val keyMasqueSni = stringPreferencesKey("masque_sni")
    private val keyMasqueEndpoint = stringPreferencesKey("masque_endpoint")
    private val keyMasqueHttp2 = booleanPreferencesKey("masque_http2")

    val profilesFlow: Flow<List<Profile>> = context.dataStore.data.map { prefs ->
        val jsonStr = prefs[keyProfilesJson]
        if (!jsonStr.isNullOrEmpty()) {
            val list = deserializeJson(jsonStr)
            Log.d("ProfileStore", "Loaded ${list.size} profiles from JSON")
            list
        } else {
            // Попытка миграции со старого формата
            val legacyStr = prefs[keyProfilesLegacy]
            if (!legacyStr.isNullOrEmpty()) {
                val migrated = deserializeLegacy(legacyStr)
                Log.i("ProfileStore", "Migrated ${migrated.size} legacy profiles")
                migrated
            } else {
                Log.d("ProfileStore", "No profiles found")
                emptyList()
            }
        }
    }

    val activeIdFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[keyActive]
    }

    /** Выбранный пользователем эндпоинт WARP (null — дефолт из шаблона). */
    val warpEndpointFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[keyWarpEndpoint]
    }

    /** Пресет DNS-резолвера для WARP-профиля (null — нейтральный дефолт). */
    val warpDnsFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[keyWarpDns]
    }

    /** DNS-серверы, введённые вручную через запятую (для пресета «custom»). */
    val warpDnsCustomFlow: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[keyWarpDnsCustom] ?: ""
    }

    /** JSON конфига MASQUE-устройства (из Masque.register), null — не зарегистрировано. */
    val masqueConfigFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[keyMasqueConfig]
    }

    /** true — основной туннель поднимается через MASQUE вместо AmneziaWG. */
    val masqueProtocolFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[keyMasqueProtocol] ?: false
    }

    /** Подменный SNI для MASQUE (пусто — дефолтный домен Cloudflare). */
    val masqueSniFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[keyMasqueSni]
    }

    /** Подменный endpoint IP для MASQUE (пусто — из конфига регистрации). */
    val masqueEndpointFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[keyMasqueEndpoint]
    }

    /** TCP fallback (HTTP/2) вместо QUIC — для сетей, где режут UDP. */
    val masqueHttp2Flow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[keyMasqueHttp2] ?: false
    }

    suspend fun setWarpEndpoint(endpoint: String?) {
        context.dataStore.edit {
            if (endpoint == null) it.remove(keyWarpEndpoint) else it[keyWarpEndpoint] = endpoint
        }
    }

    suspend fun setWarpDns(id: String?) {
        context.dataStore.edit {
            if (id == null) it.remove(keyWarpDns) else it[keyWarpDns] = id
        }
    }

    suspend fun setWarpDnsCustom(servers: String) {
        context.dataStore.edit {
            if (servers.isBlank()) it.remove(keyWarpDnsCustom) else it[keyWarpDnsCustom] = servers.trim()
        }
    }

    suspend fun setMasqueConfig(json: String?) {
        context.dataStore.edit {
            if (json == null) it.remove(keyMasqueConfig) else it[keyMasqueConfig] = json
        }
    }

    suspend fun setMasqueProtocol(enabled: Boolean) {
        context.dataStore.edit { it[keyMasqueProtocol] = enabled }
    }

    suspend fun setMasqueSni(sni: String) {
        context.dataStore.edit {
            if (sni.isBlank()) it.remove(keyMasqueSni) else it[keyMasqueSni] = sni.trim()
        }
    }

    suspend fun setMasqueEndpoint(endpoint: String) {
        context.dataStore.edit {
            if (endpoint.isBlank()) it.remove(keyMasqueEndpoint) else it[keyMasqueEndpoint] = endpoint.trim()
        }
    }

    suspend fun setMasqueHttp2(enabled: Boolean) {
        context.dataStore.edit { it[keyMasqueHttp2] = enabled }
    }

    suspend fun setProfiles(profiles: List<Profile>) {
        context.dataStore.edit { prefs ->
            prefs[keyProfilesJson] = serializeJson(profiles)
            // Очищаем legacy-ключ после успешной записи JSON
            prefs.remove(keyProfilesLegacy)
        }
    }

    suspend fun setActiveId(id: String?) {
        context.dataStore.edit {
            if (id == null) it.remove(keyActive) else it[keyActive] = id
        }
    }

    private fun serializeJson(list: List<Profile>): String {
        val array = JSONArray()
        for (p in list) {
            val obj = JSONObject()
            obj.put("id", p.id)
            obj.put("name", p.name)
            obj.put("source", p.source)
            obj.put("text", p.text)
            array.put(obj)
        }
        return array.toString()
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

    /**
     * Десериализация старого формата:
     * Записи разделены '\u0002', поля внутри записи — '\u0001',
     * переводы строк внутри конфига — '\u0003'.
     */
    private fun deserializeLegacy(legacy: String): List<Profile> {
        return runCatching {
            val records = legacy.split('\u0002')
            records.mapNotNull { rec ->
                val parts = rec.split('\u0001')
                if (parts.size < 4) return@mapNotNull null
                val config = parts[3].replace('\u0003', '\n')
                Profile(
                    id = parts[0],
                    name = parts[1],
                    source = parts[2],
                    text = config,
                )
            }
        }.getOrDefault(emptyList())
    }
}
