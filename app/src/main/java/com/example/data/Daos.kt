package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE id = 1 LIMIT 1")
    fun getUser(): Flow<UserEntity?>

    @Query("SELECT * FROM users WHERE id = 1 LIMIT 1")
    suspend fun getUserSync(): UserEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Query("UPDATE users SET devModeEnabled = :enabled WHERE id = 1")
    suspend fun setDevMode(enabled: Boolean)

    @Query("UPDATE users SET isLoggedIn = :loggedIn WHERE id = 1")
    suspend fun setLoggedIn(loggedIn: Boolean)
}

@Dao
interface TestimonyDao {
    @Query("SELECT * FROM testimonies ORDER BY timestamp DESC")
    fun getAllTestimonies(): Flow<List<TestimonyEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTestimony(testimony: TestimonyEntity)

    @Query("DELETE FROM testimonies WHERE id = :id")
    suspend fun deleteTestimony(id: Int)
}

@Dao
interface DevotionalDao {
    @Query("SELECT * FROM devotionals ORDER BY dateStr DESC")
    fun getDevotionals(): Flow<List<DevotionalEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDevotionals(devotionals: List<DevotionalEntity>)

    @Query("UPDATE devotionals SET isRead = :isRead WHERE id = :id")
    suspend fun markAsRead(id: Int, isRead: Boolean)
}

@Dao
interface VerseDao {
    @Query("SELECT * FROM verses ORDER BY id DESC")
    fun getAllVerses(): Flow<List<VerseEntity>>

    @Query("SELECT * FROM verses WHERE isFavorite = 1 ORDER BY id DESC")
    fun getFavoriteVerses(): Flow<List<VerseEntity>>

    @Query("SELECT * FROM verses WHERE isDaily = 1 LIMIT 1")
    fun getDailyVerseFlow(): Flow<VerseEntity?>

    @Query("SELECT * FROM verses WHERE isDaily = 1 LIMIT 1")
    suspend fun getDailyVerseSync(): VerseEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVerse(verse: VerseEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVerses(verses: List<VerseEntity>)

    @Query("UPDATE verses SET isFavorite = :isFav WHERE id = :id")
    suspend fun toggleFavorite(id: Int, isFav: Boolean)

    @Query("UPDATE verses SET isDaily = 0")
    suspend fun resetDailyFlags()

    @Query("UPDATE verses SET isDaily = 1 WHERE id = :id")
    suspend fun setDailyVerse(id: Int)
}

@Dao
interface PrayerDao {
    @Query("SELECT * FROM prayers ORDER BY id DESC")
    fun getAllPrayers(): Flow<List<PrayerEntity>>

    @Query("SELECT * FROM prayers WHERE isFavorite = 1 ORDER BY id DESC")
    fun getFavoritePrayers(): Flow<List<PrayerEntity>>

    @Query("SELECT * FROM prayers WHERE isDaily = 1 LIMIT 1")
    fun getDailyPrayerFlow(): Flow<PrayerEntity?>

    @Query("SELECT * FROM prayers WHERE isDaily = 1 LIMIT 1")
    suspend fun getDailyPrayerSync(): PrayerEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPrayer(prayer: PrayerEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPrayers(prayers: List<PrayerEntity>)

    @Query("UPDATE prayers SET isFavorite = :isFav WHERE id = :id")
    suspend fun toggleFavorite(id: Int, isFav: Boolean)

    @Query("UPDATE prayers SET isDaily = 0")
    suspend fun resetDailyFlags()

    @Query("UPDATE prayers SET isDaily = 1 WHERE id = :id")
    suspend fun setDailyPrayer(id: Int)
}

@Dao
interface BibleChapterDao {
    @Query("SELECT * FROM bible_chapters WHERE book = :book AND chapter = :chapter LIMIT 1")
    suspend fun getChapter(book: String, chapter: Int): BibleChapterEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChapter(chapter: BibleChapterEntity)
}
