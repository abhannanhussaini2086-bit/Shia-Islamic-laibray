package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface ShiaLibraryDao {

    // Categories
    @Query("SELECT * FROM categories ORDER BY sortOrder ASC")
    fun observeAllCategories(): Flow<List<CategoryEntity>>

    @Query("SELECT * FROM categories WHERE domain = :domain ORDER BY sortOrder ASC")
    fun observeCategoriesByDomain(domain: String): Flow<List<CategoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategories(items: List<CategoryEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCategory(item: CategoryEntity)

    @Query("DELETE FROM categories WHERE id = :id")
    suspend fun deleteCategory(id: String)

    // Duas
    @Query("SELECT * FROM duas ORDER BY categoryId, titleEn")
    fun observeAllDuas(): Flow<List<DuaEntity>>

    @Query("SELECT * FROM duas WHERE id = :id")
    fun observeDuaById(id: String): Flow<DuaEntity?>

    @Query("SELECT * FROM duas WHERE isFavorite = 1 OR isBookmarked = 1")
    fun observeSavedDuas(): Flow<List<DuaEntity>>

    @Query("SELECT COUNT(*) FROM duas")
    suspend fun countDuas(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDuas(items: List<DuaEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDua(item: DuaEntity)

    @Query("DELETE FROM duas WHERE id = :id")
    suspend fun deleteDua(id: String)

    @Query("UPDATE duas SET isFavorite = :favorite WHERE id = :id")
    suspend fun updateDuaFavorite(id: String, favorite: Boolean)

    @Query("UPDATE duas SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun updateDuaBookmark(id: String, bookmarked: Boolean)

    @Query("UPDATE duas SET isDownloadedOffline = :downloaded WHERE id = :id")
    suspend fun updateDuaOffline(id: String, downloaded: Boolean)

    // Ziyarats
    @Query("SELECT * FROM ziyarats ORDER BY categoryId, titleEn")
    fun observeAllZiyarats(): Flow<List<ZiyaratEntity>>

    @Query("SELECT * FROM ziyarats WHERE id = :id")
    fun observeZiyaratById(id: String): Flow<ZiyaratEntity?>

    @Query("SELECT * FROM ziyarats WHERE isFavorite = 1 OR isBookmarked = 1")
    fun observeSavedZiyarats(): Flow<List<ZiyaratEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertZiyarats(items: List<ZiyaratEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertZiyarat(item: ZiyaratEntity)

    @Query("DELETE FROM ziyarats WHERE id = :id")
    suspend fun deleteZiyarat(id: String)

    @Query("UPDATE ziyarats SET isFavorite = :favorite WHERE id = :id")
    suspend fun updateZiyaratFavorite(id: String, favorite: Boolean)

    @Query("UPDATE ziyarats SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun updateZiyaratBookmark(id: String, bookmarked: Boolean)

    // Hadiths
    @Query("SELECT * FROM hadiths ORDER BY imamId ASC, id ASC")
    fun observeAllHadiths(): Flow<List<HadithEntity>>

    @Query("SELECT * FROM hadiths WHERE imamId = :imamId ORDER BY id ASC")
    fun observeHadithsByImam(imamId: Int): Flow<List<HadithEntity>>

    @Query("SELECT * FROM hadiths WHERE isFavorite = 1 OR isBookmarked = 1")
    fun observeSavedHadiths(): Flow<List<HadithEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHadiths(items: List<HadithEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertHadith(item: HadithEntity)

    @Query("DELETE FROM hadiths WHERE id = :id")
    suspend fun deleteHadith(id: String)

    @Query("UPDATE hadiths SET isFavorite = :favorite WHERE id = :id")
    suspend fun updateHadithFavorite(id: String, favorite: Boolean)

    @Query("UPDATE hadiths SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun updateHadithBookmark(id: String, bookmarked: Boolean)

    // Ahkam
    @Query("SELECT * FROM ahkam_rulings ORDER BY sectionId ASC, id ASC")
    fun observeAllAhkam(): Flow<List<AhkamEntity>>

    @Query("SELECT * FROM ahkam_rulings WHERE isFavorite = 1 OR isBookmarked = 1")
    fun observeSavedAhkam(): Flow<List<AhkamEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAhkam(items: List<AhkamEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAhkam(item: AhkamEntity)

    @Query("DELETE FROM ahkam_rulings WHERE id = :id")
    suspend fun deleteAhkam(id: String)

    @Query("UPDATE ahkam_rulings SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun updateAhkamBookmark(id: String, bookmarked: Boolean)

    @Query("UPDATE ahkam_rulings SET isFavorite = :favorite WHERE id = :id")
    suspend fun updateAhkamFavorite(id: String, favorite: Boolean)

    // Books & Chapters
    @Query("SELECT * FROM books ORDER BY id ASC")
    fun observeAllBooks(): Flow<List<BookEntity>>

    @Query("SELECT * FROM book_chapters WHERE bookId = :bookId ORDER BY chapterOrder ASC")
    fun observeChaptersForBook(bookId: String): Flow<List<BookChapterEntity>>

    @Query("SELECT * FROM book_chapters ORDER BY bookId ASC, chapterOrder ASC")
    fun observeAllChapters(): Flow<List<BookChapterEntity>>

    @Query("SELECT * FROM book_chapters WHERE isBookmarked = 1 OR isFavorite = 1")
    fun observeSavedBookChapters(): Flow<List<BookChapterEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooks(items: List<BookEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBook(item: BookEntity)

    @Query("DELETE FROM books WHERE id = :id")
    suspend fun deleteBook(id: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookChapters(items: List<BookChapterEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBookChapter(item: BookChapterEntity)

    @Query("UPDATE books SET lastReadChapterOrder = :order WHERE id = :bookId")
    suspend fun updateBookLastReadChapter(bookId: String, order: Int)

    @Query("UPDATE books SET isDownloadedOffline = :downloaded WHERE id = :bookId")
    suspend fun updateBookOffline(bookId: String, downloaded: Boolean)

    @Query("UPDATE book_chapters SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun updateChapterBookmark(id: String, bookmarked: Boolean)

    @Query("UPDATE book_chapters SET isFavorite = :favorite WHERE id = :id")
    suspend fun updateChapterFavorite(id: String, favorite: Boolean)

    // Quran
    @Query("SELECT * FROM quran_surahs ORDER BY surahNumber ASC")
    fun observeAllSurahs(): Flow<List<QuranSurahEntity>>

    @Query("SELECT * FROM quran_ayahs WHERE surahNumber = :surahNumber ORDER BY ayahNumber ASC")
    fun observeAyahsForSurah(surahNumber: Int): Flow<List<QuranAyahEntity>>

    @Query("SELECT * FROM quran_ayahs WHERE juzNumber = :juzNumber ORDER BY globalAyahNumber ASC")
    fun observeAyahsForJuz(juzNumber: Int): Flow<List<QuranAyahEntity>>

    @Query("SELECT * FROM quran_ayahs WHERE isBookmarked = 1 OR isFavorite = 1")
    fun observeSavedAyahs(): Flow<List<QuranAyahEntity>>

    @Query("SELECT COUNT(*) FROM quran_ayahs WHERE surahNumber = :surahNumber")
    suspend fun countAyahsInSurah(surahNumber: Int): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSurahs(items: List<QuranSurahEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAyahs(items: List<QuranAyahEntity>)

    @Query("UPDATE quran_surahs SET isDownloadedOffline = :downloaded WHERE surahNumber = :surahNumber")
    suspend fun updateSurahOffline(surahNumber: Int, downloaded: Boolean)

    @Query("UPDATE quran_surahs SET lastReadAyah = :ayahNumber WHERE surahNumber = :surahNumber")
    suspend fun updateSurahLastRead(surahNumber: Int, ayahNumber: Int)

    @Query("UPDATE quran_ayahs SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun updateAyahBookmark(id: String, bookmarked: Boolean)

    @Query("UPDATE quran_ayahs SET isFavorite = :favorite WHERE id = :id")
    suspend fun updateAyahFavorite(id: String, favorite: Boolean)

    // Multilingual Search Queries (Bangla, Arabic, English)
    @Query("""
        SELECT * FROM duas WHERE
        titleBn LIKE '%' || :q || '%' OR titleAr LIKE '%' || :q || '%' OR titleEn LIKE '%' || :q || '%'
        OR arabicText LIKE '%' || :q || '%' OR banglaPronunciation LIKE '%' || :q || '%'
        OR translationBn LIKE '%' || :q || '%' OR translationEn LIKE '%' || :q || '%'
    """)
    fun searchDuas(q: String): Flow<List<DuaEntity>>

    @Query("""
        SELECT * FROM ziyarats WHERE
        titleBn LIKE '%' || :q || '%' OR titleAr LIKE '%' || :q || '%' OR titleEn LIKE '%' || :q || '%'
        OR personalityBn LIKE '%' || :q || '%' OR personalityEn LIKE '%' || :q || '%'
        OR arabicText LIKE '%' || :q || '%' OR banglaPronunciation LIKE '%' || :q || '%'
        OR translationBn LIKE '%' || :q || '%' OR translationEn LIKE '%' || :q || '%'
    """)
    fun searchZiyarats(q: String): Flow<List<ZiyaratEntity>>

    @Query("""
        SELECT * FROM hadiths WHERE
        narratorBn LIKE '%' || :q || '%' OR narratorAr LIKE '%' || :q || '%' OR narratorEn LIKE '%' || :q || '%'
        OR arabicText LIKE '%' || :q || '%' OR translationBn LIKE '%' || :q || '%' OR translationEn LIKE '%' || :q || '%'
        OR sourceBook LIKE '%' || :q || '%'
    """)
    fun searchHadiths(q: String): Flow<List<HadithEntity>>

    @Query("""
        SELECT * FROM ahkam_rulings WHERE
        titleBn LIKE '%' || :q || '%' OR titleAr LIKE '%' || :q || '%' OR titleEn LIKE '%' || :q || '%'
        OR rulingBn LIKE '%' || :q || '%' OR rulingAr LIKE '%' || :q || '%' OR rulingEn LIKE '%' || :q || '%'
        OR sourceReference LIKE '%' || :q || '%'
    """)
    fun searchAhkam(q: String): Flow<List<AhkamEntity>>

    @Query("""
        SELECT * FROM quran_ayahs WHERE
        arabicText LIKE '%' || :q || '%' OR translationBn LIKE '%' || :q || '%' OR translationEn LIKE '%' || :q || '%'
        LIMIT 60
    """)
    fun searchQuranAyahs(q: String): Flow<List<QuranAyahEntity>>

    @Query("""
        SELECT * FROM book_chapters WHERE
        titleBn LIKE '%' || :q || '%' OR titleAr LIKE '%' || :q || '%' OR titleEn LIKE '%' || :q || '%'
        OR contentAr LIKE '%' || :q || '%' OR contentBn LIKE '%' || :q || '%' OR contentEn LIKE '%' || :q || '%'
        LIMIT 50
    """)
    fun searchBookChapters(q: String): Flow<List<BookChapterEntity>>

    // Announcements
    @Query("SELECT * FROM announcements ORDER BY isPinned DESC, createdAtMillis DESC")
    fun observeAnnouncements(): Flow<List<AnnouncementEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnnouncements(items: List<AnnouncementEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAnnouncement(item: AnnouncementEntity)

    @Query("DELETE FROM announcements WHERE id = :id")
    suspend fun deleteAnnouncement(id: String)

    // Reading History
    @Query("SELECT * FROM history_entries ORDER BY viewedAtMillis DESC LIMIT 60")
    fun observeHistory(): Flow<List<HistoryEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertHistory(entry: HistoryEntryEntity)

    @Query("DELETE FROM history_entries")
    suspend fun clearHistory()

    // Admin User Records
    @Query("SELECT * FROM admin_users ORDER BY createdAtMillis DESC")
    fun observeAdminUsers(): Flow<List<AdminUserRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAdminUser(user: AdminUserRecordEntity)

    @Query("DELETE FROM admin_users WHERE id = :id")
    suspend fun deleteAdminUser(id: String)

    // Snapshot export helpers (one-shot suspend)
    @Query("SELECT * FROM duas")
    suspend fun getAllDuasSnapshot(): List<DuaEntity>

    @Query("SELECT * FROM ziyarats")
    suspend fun getAllZiyaratsSnapshot(): List<ZiyaratEntity>

    @Query("SELECT * FROM hadiths")
    suspend fun getAllHadithsSnapshot(): List<HadithEntity>

    @Query("SELECT * FROM ahkam_rulings")
    suspend fun getAllAhkamSnapshot(): List<AhkamEntity>

    @Query("SELECT * FROM books")
    suspend fun getAllBooksSnapshot(): List<BookEntity>

    @Query("SELECT * FROM book_chapters")
    suspend fun getAllBookChaptersSnapshot(): List<BookChapterEntity>

    @Query("SELECT * FROM categories")
    suspend fun getAllCategoriesSnapshot(): List<CategoryEntity>

    @Query("SELECT * FROM announcements")
    suspend fun getAllAnnouncementsSnapshot(): List<AnnouncementEntity>

    @Query("SELECT * FROM admin_users")
    suspend fun getAllAdminUsersSnapshot(): List<AdminUserRecordEntity>

    @Transaction
    suspend fun restoreFromBackup(
        categories: List<CategoryEntity>,
        duas: List<DuaEntity>,
        ziyarats: List<ZiyaratEntity>,
        hadiths: List<HadithEntity>,
        ahkam: List<AhkamEntity>,
        books: List<BookEntity>,
        chapters: List<BookChapterEntity>,
        announcements: List<AnnouncementEntity>
    ) {
        if (categories.isNotEmpty()) insertCategories(categories)
        if (duas.isNotEmpty()) insertDuas(duas)
        if (ziyarats.isNotEmpty()) insertZiyarats(ziyarats)
        if (hadiths.isNotEmpty()) insertHadiths(hadiths)
        if (ahkam.isNotEmpty()) insertAhkam(ahkam)
        if (books.isNotEmpty()) insertBooks(books)
        if (chapters.isNotEmpty()) insertBookChapters(chapters)
        if (announcements.isNotEmpty()) insertAnnouncements(announcements)
    }
}
