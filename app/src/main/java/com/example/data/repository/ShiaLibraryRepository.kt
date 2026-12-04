package com.example.data.repository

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
import com.example.data.local.ShiaLibraryDao
import com.example.data.local.UserPreferences
import com.example.data.local.UserPreferencesDataStore
import com.example.data.local.ZiyaratEntity
import com.example.data.remote.LibraryBackupPayload
import com.example.data.remote.NetworkModule
import com.example.data.remote.QuranApiService
import com.example.data.seed.AhkamSeedData
import com.example.data.seed.BooksSeedData
import com.example.data.seed.CategorySeedData
import com.example.data.seed.DuaSeedData
import com.example.data.seed.HadithSeedData
import com.example.data.seed.QuranSeedData
import com.example.data.seed.ZiyaratSeedData
import com.example.model.AppLanguage
import com.example.model.ThemeMode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class ShiaLibraryRepository(
    private val dao: ShiaLibraryDao,
    private val prefs: UserPreferencesDataStore,
    private val quranApi: QuranApiService = NetworkModule.quranApiService
) {
    val userPreferences: Flow<UserPreferences> = prefs.preferences

    val categories: Flow<List<CategoryEntity>> = dao.observeAllCategories()
    val duas: Flow<List<DuaEntity>> = dao.observeAllDuas()
    val ziyarats: Flow<List<ZiyaratEntity>> = dao.observeAllZiyarats()
    val hadiths: Flow<List<HadithEntity>> = dao.observeAllHadiths()
    val ahkam: Flow<List<AhkamEntity>> = dao.observeAllAhkam()
    val books: Flow<List<BookEntity>> = dao.observeAllBooks()
    val allBookChapters: Flow<List<BookChapterEntity>> = dao.observeAllChapters()
    val surahs: Flow<List<QuranSurahEntity>> = dao.observeAllSurahs()
    val announcements: Flow<List<AnnouncementEntity>> = dao.observeAnnouncements()
    val history: Flow<List<HistoryEntryEntity>> = dao.observeHistory()
    val adminUsers: Flow<List<AdminUserRecordEntity>> = dao.observeAdminUsers()

    val savedDuas: Flow<List<DuaEntity>> = dao.observeSavedDuas()
    val savedZiyarats: Flow<List<ZiyaratEntity>> = dao.observeSavedZiyarats()
    val savedHadiths: Flow<List<HadithEntity>> = dao.observeSavedHadiths()
    val savedAhkam: Flow<List<AhkamEntity>> = dao.observeSavedAhkam()
    val savedBookChapters: Flow<List<BookChapterEntity>> = dao.observeSavedBookChapters()
    val savedAyahs: Flow<List<QuranAyahEntity>> = dao.observeSavedAyahs()

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        if (dao.countDuas() == 0) {
            dao.insertCategories(CategorySeedData.categories)
            dao.insertAnnouncements(CategorySeedData.announcements)
            CategorySeedData.initialAdminUsers.forEach { dao.upsertAdminUser(it) }
            dao.insertDuas(DuaSeedData.duas)
            dao.insertZiyarats(ZiyaratSeedData.ziyarats)
            dao.insertHadiths(HadithSeedData.hadiths)
            dao.insertAhkam(AhkamSeedData.rulings)
            dao.insertBooks(BooksSeedData.books)
            dao.insertBookChapters(BooksSeedData.chapters)
            dao.insertSurahs(QuranSeedData.surahs)
            dao.insertAyahs(QuranSeedData.prebundledAyahs)
        }
    }

    fun observeChaptersForBook(bookId: String): Flow<List<BookChapterEntity>> =
        dao.observeChaptersForBook(bookId)

    fun observeAyahsForSurah(surahNumber: Int): Flow<List<QuranAyahEntity>> =
        dao.observeAyahsForSurah(surahNumber)

    fun observeAyahsForJuz(juzNumber: Int): Flow<List<QuranAyahEntity>> =
        dao.observeAyahsForJuz(juzNumber)

    suspend fun fetchAndCacheSurahIfNeeded(surahNumber: Int, forceRefresh: Boolean = false): Result<Unit> =
        withContext(Dispatchers.IO) {
            runCatching {
                val cachedCount = dao.countAyahsInSurah(surahNumber)
                if (cachedCount > 0 && !forceRefresh) return@runCatching
                val response = quranApi.getSurahEditions(surahNumber)
                if (response.data.size >= 3) {
                    val ar = response.data[0].ayahs
                    val bn = response.data[1].ayahs
                    val en = response.data[2].ayahs
                    val ayahs = ar.indices.map { i ->
                        val a = ar[i]
                        QuranAyahEntity(
                            id = "${surahNumber}_${a.numberInSurah}",
                            surahNumber = surahNumber,
                            ayahNumber = a.numberInSurah,
                            globalAyahNumber = a.number,
                            juzNumber = a.juz,
                            arabicText = a.text,
                            translationBn = bn.getOrNull(i)?.text ?: "",
                            translationEn = en.getOrNull(i)?.text ?: "",
                            audioUrl = "https://cdn.islamic.network/quran/audio/128/ar.alafasy/${a.number}.mp3"
                        )
                    }
                    dao.insertAyahs(ayahs)
                    dao.updateSurahOffline(surahNumber, true)
                } else {
                    error("Incomplete Quran API response")
                }
            }
        }

    // Search
    fun searchDuas(q: String) = dao.searchDuas(q)
    fun searchZiyarats(q: String) = dao.searchZiyarats(q)
    fun searchHadiths(q: String) = dao.searchHadiths(q)
    fun searchAhkam(q: String) = dao.searchAhkam(q)
    fun searchQuranAyahs(q: String) = dao.searchQuranAyahs(q)
    fun searchBookChapters(q: String) = dao.searchBookChapters(q)

    // Preferences
    suspend fun setLanguage(language: AppLanguage) = prefs.setLanguage(language)
    suspend fun setThemeMode(mode: ThemeMode) = prefs.setThemeMode(mode)
    suspend fun setFontSize(sizeSp: Float) = prefs.setFontSize(sizeSp)
    suspend fun setSelectedMarja(marjaId: String) = prefs.setSelectedMarja(marjaId)
    suspend fun setCity(cityId: String) = prefs.setCity(cityId)
    suspend fun setCustomLocation(lat: Double, lon: Double, label: String) = prefs.setCustomLocation(lat, lon, label)
    suspend fun saveTasbih(count: Int, target: Int, phraseIndex: Int) = prefs.saveTasbih(count, target, phraseIndex)
    suspend fun setLastQuranPosition(surah: Int, ayah: Int) {
        prefs.setLastQuranPosition(surah, ayah)
        dao.updateSurahLastRead(surah, ayah)
    }

    // Bookmarks / Favorites / Offline / History
    suspend fun toggleDuaFavorite(id: String, value: Boolean) = dao.updateDuaFavorite(id, value)
    suspend fun toggleDuaBookmark(id: String, value: Boolean) = dao.updateDuaBookmark(id, value)
    suspend fun toggleDuaOffline(id: String, value: Boolean) = dao.updateDuaOffline(id, value)

    suspend fun toggleZiyaratFavorite(id: String, value: Boolean) = dao.updateZiyaratFavorite(id, value)
    suspend fun toggleZiyaratBookmark(id: String, value: Boolean) = dao.updateZiyaratBookmark(id, value)

    suspend fun toggleHadithFavorite(id: String, value: Boolean) = dao.updateHadithFavorite(id, value)
    suspend fun toggleHadithBookmark(id: String, value: Boolean) = dao.updateHadithBookmark(id, value)

    suspend fun toggleAhkamFavorite(id: String, value: Boolean) = dao.updateAhkamFavorite(id, value)
    suspend fun toggleAhkamBookmark(id: String, value: Boolean) = dao.updateAhkamBookmark(id, value)

    suspend fun toggleBookOffline(bookId: String, value: Boolean) = dao.updateBookOffline(bookId, value)
    suspend fun updateBookLastRead(bookId: String, chapterOrder: Int) = dao.updateBookLastReadChapter(bookId, chapterOrder)
    suspend fun toggleChapterBookmark(id: String, value: Boolean) = dao.updateChapterBookmark(id, value)
    suspend fun toggleChapterFavorite(id: String, value: Boolean) = dao.updateChapterFavorite(id, value)

    suspend fun toggleAyahBookmark(id: String, value: Boolean) = dao.updateAyahBookmark(id, value)
    suspend fun toggleAyahFavorite(id: String, value: Boolean) = dao.updateAyahFavorite(id, value)

    suspend fun recordHistory(
        itemType: String,
        itemId: String,
        titleBn: String,
        titleAr: String,
        titleEn: String,
        subtitle: String
    ) {
        dao.upsertHistory(
            HistoryEntryEntity(
                id = "${itemType}_${itemId}",
                itemType = itemType,
                itemId = itemId,
                titleBn = titleBn,
                titleAr = titleAr,
                titleEn = titleEn,
                subtitle = subtitle,
                viewedAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun clearHistory() = dao.clearHistory()

    // Admin Auth & CRUD
    suspend fun setAdminAuthenticated(authenticated: Boolean) = prefs.setAdminAuthenticated(authenticated)
    suspend fun updateAdminPasscode(passcode: String) = prefs.updateAdminPasscode(passcode)
    suspend fun setRemoteUpdateUrl(url: String) = prefs.setRemoteUpdateUrl(url)

    suspend fun upsertDua(item: DuaEntity) = dao.upsertDua(item)
    suspend fun deleteDua(id: String) = dao.deleteDua(id)

    suspend fun upsertZiyarat(item: ZiyaratEntity) = dao.upsertZiyarat(item)
    suspend fun deleteZiyarat(id: String) = dao.deleteZiyarat(id)

    suspend fun upsertHadith(item: HadithEntity) = dao.upsertHadith(item)
    suspend fun deleteHadith(id: String) = dao.deleteHadith(id)

    suspend fun upsertAhkam(item: AhkamEntity) = dao.upsertAhkam(item)
    suspend fun deleteAhkam(id: String) = dao.deleteAhkam(id)

    suspend fun upsertBook(book: BookEntity) = dao.upsertBook(book)
    suspend fun deleteBook(id: String) = dao.deleteBook(id)
    suspend fun upsertBookChapter(chapter: BookChapterEntity) = dao.upsertBookChapter(chapter)

    suspend fun upsertCategory(category: CategoryEntity) = dao.upsertCategory(category)
    suspend fun deleteCategory(id: String) = dao.deleteCategory(id)

    suspend fun upsertAnnouncement(announcement: AnnouncementEntity) = dao.upsertAnnouncement(announcement)
    suspend fun deleteAnnouncement(id: String) = dao.deleteAnnouncement(id)

    suspend fun upsertAdminUser(user: AdminUserRecordEntity) = dao.upsertAdminUser(user)
    suspend fun deleteAdminUser(id: String) = dao.deleteAdminUser(id)

    // Database JSON Backup & OTA Content Pack Sync
    suspend fun exportDatabaseBackupJson(): String = withContext(Dispatchers.IO) {
        val payload = LibraryBackupPayload(
            categories = dao.getAllCategoriesSnapshot(),
            duas = dao.getAllDuasSnapshot(),
            ziyarats = dao.getAllZiyaratsSnapshot(),
            hadiths = dao.getAllHadithsSnapshot(),
            ahkam = dao.getAllAhkamSnapshot(),
            books = dao.getAllBooksSnapshot(),
            bookChapters = dao.getAllBookChaptersSnapshot(),
            announcements = dao.getAllAnnouncementsSnapshot()
        )
        NetworkModule.moshi.adapter(LibraryBackupPayload::class.java).indent("  ").toJson(payload)
    }

    suspend fun importDatabaseBackupJson(json: String): Result<Int> = withContext(Dispatchers.IO) {
        runCatching {
            val adapter = NetworkModule.moshi.adapter(LibraryBackupPayload::class.java)
            val payload = adapter.fromJson(json) ?: error("Invalid backup JSON format")
            dao.restoreFromBackup(
                categories = payload.categories,
                duas = payload.duas,
                ziyarats = payload.ziyarats,
                hadiths = payload.hadiths,
                ahkam = payload.ahkam,
                books = payload.books,
                chapters = payload.bookChapters,
                announcements = payload.announcements
            )
            payload.duas.size + payload.ziyarats.size + payload.hadiths.size +
                payload.ahkam.size + payload.books.size + payload.bookChapters.size
        }
    }

    suspend fun syncRemoteContentPack(url: String): Result<Int> = withContext(Dispatchers.IO) {
        runCatching {
            val raw = quranApi.fetchRemoteContentPack(url).string()
            importDatabaseBackupJson(raw).getOrThrow()
        }
    }
}
