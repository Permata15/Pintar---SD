package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ChildProfileEntity::class,
        SubjectProgressEntity::class,
        QuizSessionEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class PintarDatabase : RoomDatabase() {
    abstract fun pintarDao(): PintarDao

    companion object {
        @Volatile
        private var INSTANCE: PintarDatabase? = null

        fun getInstance(context: Context): PintarDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PintarDatabase::class.java,
                    "pintar_sd_offline.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
