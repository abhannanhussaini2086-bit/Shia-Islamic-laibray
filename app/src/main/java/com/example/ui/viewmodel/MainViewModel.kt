package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AdminUserRecordEntity
import com.example.data.local.AhkamEntity
import com.example.data.local.AnnouncementEntity
import com.example.data.local.BookChapterEntity
import com.example.data.local.BookEntity
import com.example.data.local.CategoryEntity
import com.example.data.local.DuaEntity
import com.example.data.local.HadithEntity
import com.example.data.local.HistoryEntryEntity
import com.example.data.local.QuranAyahEntity
import com.example.data.local.QuranSurahEntity
import com.example.data.local.ShiaLibraryDatabase
import com.example.data.local.UserPreferences
import com.example.data.local.UserPreferencesDataStore
import com.example.data.local.ZiyaratEntity
import com.example.data.repository.ShiaLibraryRepository
import com.example.model.AppLanguage
import com.example.model.ThemeMode
import com.example.tools.AudioPlaybackManager
import com.example.tools.AudioPlaybackState
import com.example.tools.IslamicCalendarCalculator
import com.example.tools.PrayerTimesCalculator
import com.example.tools.ShiaPrayerTimes
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.TimeZone

data class GlobalSearchResults(
    val query: String = "",
    val duas: List<DuaEntity> = emptyList(),
    val ziyarats: List<ZiyaratEntity> = emptyList(),
    val hadiths: List<HadithEntity> = emptyList(),
    val ahkam: List<AhkamEntity> = emptyList(),
    val ayahs: List<QuranAyahEntity> = emptyList(),
    val bookChapters: List<BookChapterEntity> = emptyList()
) {
    val totalCount: Int
        get() = duas.size + ziyarats.size + hadiths.size + ahkam.size + ayahs.size + bookChapters.size
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val database = ShiaLibraryDatabase.getInstance(application)
    private val prefsStore = UserPreferencesDataStore(application)
    private val repository = ShiaLibraryRepository(database.dao(), prefsStore)
    val audioManager = AudioPlaybackManager(application)

    val preferences: StateFlow<UserPreferences> = repository.userPreferences
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserPreferences())

    val categories: StateFlow<List<CategoryEntity>> = repository.categories
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val duas: StateFlow<List<DuaEntity>> = repository.duas
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val ziyarats: StateFlow<List<ZiyaratEntity>> = repository.ziyarats
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val hadiths: StateFlow<List<HadithEntity>> = repository.hadiths
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val ahkam: StateFlow<List<AhkamEntity>> = repository.ahkam
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val books: StateFlow<List<BookEntity>> = repository.books
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allBookChapters: StateFlow<List<BookChapterEntity>> = repository.allBookChapters
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val surahs: StateFlow<List<QuranSurahEntity>> = repository.surahs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val announcements: StateFlow<List<AnnouncementEntity>> = repository.announcements
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val history: StateFlow<List<HistoryEntryEntity>> = repository.history
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val adminUsers: StateFlow<List<AdminUserRecordEntity>> = repository.adminUsers
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedDuas: StateFlow<List<DuaEntity>> = repository.savedDuas
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val savedZiyarats: StateFlow<List<ZiyaratEntity>> = repository.savedZiyarats
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val savedHadiths: StateFlow<List<HadithEntity>> = repository.savedHadiths
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val savedAhkam: StateFlow<List<AhkamEntity>> = repository.savedAhkam
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val savedBookChapters: StateFlow<List<BookChapterEntity>> = repository.savedBookChapters
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val savedAyahs: StateFlow<List<QuranAyahEntity>> = repository.savedAyahs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val audioState: StateFlow<AudioPlaybackState> = audioManager.state

    val prayerTimes: StateFlow<ShiaPrayerTimes> = preferences.map { pref ->
        val customLat = pref.customLat
        val customLon = pref.customLon
        if (customLat != null && customLon != null) {
            PrayerTimesCalculator.calculateJafariPrayerTimes(
                latitude = customLat,
                longitude = customLon,
                locationLabel = pref.customLocationName ?: "Current Location",
                timeZone = TimeZone.getDefault()
            )
        } else {
            val city = PrayerTimesCalculator.findCity(pref.selectedCityId)
            val label = when (pref.language) {
                AppLanguage.BANGLA -> city.nameBn
                AppLanguage.ARABIC -> city.nameAr
                AppLanguage.ENGLISH -> city.nameEn
            }
            PrayerTimesCalculator.calculateJafariPrayerTimes(
                latitude = city.latitude,
                longitude = city.longitude,
                locationLabel = label,
                timeZone = TimeZone.getTimeZone(city.timeZoneId)
            )
        }
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        PrayerTimesCalculator.calculateJafariPrayerTimes(23.8103, 90.4125, "ঢাকা, বাংলাদেশ", TimeZone.getTimeZone("Asia/Dhaka"))
    )

    val todayHijri = IslamicCalendarCalculator.todayHijri()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val globalSearchResults: StateFlow<GlobalSearchResults> = _searchQuery
        .flatMapLatest { raw ->
            val q = raw.trim()
            if (q.isEmpty()) {
                flowOf(GlobalSearchResults())
            } else {
                combine(
                    repository.searchDuas(q),
                    repository.searchZiyarats(q),
                    repository.searchHadiths(q),
                    repository.searchAhkam(q),
                    repository.searchQuranAyahs(q),
                    repository.searchBookChapters(q)
                ) { array ->
                    @Suppress("UNCHECKED_CAST")
                    GlobalSearchResults(
                        query = q,
                        duas = array[0] as List<DuaEntity>,
                        ziyarats = array[1] as List<ZiyaratEntity>,
                        hadiths = array[2] as List<HadithEntity>,
                        ahkam = array[3] as List<AhkamEntity>,
                        ayahs = array[4] as List<QuranAyahEntity>,
                        bookChapters = array[5] as List<BookChapterEntity>
                    )
                }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), GlobalSearchResults())

    private val _quranLoadState = MutableStateFlow<String?>(null)
    val quranLoadState: StateFlow<String?> = _quranLoadState.asStateFlow()

    private val _adminStatusMessage = MutableStateFlow<String?>(null)
    val adminStatusMessage: StateFlow<String?> = _adminStatusMessage.asStateFlow()

    private val _exportedBackupJson = MutableStateFlow<String?>(null)
    val exportedBackupJson: StateFlow<String?> = _exportedBackupJson.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun observeBookChapters(bookId: String): Flow<List<BookChapterEntity>> =
        repository.observeChaptersForBook(bookId)

    fun observeSurahAyahs(surahNumber: Int): Flow<List<QuranAyahEntity>> =
        repository.observeAyahsForSurah(surahNumber)

    fun observeJuzAyahs(juzNumber: Int): Flow<List<QuranAyahEntity>> =
        repository.observeAyahsForJuz(juzNumber)

    fun loadSurahContent(surahNumber: Int, forceRefresh: Boolean = false) {
        viewModelScope.launch {
            _quranLoadState.value = "LOADING"
            val result = repository.fetchAndCacheSurahIfNeeded(surahNumber, forceRefresh)
            _quranLoadState.value = result.fold(
                onSuccess = { null },
                onFailure = { it.localizedMessage ?: "Offline — connect to internet once to cache this Surah." }
            )
        }
    }

    fun clearQuranLoadMessage() {
        _quranLoadState.value = null
    }

    // Preferences
    fun setLanguage(lang: AppLanguage) = viewModelScope.launch { repository.setLanguage(lang) }
    fun setThemeMode(mode: ThemeMode) = viewModelScope.launch { repository.setThemeMode(mode) }
    fun setFontSize(sizeSp: Float) = viewModelScope.launch { repository.setFontSize(sizeSp) }
    fun setSelectedMarja(marjaId: String) = viewModelScope.launch { repository.setSelectedMarja(marjaId) }
    fun setCity(cityId: String) = viewModelScope.launch { repository.setCity(cityId) }
    fun setCustomLocation(lat: Double, lon: Double, label: String) =
        viewModelScope.launch { repository.setCustomLocation(lat, lon, label) }

    fun saveTasbih(count: Int, target: Int, phraseIndex: Int) =
        viewModelScope.launch { repository.saveTasbih(count, target, phraseIndex) }

    fun setLastQuranPosition(surah: Int, ayah: Int) =
        viewModelScope.launch { repository.setLastQuranPosition(surah, ayah) }

    // Bookmarks / Favorites / History
    fun toggleDuaFavorite(id: String, value: Boolean) = viewModelScope.launch { repository.toggleDuaFavorite(id, value) }
    fun toggleDuaBookmark(id: String, value: Boolean) = viewModelScope.launch { repository.toggleDuaBookmark(id, value) }
    fun toggleDuaOffline(id: String, value: Boolean) = viewModelScope.launch { repository.toggleDuaOffline(id, value) }

    fun toggleZiyaratFavorite(id: String, value: Boolean) = viewModelScope.launch { repository.toggleZiyaratFavorite(id, value) }
    fun toggleZiyaratBookmark(id: String, value: Boolean) = viewModelScope.launch { repository.toggleZiyaratBookmark(id, value) }

    fun toggleHadithFavorite(id: String, value: Boolean) = viewModelScope.launch { repository.toggleHadithFavorite(id, value) }
    fun toggleHadithBookmark(id: String, value: Boolean) = viewModelScope.launch { repository.toggleHadithBookmark(id, value) }

    fun toggleAhkamFavorite(id: String, value: Boolean) = viewModelScope.launch { repository.toggleAhkamFavorite(id, value) }
    fun toggleAhkamBookmark(id: String, value: Boolean) = viewModelScope.launch { repository.toggleAhkamBookmark(id, value) }

    fun toggleBookOffline(bookId: String, value: Boolean) = viewModelScope.launch { repository.toggleBookOffline(bookId, value) }
    fun updateBookLastRead(bookId: String, order: Int) = viewModelScope.launch { repository.updateBookLastRead(bookId, order) }
    fun toggleChapterBookmark(id: String, value: Boolean) = viewModelScope.launch { repository.toggleChapterBookmark(id, value) }
    fun toggleChapterFavorite(id: String, value: Boolean) = viewModelScope.launch { repository.toggleChapterFavorite(id, value) }

    fun toggleAyahBookmark(id: String, value: Boolean) = viewModelScope.launch { repository.toggleAyahBookmark(id, value) }
    fun toggleAyahFavorite(id: String, value: Boolean) = viewModelScope.launch { repository.toggleAyahFavorite(id, value) }

    fun recordHistory(type: String, id: String, titleBn: String, titleAr: String, titleEn: String, subtitle: String) {
        viewModelScope.launch { repository.recordHistory(type, id, titleBn, titleAr, titleEn, subtitle) }
    }

    fun clearHistory() = viewModelScope.launch { repository.clearHistory() }

    // Audio Controls
    fun playOrToggleAudio(itemId: String, title: String, audioUrl: String, arabicText: String) {
        audioManager.playOrToggle(itemId, title, audioUrl, arabicText)
    }

    fun pauseAudio() = audioManager.pause()
    fun toggleRepeatAudio() = audioManager.toggleRepeat()
    fun stopAudio() = audioManager.stop()

    // Admin Panel Actions
    fun verifyAdminPasscode(pin: String): Boolean {
        val valid = pin == preferences.value.adminPasscode
        if (valid) {
            viewModelScope.launch { repository.setAdminAuthenticated(true) }
            _adminStatusMessage.value = null
        } else {
            _adminStatusMessage.value = "Incorrect passcode."
        }
        return valid
    }

    fun lockAdmin() = viewModelScope.launch { repository.setAdminAuthenticated(false) }

    fun changeAdminPasscode(newPin: String) {
        if (newPin.length < 4) {
            _adminStatusMessage.value = "Passcode must be at least 4 characters."
            return
        }
        viewModelScope.launch {
            repository.updateAdminPasscode(newPin)
            _adminStatusMessage.value = "Admin passcode updated."
        }
    }

    fun upsertDua(item: DuaEntity) = viewModelScope.launch {
        repository.upsertDua(item)
        _adminStatusMessage.value = "Dua saved: ${item.titleEn}"
    }

    fun deleteDua(id: String) = viewModelScope.launch {
        repository.deleteDua(id)
        _adminStatusMessage.value = "Dua deleted."
    }

    fun upsertZiyarat(item: ZiyaratEntity) = viewModelScope.launch {
        repository.upsertZiyarat(item)
        _adminStatusMessage.value = "Ziyarat saved: ${item.titleEn}"
    }

    fun deleteZiyarat(id: String) = viewModelScope.launch {
        repository.deleteZiyarat(id)
        _adminStatusMessage.value = "Ziyarat deleted."
    }

    fun upsertHadith(item: HadithEntity) = viewModelScope.launch {
        repository.upsertHadith(item)
        _adminStatusMessage.value = "Hadith saved."
    }

    fun deleteHadith(id: String) = viewModelScope.launch {
        repository.deleteHadith(id)
        _adminStatusMessage.value = "Hadith deleted."
    }

    fun upsertBook(book: BookEntity, chapter: BookChapterEntity?) = viewModelScope.launch {
        repository.upsertBook(book)
        if (chapter != null) repository.upsertBookChapter(chapter)
        _adminStatusMessage.value = "Book saved: ${book.titleEn}"
    }

    fun deleteBook(id: String) = viewModelScope.launch {
        repository.deleteBook(id)
        _adminStatusMessage.value = "Book deleted."
    }

    fun upsertCategory(cat: CategoryEntity) = viewModelScope.launch {
        repository.upsertCategory(cat)
        _adminStatusMessage.value = "Category saved: ${cat.titleEn}"
    }

    fun deleteCategory(id: String) = viewModelScope.launch {
        repository.deleteCategory(id)
        _adminStatusMessage.value = "Category deleted."
    }

    fun upsertAnnouncement(ann: AnnouncementEntity) = viewModelScope.launch {
        repository.upsertAnnouncement(ann)
        _adminStatusMessage.value = "Announcement published."
    }

    fun deleteAnnouncement(id: String) = viewModelScope.launch {
        repository.deleteAnnouncement(id)
        _adminStatusMessage.value = "Announcement deleted."
    }

    fun upsertAdminUser(user: AdminUserRecordEntity) = viewModelScope.launch {
        repository.upsertAdminUser(user)
        _adminStatusMessage.value = "User updated: ${user.displayName}"
    }

    fun deleteAdminUser(id: String) = viewModelScope.launch {
        repository.deleteAdminUser(id)
        _adminStatusMessage.value = "User removed."
    }

    fun exportBackup() {
        viewModelScope.launch {
            val json = repository.exportDatabaseBackupJson()
            _exportedBackupJson.value = json
            _adminStatusMessage.value = "Database backup generated (${json.length} chars)."
        }
    }

    fun importBackup(json: String) {
        viewModelScope.launch {
            val res = repository.importDatabaseBackupJson(json)
            _adminStatusMessage.value = res.fold(
                onSuccess = { count -> "Restored/merged $count records from backup JSON." },
                onFailure = { "Import failed: ${it.localizedMessage}" }
            )
        }
    }

    fun syncRemotePack(url: String) {
        viewModelScope.launch {
            repository.setRemoteUpdateUrl(url)
            val res = repository.syncRemoteContentPack(url)
            _adminStatusMessage.value = res.fold(
                onSuccess = { count -> "Synced $count records from remote update pack." },
                onFailure = { "Sync failed: ${it.localizedMessage}" }
            )
        }
    }

    fun clearAdminStatus() {
        _adminStatusMessage.value = null
    }

    fun clearExportedBackup() {
        _exportedBackupJson.value = null
    }

    override fun onCleared() {
        super.onCleared()
        audioManager.release()
    }
}
