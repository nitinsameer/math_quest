package com.nishaantech.mathwiz.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import com.nishaantech.mathwiz.data.db.ChapterEntity
import com.nishaantech.mathwiz.data.db.QuizDatabase
import com.nishaantech.mathwiz.data.db.QuizQuestionEntity
import com.nishaantech.mathwiz.data.db.QuizSetEntity
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.QuizLevel
import com.nishaantech.mathwiz.data.model.QuizQuestion
import com.nishaantech.mathwiz.data.model.QuizSet
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Single source of truth for quiz data.
 *
 * On first launch it reads the per-subject JSON files from assets/json/,
 * seeds Room, then every subsequent call queries only Room.
 */
class QuizRepository(private val context: Context) {

    private val db = QuizDatabase.getInstance(context)
    private val dao = db.quizDao()
    private val gson = Gson()

    /** Subject asset file names (one file per subject in assets/json/). */
    private val subjectFiles = listOf(
        "math.json",
        "english.json",
        "gk.json",
        "evs.json",
        "hindi.json",
        "computer.json",
    )

    /**
     * Returns all chapters. Seeds the DB from assets on first call.
     * Re-seeds if hints are missing (after migration from v1 to v2).
     */
    suspend fun getAllChapters(): List<Chapter> = withContext(Dispatchers.IO) {
        if (dao.chapterCount() == 0 || dao.hintsAreMissing()) seedDatabase()
        queryAllChapters()
    }

    // ── Seeding ───────────────────────────────────────────────────────────────

    private suspend fun seedDatabase() {
        // Clear existing data before re-seeding (handles migration case)
        dao.clearQuestions()
        dao.clearSets()
        dao.clearChapters()
        subjectFiles.forEach { fileName ->
            try {
                val json = context.assets.open("json/$fileName")
                    .bufferedReader().use { it.readText() }
                val subjectData = gson.fromJson(json, SubjectJson::class.java)
                insertSubject(subjectData)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private suspend fun insertSubject(data: SubjectJson) {
        data.chapters.forEach { ch ->
            dao.insertChapters(listOf(
                ChapterEntity(
                    id = ch.chapterId,
                    subject = data.subject,
                    chapterNumber = ch.chapterNumber,
                    icon = ch.icon,
                    name = ch.chapterName,
                    subtitle = ch.subtitle,
                    colorHex = ch.colorHex.toLongOrNull() ?: 0xFF6C35DEL,
                    backgroundColorHex = ch.backgroundColorHex.toLongOrNull() ?: 0xFFEDE7FFL,
                )
            ))

            ch.levels.forEach { level ->
                level.sets.forEach { set ->
                    val setIds = dao.insertSets(listOf(
                        QuizSetEntity(
                            chapterId = ch.chapterId,
                            setNumber = set.setNumber,
                            level = level.level.uppercase(),
                        )
                    ))
                    val setId = setIds.firstOrNull() ?: return@forEach
                    val questions = set.questions.map { q ->
                        QuizQuestionEntity(
                            setId = setId,
                            question = q.question,
                            correctAnswer = q.correctAnswer,
                            options = gson.toJson(q.options),
                            hints = gson.toJson(q.hints),
                        )
                    }
                    dao.insertQuestions(questions)
                }
            }
        }
    }

    // ── Querying ──────────────────────────────────────────────────────────────

    private suspend fun queryAllChapters(): List<Chapter> {
        val chapterEntities = dao.getAllChapters()
        return chapterEntities.map { entity ->
            val sets = dao.getSetsForChapter(entity.id).map { setEntity ->
                val questions = dao.getQuestionsForSet(setEntity.id).map { q ->
                    val opts = gson.fromJson(q.options, Array<String>::class.java).toList()
                    val hints = gson.fromJson(q.hints, Array<String>::class.java).toList()
                    QuizQuestion(
                        question = q.question,
                        correctAnswer = q.correctAnswer,
                        options = opts,
                        hints = hints,
                    )
                }
                QuizSet(
                    setNumber = setEntity.setNumber,
                    level = QuizLevel.valueOf(setEntity.level),
                    questions = questions,
                )
            }
            Chapter(
                id = entity.id,
                subject = entity.subject,
                icon = entity.icon,
                name = entity.name,
                subtitle = entity.subtitle,
                colorHex = entity.colorHex,
                backgroundColorHex = entity.backgroundColorHex,
                sets = sets,
            )
        }
    }
}

// ── JSON data classes ─────────────────────────────────────────────────────────

private data class SubjectJson(
    val subject: String,
    val chapters: List<ChapterJson>,
)

private data class ChapterJson(
    val chapterId: String,
    val chapterName: String,
    val chapterNumber: Int,
    val icon: String,
    val subtitle: String,
    val colorHex: String,
    val backgroundColorHex: String,
    val levels: List<LevelJson>,
)

private data class LevelJson(
    val level: String,
    val sets: List<SetJson>,
)

private data class SetJson(
    val setNumber: Int,
    val questions: List<QuestionJson>,
)

private data class QuestionJson(
    val question: String,
    val correctAnswer: String,
    val options: List<String>,
    val hints: List<String> = emptyList(),
)
