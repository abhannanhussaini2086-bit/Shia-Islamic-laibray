package com.example.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "shia_library_prefs")

data class UserPreferences(
    val language: AppLanguage = AppLanguage.BANGLA,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val fontSizeSp: Float = 18f,
    val selectedMarjaId: String = "sistani",
    val selectedCityId: String = "dhaka",
    val customLat: Double? = null,
    val customLon: Double? = null,
    val customLocationName: String? = null,
    val tasbihCount: Int = 0,
    val tasbihTarget: Int = 34,
    val tasbihPhraseIndex: Int = 0,
    val lastQuranSurah: Int = 1,
    val lastQuranAyah: Int = 1,
    val adminPasscode: String = "1414",
    val isAdminAuthenticated: Boolean = false,
    val remoteUpdateUrl: String = ""
)

class UserPreferencesDataStore(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("language")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val FONT_SIZE = floatPreferencesKey("font_size_sp")
        val MARJA_ID = stringPreferencesKey("selected_marja_id")
        val CITY_ID = stringPreferencesKey("selected_city_id")
        val CUSTOM_LAT = stringPreferencesKey("custom_lat")
        val CUSTOM_LON = stringPreferencesKey("custom_lon")
        val CUSTOM_LOC_NAME = stringPreferencesKey("custom_loc_name")
        val TASBIH_COUNT = intPreferencesKey("tasbih_count")
        val TASBIH_TARGET = intPreferencesKey("tasbih_target")
        val TASBIH_PHRASE = intPreferencesKey("tasbih_phrase_index")
        val LAST_QURAN_SURAH = intPreferencesKey("last_quran_surah")
        val LAST_QURAN_AYAH = intPreferencesKey("last_quran_ayah")
        val ADMIN_PASSCODE = stringPreferencesKey("admin_passcode")
        val ADMIN_AUTH = booleanPreferencesKey("admin_authenticated")
        val REMOTE_UPDATE_URL = stringPreferencesKey("remote_update_url")
    }

    val preferences: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        UserPreferences(
            language = AppLanguage.fromCode(prefs[Keys.LANGUAGE]),
            themeMode = ThemeMode.fromKey(prefs[Keys.THEME_MODE]),
            fontSizeSp = prefs[Keys.FONT_SIZE] ?: 18f,
            selectedMarjaId = prefs[Keys.MARJA_ID] ?: "sistani",
            selectedCityId = prefs[Keys.CITY_ID] ?: "dhaka",
            customLat = prefs[Keys.CUSTOM_LAT]?.toDoubleOrNull(),
            customLon = prefs[Keys.CUSTOM_LON]?.toDoubleOrNull(),
            customLocationName = prefs[Keys.CUSTOM_LOC_NAME],
            tasbihCount = prefs[Keys.TASBIH_COUNT] ?: 0,
            tasbihTarget = prefs[Keys.TASBIH_TARGET] ?: 34,
            tasbihPhraseIndex = prefs[Keys.TASBIH_PHRASE] ?: 0,
            lastQuranSurah = prefs[Keys.LAST_QURAN_SURAH] ?: 1,
            lastQuranAyah = prefs[Keys.LAST_QURAN_AYAH] ?: 1,
            adminPasscode = prefs[Keys.ADMIN_PASSCODE] ?: "1414",
            isAdminAuthenticated = prefs[Keys.ADMIN_AUTH] ?: false,
            remoteUpdateUrl = prefs[Keys.REMOTE_UPDATE_URL] ?: ""
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { it[Keys.LANGUAGE] = language.code }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { it[Keys.THEME_MODE] = mode.key }
    }

    suspend fun setFontSize(sizeSp: Float) {
        context.dataStore.edit { it[Keys.FONT_SIZE] = sizeSp.coerceIn(14f, 30f) }
    }

    suspend fun setSelectedMarja(marjaId: String) {
        context.dataStore.edit { it[Keys.MARJA_ID] = marjaId }
    }

    suspend fun setCity(cityId: String) {
        context.dataStore.edit {
            it[Keys.CITY_ID] = cityId
            it.remove(Keys.CUSTOM_LAT)
            it.remove(Keys.CUSTOM_LON)
            it.remove(Keys.CUSTOM_LOC_NAME)
        }
    }

    suspend fun setCustomLocation(lat: Double, lon: Double, label: String) {
        context.dataStore.edit {
            it[Keys.CUSTOM_LAT] = lat.toString()
            it[Keys.CUSTOM_LON] = lon.toString()
            it[Keys.CUSTOM_LOC_NAME] = label
        }
    }

    suspend fun saveTasbih(count: Int, target: Int, phraseIndex: Int) {
        context.dataStore.edit {
            it[Keys.TASBIH_COUNT] = count
            it[Keys.TASBIH_TARGET] = target
            it[Keys.TASBIH_PHRASE] = phraseIndex
        }
    }

    suspend fun setLastQuranPosition(surah: Int, ayah: Int) {
        context.dataStore.edit {
            it[Keys.LAST_QURAN_SURAH] = surah
            it[Keys.LAST_QURAN_AYAH] = ayah
        }
    }

    suspend fun setAdminAuthenticated(authenticated: Boolean) {
        context.dataStore.edit { it[Keys.ADMIN_AUTH] = authenticated }
    }

    suspend fun updateAdminPasscode(newPasscode: String) {
        context.dataStore.edit { it[Keys.ADMIN_PASSCODE] = newPasscode }
    }

    suspend fun setRemoteUpdateUrl(url: String) {
        context.dataStore.edit { it[Keys.REMOTE_UPDATE_URL] = url }
    }
}
