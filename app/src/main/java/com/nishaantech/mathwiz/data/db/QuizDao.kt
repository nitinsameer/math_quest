package com.nishaantech.mathwiz.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface QuizDao {

    // ── Seeding ──────────────────────────────────────────────────────────────

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertChapters(chapters: List<ChapterEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSets(sets: List<QuizSetEntity>): List<Long>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertQuestions(questions: List<QuizQuestionEntity>)

    // ── Queries ──────────────────────────────────────────────────────────────

    @Query("SELECT COUNT(*) FROM chapters")
    suspend fun chapterCount(): Int

    @Query("SELECT COUNT(*) FROM quiz_questions WHERE hints = '[]' OR hints = ''")
    suspend fun hintsAreMissing(): Boolean

    @Query("DELETE FROM chapters")
    suspend fun clearChapters()

    @Query("DELETE FROM quiz_sets")
    suspend fun clearSets()

    @Query("DELETE FROM quiz_questions")
    suspend fun clearQuestions()

    @Query("SELECT * FROM chapters ORDER BY subject, chapterNumber")
    suspend fun getAllChapters(): List<ChapterEntity>

    @Query("SELECT * FROM quiz_sets WHERE chapterId = :chapterId ORDER BY setNumber")
    suspend fun getSetsForChapter(chapterId: String): List<QuizSetEntity>

    @Query("SELECT * FROM quiz_questions WHERE setId = :setId")
    suspend fun getQuestionsForSet(setId: Long): List<QuizQuestionEntity>
}
