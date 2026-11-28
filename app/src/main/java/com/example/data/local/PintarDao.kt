package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PintarDao {
    @Query("SELECT * FROM child_profile WHERE id = 1")
    fun observeProfile(): Flow<ChildProfileEntity?>

    @Query("SELECT * FROM child_profile WHERE id = 1")
    suspend fun getProfileOnce(): ChildProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: ChildProfileEntity)

    @Query("SELECT * FROM subject_progress")
    fun observeAllProgress(): Flow<List<SubjectProgressEntity>>

    @Query("SELECT * FROM subject_progress WHERE id = :id")
    suspend fun getProgressOnce(id: String): SubjectProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(progress: SubjectProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllProgress(progressList: List<SubjectProgressEntity>)

    @Query("SELECT * FROM quiz_sessions ORDER BY timestampMillis DESC LIMIT 30")
    fun observeRecentSessions(): Flow<List<QuizSessionEntity>>

    @Query("SELECT * FROM quiz_sessions WHERE epochDay >= :minEpochDay ORDER BY timestampMillis ASC")
    fun observeSessionsSince(minEpochDay: Long): Flow<List<QuizSessionEntity>>

    @Query("SELECT COALESCE(SUM(totalCount), 0) FROM quiz_sessions WHERE epochDay = :epochDay")
    fun observeQuestionsAnsweredOnDay(epochDay: Long): Flow<Int>

    @Insert
    suspend fun insertSession(session: QuizSessionEntity)

    @Query("DELETE FROM quiz_sessions")
    suspend fun clearSessions()

    @Query("DELETE FROM subject_progress")
    suspend fun clearProgress()

    @Query("DELETE FROM child_profile")
    suspend fun clearProfile()

    @Query("SELECT * FROM game_scores")
    fun observeGameScores(): Flow<List<GameScoreEntity>>

    @Query("SELECT * FROM game_scores WHERE gameId = :gameId")
    suspend fun getGameScoreOnce(gameId: String): GameScoreEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertGameScore(score: GameScoreEntity)

    @Query("DELETE FROM game_scores")
    suspend fun clearGameScores()
}
