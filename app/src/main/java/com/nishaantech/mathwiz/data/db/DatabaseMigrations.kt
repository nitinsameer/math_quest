package com.nishaantech.mathwiz.data.db

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.nishaantech.mathwiz.util.Logger

/**
 * Database migrations for version management.
 * 
 * Each migration handles schema changes between versions.
 * Migrations are applied in order based on version numbers.
 */
object DatabaseMigrations {

    /**
     * Migration from version 1 to version 2
     * Added hints column to QuizQuestionEntity
     */
    val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(database: SupportSQLiteDatabase) {
            // Add hints column to quiz_questions table
            database.execSQL(
                """
                ALTER TABLE quiz_questions 
                ADD COLUMN hints TEXT NOT NULL DEFAULT '[]'
                """.trimIndent()
            )
            
            Logger.info("DatabaseMigration", "✅ Migration 1→2: Added hints column to quiz_questions")
        }
    }

    /**
     * Migration from version 2 to version 3
     * Added difficulty level to QuizSetEntity
     */
    val MIGRATION_2_3 = object : Migration(2, 3) {
        override fun migrate(database: SupportSQLiteDatabase) {
            // Add difficulty column to quiz_sets table
            database.execSQL(
                """
                ALTER TABLE quiz_sets 
                ADD COLUMN difficulty TEXT NOT NULL DEFAULT 'MEDIUM'
                """.trimIndent()
            )
            
            // Add estimated_time column
            database.execSQL(
                """
                ALTER TABLE quiz_sets 
                ADD COLUMN estimated_time_minutes INTEGER NOT NULL DEFAULT 5
                """.trimIndent()
            )
            
            Logger.info("DatabaseMigration", "✅ Migration 2→3: Added difficulty and estimated_time to quiz_sets")
        }
    }

    /**
     * Migration from version 3 to version 4
     * Added performance tracking table
     */
    val MIGRATION_3_4 = object : Migration(3, 4) {
        override fun migrate(database: SupportSQLiteDatabase) {
            // Create performance_metrics table
            database.execSQL(
                """
                CREATE TABLE IF NOT EXISTS performance_metrics (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    operation_name TEXT NOT NULL,
                    duration_ms INTEGER NOT NULL,
                    timestamp LONG NOT NULL,
                    status TEXT NOT NULL
                )
                """.trimIndent()
            )
            
            // Create index for faster queries
            database.execSQL(
                """
                CREATE INDEX IF NOT EXISTS idx_performance_timestamp 
                ON performance_metrics(timestamp)
                """.trimIndent()
            )
            
            Logger.info("DatabaseMigration", "✅ Migration 3→4: Added performance_metrics table")
        }
    }

    /**
     * Migration from version 4 to version 5
     * Added user preferences table
     */
    val MIGRATION_4_5 = object : Migration(4, 5) {
        override fun migrate(database: SupportSQLiteDatabase) {
            // Create user_preferences table
            database.execSQL(
                """
                CREATE TABLE IF NOT EXISTS user_preferences (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    key TEXT NOT NULL UNIQUE,
                    value TEXT NOT NULL,
                    updated_at LONG NOT NULL
                )
                """.trimIndent()
            )
            
            Logger.info("DatabaseMigration", "✅ Migration 4→5: Added user_preferences table")
        }
    }

    /**
     * Get all migrations
     */
    fun getAllMigrations(): Array<Migration> {
        return arrayOf(
            MIGRATION_1_2,
            MIGRATION_2_3,
            MIGRATION_3_4,
            MIGRATION_4_5,
        )
    }

    /**
     * Log migration information
     */
    fun logMigrationInfo() {
        Logger.info("DatabaseMigration", buildString {
            appendLine("Available Migrations:")
            appendLine("  1→2: Added hints column")
            appendLine("  2→3: Added difficulty and estimated_time")
            appendLine("  3→4: Added performance_metrics table")
            appendLine("  4→5: Added user_preferences table")
        })
    }
}

/**
 * Version migration manager
 */
class VersionMigrationManager {

    companion object {
        const val CURRENT_VERSION = 5
        const val INITIAL_VERSION = 1
    }

    /**
     * Check if migration is needed
     */
    fun isMigrationNeeded(currentVersion: Int): Boolean {
        return currentVersion < CURRENT_VERSION
    }

    /**
     * Get migration path
     */
    fun getMigrationPath(fromVersion: Int, toVersion: Int): List<Int> {
        val path = mutableListOf<Int>()
        for (version in fromVersion until toVersion) {
            path.add(version)
        }
        return path
    }

    /**
     * Log version information
     */
    fun logVersionInfo(currentVersion: Int) {
        Logger.info("VersionMigration", buildString {
            appendLine("Database Version Info:")
            appendLine("  Current: $currentVersion")
            appendLine("  Target: ${CURRENT_VERSION}")
            appendLine("  Migration Needed: ${isMigrationNeeded(currentVersion)}")
            if (isMigrationNeeded(currentVersion)) {
                appendLine("  Migration Path: ${getMigrationPath(currentVersion, CURRENT_VERSION)}")
            }
        })
    }
}
