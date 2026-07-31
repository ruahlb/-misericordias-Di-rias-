package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserEntity::class,
        TestimonyEntity::class,
        DevotionalEntity::class,
        VerseEntity::class,
        PrayerEntity::class,
        BibleChapterEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun testimonyDao(): TestimonyDao
    abstract fun devotionalDao(): DevotionalDao
    abstract fun verseDao(): VerseDao
    abstract fun prayerDao(): PrayerDao
    abstract fun bibleChapterDao(): BibleChapterDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "misericordias_diarias_db"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
