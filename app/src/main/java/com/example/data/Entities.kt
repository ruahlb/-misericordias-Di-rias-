package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: Int = 1,
    val name: String,
    val email: String,
    val isLoggedIn: Boolean = false,
    val joinedDate: Long = System.currentTimeMillis(),
    val devModeEnabled: Boolean = false
)

@Entity(tableName = "testimonies")
data class TestimonyEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val authorName: String,
    val authorEmail: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "devotionals")
data class DevotionalEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val passage: String,
    val content: String,
    val prayer: String,
    val dateStr: String, // e.g. "2026-07-20"
    val isRead: Boolean = false
)

@Entity(tableName = "verses")
data class VerseEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val text: String,
    val reference: String,
    val category: String, // e.g. "FÉ", "ORAÇÃO", "RENOVO", "FORÇA", "AMOR"
    val isFavorite: Boolean = false,
    val isDaily: Boolean = false
)

@Entity(tableName = "prayers")
data class PrayerEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String,
    val category: String,
    val isFavorite: Boolean = false,
    val isDaily: Boolean = false
)

@Entity(tableName = "bible_chapters")
data class BibleChapterEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val book: String,
    val chapter: Int,
    val contentJson: String // Serialized list of verses
)
