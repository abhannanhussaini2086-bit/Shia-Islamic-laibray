package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
@Entity(tableName = "duas")
data class DuaEntity(
    @PrimaryKey val id: String,
    val categoryId: String,
    val titleBn: String,
    val titleAr: String,
    val titleEn: String,
    val arabicText: String,
    val banglaPronunciation: String,
    val translationBn: String,
    val translationEn: String,
    val sourceReference: String,
    val audioUrl: String = "",
    val isFavorite: Boolean = false,
    val isBookmarked: Boolean = false,
    val isDownloadedOffline: Boolean = true,
    val lastReadAt: Long = 0L
)

@JsonClass(generateAdapter = true)
@Entity(tableName = "ziyarats")
data class ZiyaratEntity(
    @PrimaryKey val id: String,
    val categoryId: String,
    val personalityBn: String,
    val personalityAr: String,
    val personalityEn: String,
    val titleBn: String,
    val titleAr: String,
    val titleEn: String,
    val arabicText: String,
    val banglaPronunciation: String,
    val translationBn: String,
    val translationEn: String,
    val sourceReference: String,
    val audioUrl: String = "",
    val isFavorite: Boolean = false,
    val isBookmarked: Boolean = false,
    val isDownloadedOffline: Boolean = true,
    val lastReadAt: Long = 0L
)

@JsonClass(generateAdapter = true)
@Entity(tableName = "hadiths")
data class HadithEntity(
    @PrimaryKey val id: String,
    val imamId: Int,
    val narratorBn: String,
    val narratorAr: String,
    val narratorEn: String,
    val arabicText: String,
    val translationBn: String,
    val translationEn: String,
    val sourceBook: String,
    val chapterRef: String,
    val hadithNumber: String,
    val grading: String,
    val gradingNoteBn: String,
    val gradingNoteAr: String,
    val gradingNoteEn: String,
    val isFavorite: Boolean = false,
    val isBookmarked: Boolean = false
)

@JsonClass(generateAdapter = true)
@Entity(tableName = "ahkam_rulings")
data class AhkamEntity(
    @PrimaryKey val id: String,
    val sectionId: String,
    val marjaId: String,
    val titleBn: String,
    val titleAr: String,
    val titleEn: String,
    val rulingBn: String,
    val rulingAr: String,
    val rulingEn: String,
    val sourceReference: String,
    val contentType: String = "FIQH_RULING",
    val isBookmarked: Boolean = false,
    val isFavorite: Boolean = false
)

@JsonClass(generateAdapter = true)
@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val id: String,
    val categoryKey: String,
    val titleBn: String,
    val titleAr: String,
    val titleEn: String,
    val authorBn: String,
    val authorAr: String,
    val authorEn: String,
    val licenseInfo: String,
    val sourceReference: String,
    val descriptionBn: String,
    val descriptionAr: String,
    val descriptionEn: String,
    val isDownloadedOffline: Boolean = true,
    val lastReadChapterOrder: Int = 0
)

@JsonClass(generateAdapter = true)
@Entity(tableName = "book_chapters")
data class BookChapterEntity(
    @PrimaryKey val id: String,
    val bookId: String,
    val chapterOrder: Int,
    val titleBn: String,
    val titleAr: String,
    val titleEn: String,
    val contentAr: String,
    val contentBn: String,
    val contentEn: String,
    val sourceNote: String,
    val isBookmarked: Boolean = false,
    val isFavorite: Boolean = false
)

@JsonClass(generateAdapter = true)
@Entity(tableName = "quran_surahs")
data class QuranSurahEntity(
    @PrimaryKey val surahNumber: Int,
    val nameAr: String,
    val nameBn: String,
    val nameEn: String,
    val transliteration: String,
    val revelationType: String,
    val ayahCount: Int,
    val juzStart: Int,
    val juzEnd: Int,
    val isDownloadedOffline: Boolean = false,
    val lastReadAyah: Int = 1,
    val isBookmarked: Boolean = false
)

@JsonClass(generateAdapter = true)
@Entity(tableName = "quran_ayahs")
data class QuranAyahEntity(
    @PrimaryKey val id: String,
    val surahNumber: Int,
    val ayahNumber: Int,
    val globalAyahNumber: Int,
    val juzNumber: Int,
    val arabicText: String,
    val translationBn: String,
    val translationEn: String,
    val audioUrl: String,
    val isBookmarked: Boolean = false,
    val isFavorite: Boolean = false
)

@JsonClass(generateAdapter = true)
@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey val id: String,
    val domain: String,
    val titleBn: String,
    val titleAr: String,
    val titleEn: String,
    val sortOrder: Int = 0
)

@JsonClass(generateAdapter = true)
@Entity(tableName = "announcements")
data class AnnouncementEntity(
    @PrimaryKey val id: String,
    val titleBn: String,
    val titleAr: String,
    val titleEn: String,
    val bodyBn: String,
    val bodyAr: String,
    val bodyEn: String,
    val createdAtMillis: Long,
    val isPinned: Boolean = false
)

@JsonClass(generateAdapter = true)
@Entity(tableName = "history_entries")
data class HistoryEntryEntity(
    @PrimaryKey val id: String,
    val itemType: String,
    val itemId: String,
    val titleBn: String,
    val titleAr: String,
    val titleEn: String,
    val subtitle: String,
    val viewedAtMillis: Long
)

@JsonClass(generateAdapter = true)
@Entity(tableName = "admin_users")
data class AdminUserRecordEntity(
    @PrimaryKey val id: String,
    val displayName: String,
    val handle: String,
    val role: String,
    val active: Boolean = true,
    val createdAtMillis: Long
)
