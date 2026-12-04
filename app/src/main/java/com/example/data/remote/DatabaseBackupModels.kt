package com.example.data.remote

import com.example.data.local.AhkamEntity
import com.example.data.local.AnnouncementEntity
import com.example.data.local.BookChapterEntity
import com.example.data.local.BookEntity
import com.example.data.local.CategoryEntity
import com.example.data.local.DuaEntity
import com.example.data.local.HadithEntity
import com.example.data.local.ZiyaratEntity
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class LibraryBackupPayload(
    val schemaVersion: Int = 1,
    val exportedAtMillis: Long = System.currentTimeMillis(),
    val packNotes: String = "Shia Islamic Library JSON Backup / Remote Update Pack",
    val categories: List<CategoryEntity> = emptyList(),
    val duas: List<DuaEntity> = emptyList(),
    val ziyarats: List<ZiyaratEntity> = emptyList(),
    val hadiths: List<HadithEntity> = emptyList(),
    val ahkam: List<AhkamEntity> = emptyList(),
    val books: List<BookEntity> = emptyList(),
    val bookChapters: List<BookChapterEntity> = emptyList(),
    val announcements: List<AnnouncementEntity> = emptyList()
)
