package com.nishaantech.mathwiz.util

import android.content.Context
import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics
import com.nishaantech.mathwiz.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

object FirebaseAnalyticsManager {

    private lateinit var analytics: FirebaseAnalytics
    private var isInitialized = false

    fun initialize(context: Context) {
        if (!BuildConfig.ENABLE_ANALYTICS) {
            return
        }
        
        analytics = FirebaseAnalytics.getInstance(context)
        analytics.setAnalyticsCollectionEnabled(true)
        isInitialized = true
    }

    fun logEvent(eventName: String, params: Map<String, Any> = emptyMap()) {
        if (!isInitialized || !BuildConfig.ENABLE_ANALYTICS) return
        
        // ✅ FIX: Dispatch to background thread to prevent main thread blocking
        GlobalScope.launch(Dispatchers.IO) {
            try {
                val bundle = Bundle().apply {
                    params.forEach { (key, value) ->
                        when (value) {
                            is String -> putString(key, value)
                            is Int -> putInt(key, value)
                            is Long -> putLong(key, value)
                            is Double -> putDouble(key, value)
                            is Boolean -> putBoolean(key, value)
                            else -> putString(key, value.toString())
                        }
                    }
                }
                analytics.logEvent(eventName, bundle)
            } catch (e: Exception) {
                // Silently fail to prevent crashes
            }
        }
    }

    fun logScreenView(screenName: String, screenClass: String = "") {
        if (!isInitialized || !BuildConfig.ENABLE_ANALYTICS) return
        
        // ✅ FIX: Dispatch to background thread to prevent main thread blocking
        GlobalScope.launch(Dispatchers.IO) {
            try {
                val bundle = Bundle().apply {
                    putString(FirebaseAnalytics.Param.SCREEN_NAME, screenName)
                    if (screenClass.isNotEmpty()) {
                        putString(FirebaseAnalytics.Param.SCREEN_CLASS, screenClass)
                    }
                }
                analytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle)
            } catch (e: Exception) {
                // Silently fail to prevent crashes
            }
        }
    }

    fun logQuizStart(chapterId: String, setIndex: Int, timedMode: Boolean) {
        logEvent("quiz_start", mapOf(
            "chapter_id" to chapterId,
            "set_index" to setIndex,
            "timed_mode" to timedMode
        ))
    }

    fun logQuizStarted(chapterId: String, chapterName: String, difficulty: String) {
        logEvent("quiz_started", mapOf(
            "chapter_id" to chapterId,
            "chapter_name" to chapterName,
            "difficulty" to difficulty
        ))
    }

    fun logQuizComplete(chapterId: String, score: Int, correct: Int, total: Int, timeTaken: Long) {
        logEvent("quiz_complete", mapOf(
            "chapter_id" to chapterId,
            "score" to score,
            "correct" to correct,
            "total" to total,
            "time_taken" to timeTaken
        ))
    }

    fun logQuizCompleted(chapterId: String, chapterName: String, score: Int, correct: Int, total: Int, difficulty: String) {
        logEvent("quiz_completed", mapOf(
            "chapter_id" to chapterId,
            "chapter_name" to chapterName,
            "score" to score,
            "correct" to correct,
            "total" to total,
            "difficulty" to difficulty
        ))
    }

    fun logLevelUp(newLevel: Int, totalXp: Int) {
        logEvent(FirebaseAnalytics.Event.LEVEL_UP, mapOf(
            "level" to newLevel,
            "total_xp" to totalXp
        ))
    }

    fun logBadgeEarned(badgeId: String, badgeName: String) {
        logEvent("badge_earned", mapOf(
            "badge_id" to badgeId,
            "badge_name" to badgeName
        ))
    }

    fun logSessionStart() {
        logEvent("session_start")
    }

    fun logDailyChallengeStarted(challengeId: String, difficulty: String) {
        logEvent("daily_challenge_started", mapOf(
            "challenge_id" to challengeId,
            "difficulty" to difficulty
        ))
    }

    fun logDailyChallengeCompleted(challengeId: String, score: Int, streak: Int) {
        logEvent("daily_challenge_completed", mapOf(
            "challenge_id" to challengeId,
            "score" to score,
            "streak" to streak
        ))
    }

    /**
     * DO NOT USE - Setting user IDs is prohibited for kids apps.
     * This method is disabled to ensure COPPA compliance.
     */
    @Deprecated("Setting user IDs is prohibited for kids apps", level = DeprecationLevel.ERROR)
    fun setUserId(userId: String) {
        // Intentionally disabled for COPPA compliance
        // Kids apps must not collect or transmit personally identifiable information
    }

    /**
     * DO NOT USE - Setting user properties is prohibited for kids apps.
     * This method is disabled to ensure COPPA compliance.
     */
    @Deprecated("Setting user properties is prohibited for kids apps", level = DeprecationLevel.ERROR)
    fun setUserProperty(name: String, value: String) {
        // Intentionally disabled for COPPA compliance
        // Kids apps must not collect or transmit personally identifiable information
    }
}
