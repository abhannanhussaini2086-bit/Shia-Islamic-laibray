package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        DuaEntity::class,
        ZiyaratEntity::class,
        HadithEntity::class,
        AhkamEntity::class,
        BookEntity::class,
        BookChapterEntity::class,
        QuranSurahEntity::class,
        QuranAyahEntity::class,
        CategoryEntity::class,
        AnnouncementEntity::class,
        HistoryEntryEntity::class,
        AdminUserRecordEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ShiaLibraryDatabase : RoomDatabase() {
    abstract fun dao(): ShiaLibraryDao

    companion object {
        @Volatile
        private var INSTANCE: ShiaLibraryDatabase? = null

        fun getInstance(context: Context): ShiaLibraryDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    ShiaLibraryDatabase::class.java,
                    "shia_islamic_library.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
