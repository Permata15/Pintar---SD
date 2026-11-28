package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "child_profile")
data class ChildProfileEntity(
    @PrimaryKey val id: Int = 1,
    val childName: String = "Adik Pintar",
    val totalPoints: Int = 0,
    val currentStreak: Int = 0,
    val lastPlayedEpochDay: Long = -1L,
    val dailyGoalQuestions: Int = 15,
    val autoReadEnabled: Boolean = true,
    val soundEffectsEnabled: Boolean = true,
    val unlockAllLevels: Boolean = false
)

@Entity(tableName = "subject_progress")
data class SubjectProgressEntity(
    @PrimaryKey val id: String, // e.g., "MATH_1"
    val subjectName: String,
    val tierLevel: Int,
    val bestStars: Int = 0,
    val bestScore: Int = 0,
    val attemptsCount: Int = 0,
    val totalCorrect: Int = 0,
    val totalAnswered: Int = 0,
    val unlocked: Boolean = false
)

@Entity(tableName = "quiz_sessions")
data class QuizSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val subjectName: String,
    val tierLevel: Int,
    val correctCount: Int,
    val totalCount: Int,
    val pointsEarned: Int,
    val durationSeconds: Int,
    val timestampMillis: Long,
    val epochDay: Long
)

@Entity(tableName = "game_scores")
data class GameScoreEntity(
    @PrimaryKey val gameId: String,
    val bestScore: Int = 0,
    val playCount: Int = 0,
    val totalStars: Int = 0
)
