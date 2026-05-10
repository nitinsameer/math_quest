package com.nishaantech.mathwiz.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.DailyChallenge
import com.nishaantech.mathwiz.data.model.DailyChallengeProgress
import com.nishaantech.mathwiz.data.model.DailyChallengeStats
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.random.Random

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "daily_challenge_prefs")

/**
 * Manages daily challenges generation and tracking
 * ✅ FIX #4: Add Mutex for atomic operations in retry loop
 */
class DailyChallengeManager(
    private val context: Context,
    private val quizRepository: QuizRepository,
) {

    private val dataStore = context.dataStore
    private val json = Json
    
    // ✅ FIX #4: Add Mutex for thread-safe daily challenge generation
    private val challengeGenerationMutex = kotlinx.coroutines.sync.Mutex()

    companion object {
        private val DAILY_CHALLENGE_KEY = stringPreferencesKey("daily_challenge")
        private val DAILY_CHALLENGE_PROGRESS_KEY = stringPreferencesKey("daily_challenge_progress")
        private val DAILY_CHALLENGE_STATS_KEY = stringPreferencesKey("daily_challenge_stats")
        private val DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE
        
        private val SUBJECTS = listOf(
            "Mathematics",
            "English Grammar",
            "General Knowledge",
            "Environmental Studies",
            "Hindi Grammar",
            "Computer",
            "Logical Reasoning",
        )
    }

    /**
     * Get today's daily challenge
     * Generates a new one if it doesn't exist or if the date has changed
     * ✅ FIX #4: Use Mutex to ensure atomic operations
     * ✅ FIX #24: Add timezone awareness
     */
    suspend fun getTodayChallenge(): DailyChallenge? = withContext(Dispatchers.IO) {
        challengeGenerationMutex.withLock {
            try {
                val today = LocalDate.now(java.time.ZoneId.systemDefault()).format(DATE_FORMATTER)
                val existingChallenge = getCurrentChallenge()

                // If challenge exists and is for today, return it
                if (existingChallenge != null && existingChallenge.date == today) {
                    return@withContext existingChallenge
                }

                // Generate new challenge for today
                
                // Retry up to 3 times if chapters aren't loaded yet
                var newChallenge: DailyChallenge? = null
                repeat(3) { attempt ->
                    if (newChallenge != null) return@repeat
                    
                    if (attempt > 0) {
                        kotlinx.coroutines.delay(500) // Wait 500ms before retry
                    }
                    
                    newChallenge = generateDailyChallenge(today)
                }
                
                if (newChallenge != null) {
                    saveDailyChallenge(newChallenge)
                }
                
                newChallenge
            } catch (e: Exception) {
                com.nishaantech.mathwiz.util.Logger.error("DailyChallengeManager", "Error getting today's challenge", e)
                null
            }
        }
    }

    /**
     * Generate a random daily challenge
     */
    private suspend fun generateDailyChallenge(date: String): DailyChallenge? = withContext(Dispatchers.IO) {
        try {
            // Load chapters from repository
            val chapters = quizRepository.getAllChapters()
            
            if (chapters.isEmpty()) {
                return@withContext null
            }

            generateChallengeFromChapters(date, chapters)
        } catch (e: Exception) {
            null
        }
    }

    private fun generateChallengeFromChapters(date: String, chapters: List<Chapter>): DailyChallenge? {
        try {
            // ✅ FIX #23: Add handling for empty chapter list
            if (chapters.isEmpty()) {
                com.nishaantech.mathwiz.util.Logger.warning("DailyChallengeManager", "No chapters available for daily challenge")
                return null
            }
            
            // Collect all questions from all subjects
            val allQuestions = mutableListOf<DailyChallengeQuestionData>()
            
            chapters.forEach { chapter ->
                // ✅ FIX #27: Add null checks for chapter data
                if (chapter.sets.isEmpty()) {
                    com.nishaantech.mathwiz.util.Logger.warning("DailyChallengeManager", "Chapter ${chapter.id} has no sets")
                    return@forEach
                }
                
                chapter.sets.forEach { set ->
                    if (set.questions.isEmpty()) {
                        com.nishaantech.mathwiz.util.Logger.warning("DailyChallengeManager", "Set in chapter ${chapter.id} has no questions")
                        return@forEach
                    }
                    
                    set.questions.forEach { question ->
                        // ✅ FIX #28: Add validation for empty options list
                        if (question.options.isEmpty()) {
                            com.nishaantech.mathwiz.util.Logger.warning("DailyChallengeManager", "Question has empty options list")
                            return@forEach
                        }
                        
                        allQuestions.add(
                            DailyChallengeQuestionData(
                                question = question.question,
                                correctAnswer = question.correctAnswer,
                                options = question.options,
                                hints = question.hints,
                                subject = chapter.subject,
                                chapterId = chapter.id,
                            )
                        )
                    }
                }
            }
            
            if (allQuestions.isEmpty()) {
                com.nishaantech.mathwiz.util.Logger.warning("DailyChallengeManager", "No valid questions found for daily challenge")
                return null
            }
            
            // Shuffle and pick 10 random questions
            val selectedQuestions = allQuestions.shuffled().take(10)
            
            // Convert to DailyChallengeQuestion
            val challengeQuestions = selectedQuestions.map { q ->
                // Shuffle options to randomize correct answer position
                val shuffledOptions = q.options.shuffled()
                val newCorrectAnswer = q.correctAnswer // Keep track of correct answer
                
                com.nishaantech.mathwiz.data.model.DailyChallengeQuestion(
                    question = q.question,
                    correctAnswer = newCorrectAnswer,
                    options = shuffledOptions,
                    hints = q.hints,
                    subject = q.subject,
                    chapterId = q.chapterId,
                )
            }
            
            // Create the daily challenge
            val challengeId = "challenge_$date"
            val challenge = DailyChallenge(
                id = challengeId,
                date = date,
                questions = challengeQuestions,
                questionCount = challengeQuestions.size,
                isCompleted = false,
                score = 0,
                correctAnswers = 0,
                xpReward = 100, // Higher reward for mixed challenge
            )

            return challenge
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.error("DailyChallengeManager", "Error generating challenge from chapters", e)
            return null
        }
    }
    
    /**
     * Helper data class for collecting questions
     */
    private data class DailyChallengeQuestionData(
        val question: String,
        val correctAnswer: String,
        val options: List<String>,
        val hints: List<String>,
        val subject: String,
        val chapterId: String,
    )

    /**
     * Get current daily challenge
     */
    private suspend fun getCurrentChallenge(): DailyChallenge? = withContext(Dispatchers.IO) {
        try {
            val prefs = dataStore.data.first()
            val json = prefs[DAILY_CHALLENGE_KEY]
            if (json != null) {
                Json.decodeFromString<DailyChallenge>(json)
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    /**
     * Save daily challenge to DataStore
     */
    private suspend fun saveDailyChallenge(challenge: DailyChallenge) = withContext(Dispatchers.IO) {
        try {
            dataStore.edit { prefs ->
                prefs[DAILY_CHALLENGE_KEY] = Json.encodeToString(DailyChallenge.serializer(), challenge)
            }
        } catch (e: Exception) {
            // Silently fail
        }
    }

    /**
     * Complete today's daily challenge
     * ✅ FIX #26: Add duplicate check for concurrent completions
     * ✅ FIX #DEADLOCK: Use getCurrentChallenge() instead of getTodayChallenge() to avoid
     *    re-acquiring challengeGenerationMutex (non-reentrant) while already holding it.
     */
    suspend fun completeDailyChallenge(
        score: Int,
        correctAnswers: Int,
        totalQuestions: Int,
        userAnswers: List<String> = emptyList(),
    ) = withContext(Dispatchers.IO) {
        com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeManager", "🏁 completeDailyChallenge() called — score=$score, correct=$correctAnswers/$totalQuestions")
        challengeGenerationMutex.withLock {
            com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeManager", "🔒 Mutex acquired — reading challenge from DataStore directly (no re-lock)")
            try {
                // ✅ FIX #DEADLOCK: Was getTodayChallenge() which re-acquires the mutex → deadlock.
                // getCurrentChallenge() reads DataStore directly without touching the mutex.
                val challenge = getCurrentChallenge() ?: run {
                    com.nishaantech.mathwiz.util.Logger.warning("DailyChallengeManager", "⚠️ No challenge found in DataStore — aborting completion")
                    return@withContext
                }
                
                com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeManager", "📋 Challenge loaded: id=${challenge.id}, isCompleted=${challenge.isCompleted}")
                
                // ✅ FIX #26: Check if already completed to prevent duplicate processing
                if (challenge.isCompleted) {
                    com.nishaantech.mathwiz.util.Logger.warning("DailyChallengeManager", "⚠️ Daily challenge already completed today — skipping")
                    return@withContext
                }
                
                val today = LocalDate.now(java.time.ZoneId.systemDefault()).format(DATE_FORMATTER)

                // Update questions with user answers
                val updatedQuestions = challenge.questions.mapIndexed { index, question ->
                    question.copy(userAnswer = userAnswers.getOrNull(index) ?: "")
                }

                // Update challenge as completed
                val completedChallenge = challenge.copy(
                    isCompleted = true,
                    score = score,
                    correctAnswers = correctAnswers,
                    questions = updatedQuestions,
                )

                com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeManager", "💾 Saving completed challenge to DataStore...")
                saveDailyChallenge(completedChallenge)
                com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeManager", "✅ Challenge saved successfully")

                // Update progress
                com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeManager", "📈 Updating streak/progress...")
                updateProgress(today, score)

                // Update stats for each subject in the challenge
                val subjectScores = mutableMapOf<String, Pair<Int, Int>>() // subject -> (correct, total)
                updatedQuestions.forEach { q ->
                    val current = subjectScores[q.subject] ?: Pair(0, 0)
                    val isCorrect = q.userAnswer == q.correctAnswer
                    subjectScores[q.subject] = Pair(
                        current.first + if (isCorrect) 1 else 0,
                        current.second + 1
                    )
                }
                
                // ✅ FIX #13: Fix daily challenge subject score calculation
                // Update stats for each subject
                subjectScores.forEach { (subject, counts) ->
                    // ✅ FIX #29: Add division by zero check
                    val subjectScore = if (counts.second > 0) {
                        (counts.first * 100) / counts.second
                    } else {
                        0
                    }
                    updateStats(subject, subjectScore)
                }
                
                com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeManager", "🎉 completeDailyChallenge() finished — onComplete callback will now fire")
            } catch (e: Exception) {
                com.nishaantech.mathwiz.util.Logger.error("DailyChallengeManager", "❌ Error completing daily challenge", e)
            }
        }
        com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeManager", "🔓 Mutex released")
    }

    /**
     * Update daily challenge progress
     * ✅ FIX #24: Add timezone awareness
     */
    private suspend fun updateProgress(today: String, score: Int) = withContext(Dispatchers.IO) {
        try {
            val currentProgress = getProgress()
            
            val lastCompletedDate = currentProgress.lastCompletedDate
            val yesterday = LocalDate.now(java.time.ZoneId.systemDefault()).minusDays(1).format(DATE_FORMATTER)
            
            // Calculate streak
            val newStreak = if (lastCompletedDate == yesterday) {
                currentProgress.currentStreak + 1
            } else {
                1
            }

            val longestStreak = maxOf(currentProgress.longestStreak, newStreak)

            val updatedProgress = currentProgress.copy(
                totalChallenges = currentProgress.totalChallenges + 1,
                completedChallenges = currentProgress.completedChallenges + 1,
                currentStreak = newStreak,
                longestStreak = longestStreak,
                totalXpEarned = currentProgress.totalXpEarned + 100, // Updated XP reward
                lastCompletedDate = today,
            )

            dataStore.edit { prefs ->
                prefs[DAILY_CHALLENGE_PROGRESS_KEY] = Json.encodeToString(
                    DailyChallengeProgress.serializer(),
                    updatedProgress
                )
            }
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.error("DailyChallengeManager", "Error updating progress", e)
        }
    }

    /**
     * Update daily challenge statistics for a subject
     */
    private suspend fun updateStats(subject: String, score: Int) = withContext(Dispatchers.IO) {
        try {
            val prefs = dataStore.data.first()
            val json = prefs[DAILY_CHALLENGE_STATS_KEY]
            val currentStats: Map<String, DailyChallengeStats> = if (json != null) {
                Json.decodeFromString<Map<String, DailyChallengeStats>>(json)
            } else {
                emptyMap()
            }

            val subjectStats = currentStats[subject] ?: DailyChallengeStats(subject)
            val today = LocalDate.now().format(DATE_FORMATTER)

            val updatedStats = subjectStats.copy(
                completedCount = subjectStats.completedCount + 1,
                totalAttempts = subjectStats.totalAttempts + 1,
                averageScore = (subjectStats.averageScore * subjectStats.totalAttempts + score) / (subjectStats.totalAttempts + 1),
                lastAttemptDate = today,
            )

            val allStats = currentStats.toMutableMap()
            allStats[subject] = updatedStats

            dataStore.edit { prefs ->
                // Convert map to JSON string using kotlinx.serialization
                val jsonString = buildString {
                    append("{")
                    var first = true
                    for ((key, stat) in allStats) {
                        if (!first) append(",")
                        append("\"$key\":")
                        append(Json.encodeToString(DailyChallengeStats.serializer(), stat))
                        first = false
                    }
                    append("}")
                }
                prefs[DAILY_CHALLENGE_STATS_KEY] = jsonString
            }
        } catch (e: Exception) {
            // Silently fail
        }
    }

    /**
     * Get daily challenge progress
     */
    suspend fun getProgress(): DailyChallengeProgress = withContext(Dispatchers.IO) {
        try {
            val prefs = dataStore.data.first()
            val json = prefs[DAILY_CHALLENGE_PROGRESS_KEY]
            if (json != null) {
                Json.decodeFromString<DailyChallengeProgress>(json)
            } else {
                DailyChallengeProgress()
            }
        } catch (e: Exception) {
            DailyChallengeProgress()
        }
    }

    /**
     * Get daily challenge statistics
     */
    suspend fun getStats(): Map<String, DailyChallengeStats> = withContext(Dispatchers.IO) {
        try {
            val prefs = dataStore.data.first()
            val json = prefs[DAILY_CHALLENGE_STATS_KEY]
            if (json != null) {
                Json.decodeFromString<Map<String, DailyChallengeStats>>(json)
            } else {
                emptyMap()
            }
        } catch (e: Exception) {
            emptyMap()
        }
    }

    /**
     * Check if today's challenge is completed
     */
    suspend fun isTodayChallengeCompleted(): Boolean = withContext(Dispatchers.IO) {
        try {
            val challenge = getTodayChallenge() ?: return@withContext false
            challenge.isCompleted
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Get challenge streak status
     */
    suspend fun getStreakStatus(): Pair<Int, Int> = withContext(Dispatchers.IO) {
        try {
            val progress = getProgress()
            Pair(progress.currentStreak, progress.longestStreak)
        } catch (e: Exception) {
            Pair(0, 0)
        }
    }
}
