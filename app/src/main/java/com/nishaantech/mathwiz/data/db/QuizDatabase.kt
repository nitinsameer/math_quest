package com.nishaantech.mathwiz.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.nishaantech.mathwiz.util.Logger

@Database(
    entities = [ChapterEntity::class, QuizSetEntity::class, QuizQuestionEntity::class],
    version = 5,
    exportSchema = false,
)
abstract class QuizDatabase : RoomDatabase() {

    abstract fun quizDao(): QuizDao

    companion object {
        @Volatile private var INSTANCE: QuizDatabase? = null

        fun getInstance(context: Context): QuizDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    QuizDatabase::class.java,
                    "quiz.db",
                )
                .addMigrations(*DatabaseMigrations.getAllMigrations())
                .build().also { 
                    INSTANCE = it
                    Logger.info("QuizDatabase", "✅ Database initialized with version ${VersionMigrationManager.CURRENT_VERSION}")
                    DatabaseMigrations.logMigrationInfo()
                }
            }
    }
}
