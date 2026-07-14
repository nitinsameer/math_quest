package com.nishaantech.mathwiz.util

import android.content.Context
import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics
import com.nishaantech.mathwiz.BuildConfig
import com.nishaantech.mathwiz.MathWizApp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object FirebaseAnalyticsManager {

    private lateinit var analytics: FirebaseAnalytics
    private var isInitialized = false
    private var appContext: Context? = null

    fun initialize(context: Context) {
        if (!BuildConfig.ENABLE_ANALYTICS) {
            return
        }
        
        appContext = context.applicationContext
        analytics = FirebaseAnalytics.getInstance(context)
        analytics.setAnalyticsCollectionEnabled(true)
        isInitialized = true
    }

    fun logEvent(eventName: String, params: Map<String, Any> = emptyMap()) {
        if (!isInitialized || !BuildConfig.ENABLE_ANALYTICS) return
        
        // ✅ SHOULD FIX #5: Validate event name and parameters
        if (!isValidEventName(eventName)) {
            Logger.warning("FirebaseAnalyticsManager", "⚠️ Invalid event name: '$eventName' (must be 1-40 chars, alphanumeric + underscore)")
            return
        }
        
        if (!isValidEventParams(params)) {
            Logger.warning("FirebaseAnalyticsManager", "⚠️ Invalid event parameters for '$eventName' (max 25 params, max 100 chars per value)")
            return
        }
        
        // ✅ FIX #2: Use application scope instead of GlobalScope
        // This ensures proper lifecycle management and prevents memory leaks
        val app = appContext?.applicationContext as? MathWizApp
        if (app != null) {
            app.getApplicationScope().launch(Dispatchers.IO) {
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
    }

    fun logScreenView(screenName: String, screenClass: String = "") {
        if (!isInitialized || !BuildConfig.ENABLE_ANALYTICS) return
        
        // ✅ FIX #2: Use application scope instead of GlobalScope
        val app = appContext?.applicationContext as? MathWizApp
        if (app != null) {
            app.getApplicationScope().launch(Dispatchers.IO) {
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
    
    // ✅ PHASE 6: Error tracking methods
    
    /**
     * Log quiz failure
     */
    fun logQuizFailed(reason: String, errorCode: String = "", score: Int = 0) {
        val params = mutableMapOf(
            "reason" to reason,
            "error_code" to errorCode
        )
        if (score > 0) params["score"] = score.toString()
        logEvent("quiz_failed", params)
    }
    
    /**
     * Log network error
     */
    fun logNetworkError(errorType: String, retryable: Boolean = false) {
        logEvent("network_error", mapOf(
            "error_type" to errorType,
            "retry_possible" to retryable
        ))
    }
    
    /**
     * Log feature error
     */
    fun logFeatureError(feature: String, errorCode: String, message: String = "") {
        val params = mutableMapOf(
            "feature" to feature,
            "error_code" to errorCode
        )
        if (message.isNotEmpty()) params["error_message"] = message
        logEvent("feature_error", params)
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

    // ✅ SHOULD FIX #5: Event validation helpers
    
    /**
     * Validate event name according to Firebase Analytics requirements:
     * - 1-40 characters
     * - Alphanumeric and underscore only
     * - Must start with letter or underscore
     */
    private fun isValidEventName(eventName: String): Boolean {
        if (eventName.isEmpty() || eventName.length > 40) {
            return false
        }
        
        // Must start with letter or underscore
        if (!eventName[0].isLetter() && eventName[0] != '_') {
            return false
        }
        
        // All characters must be alphanumeric or underscore
        return eventName.all { it.isLetterOrDigit() || it == '_' }
    }
    
    /**
     * Validate event parameters according to Firebase Analytics requirements:
     * - Max 25 parameters
     * - Parameter names: 1-40 chars, alphanumeric + underscore
     * - Parameter values: max 100 chars
     */
    private fun isValidEventParams(params: Map<String, Any>): Boolean {
        // Max 25 parameters
        if (params.size > 25) {
            return false
        }
        
        // Validate each parameter
        params.forEach { (key, value) ->
            // Validate parameter name
            if (key.isEmpty() || key.length > 40) {
                return false
            }
            
            if (!key[0].isLetter() && key[0] != '_') {
                return false
            }
            
            if (!key.all { it.isLetterOrDigit() || it == '_' }) {
                return false
            }
            
            // Validate parameter value (max 100 chars)
            val valueStr = when (value) {
                is String -> value
                else -> value.toString()
            }
            
            if (valueStr.length > 100) {
                return false
            }
        }
        
        return true
    }
}
