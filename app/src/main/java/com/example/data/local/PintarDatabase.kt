package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        ChildProfileEntity::class,
        SubjectProgressEntity::class,
        QuizSessionEntity::class,
        GameScoreEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class PintarDatabase : RoomDatabase() {
    abstract fun pintarDao(): PintarDao

    companion object {
        /** v1 -> v2: menambah tabel skor game tanpa menghapus progres belajar. */
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `game_scores` (`gameId` TEXT NOT NULL, `bestScore` INTEGER NOT NULL, " +
                        "`playCount` INTEGER NOT NULL, `totalStars` INTEGER NOT NULL, PRIMARY KEY(`gameId`))"
                )
            }
        }

        @Volatile
        private var INSTANCE: PintarDatabase? = null

        fun getInstance(context: Context): PintarDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PintarDatabase::class.java,
                    "pintar_sd_offline.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .fallbackToDestructiveMigrationOnDowngrade(true)
                    .build().also { INSTANCE = it }
            }
        }
    }
}
