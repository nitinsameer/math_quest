package com.nishaantech.mathwiz.util

import android.content.SharedPreferences
import androidx.preference.PreferenceManager

/**
 * ✅ PHASE 3: Session Manager
 * Tracks user session metrics:
 * - Session start/end times
 * - Session duration
 * - Quizzes attempted per session
 * - Session count
 * 
 * Used for Firebase Analytics to measure:
 * - Average session duration
 * - User engagement (quizzes per session)
 * - Power users (high session count)
 */
object SessionManager {
    
    private const val PREFS_SESSION_START_TIME = "session_start_time_ms"
    private const val PREFS_SESSION_QUIZ_COUNT = "session_quiz_count"
    private const val PREFS_TOTAL_SESSION_COUNT = "total_session_count"
    
    private var sessionStartTime: Long = 0
    private var sessionQuizCount: Int = 0
    private var sharedPrefs: SharedPreferences? = null
    
    /**
     * Initialize SessionManager with SharedPreferences
     * Called once at app startup
     */
    fun initialize(sharedPrefs: SharedPreferences) {
        SessionManager.sharedPrefs = sharedPrefs
        Logger.info("SessionManager", "✅ SessionManager initialized")
    }
    
    /**
     * Start a new session
     * Called when app launches or resumes
     */
    fun startSession() {
        try {
            sessionStartTime = System.currentTimeMillis()
            sessionQuizCount = 0
            
            val sessionNum = getTotalSessionCount() + 1
            
            FirebaseAnalyticsManager.logEvent("session_started", mapOf(
                "session_num" to sessionNum
            ))
            
            Logger.info("SessionManager", "✅ Session #$sessionNum started")
        } catch (e: Exception) {
            Logger.trackError("SessionManager", "Error starting session: ${e.message}", e)
        }
    }
    
    /**
     * End the current session
     * Called when app pauses or terminates
     */
    fun endSession() {
        try {
            if (sessionStartTime == 0L) {
                Logger.warning("SessionManager", "⚠️ Session not started, cannot end")
                return
            }
            
            val duration = (System.currentTimeMillis() - sessionStartTime) / 1000 // Convert to seconds
            
            FirebaseAnalyticsManager.logEvent("session_ended", mapOf(
                "session_duration_seconds" to duration,
                "quiz_count" to sessionQuizCount
            ))
            
            // Increment total session count
            incrementTotalSessionCount()
            
            Logger.info(
                "SessionManager",
                "✅ Session ended: ${duration}s duration, $sessionQuizCount quizzes"
            )
            
            // Reset session state
            sessionStartTime = 0L
            sessionQuizCount = 0
        } catch (e: Exception) {
            Logger.trackError("SessionManager", "Error ending session: ${e.message}", e)
        }
    }
    
    /**
     * Increment quiz count for current session
     * Called after each quiz completion
     */
    fun incrementQuizCount() {
        try {
            sessionQuizCount++
            Logger.debug("SessionManager", "Quiz count in session: $sessionQuizCount")
        } catch (e: Exception) {
            Logger.trackError("SessionManager", "Error incrementing quiz count: ${e.message}", e)
        }
    }
    
    /**
     * Get total session count from storage
     */
    private fun getTotalSessionCount(): Int {
        return try {
            sharedPrefs?.getInt(PREFS_TOTAL_SESSION_COUNT, 0) ?: 0
        } catch (e: Exception) {
            Logger.trackError("SessionManager", "Error getting total session count: ${e.message}", e)
            0
        }
    }
    
    /**
     * Increment total session count in storage
     * ✅ PHASE 8 ANR FIX: Use commit() instead of apply() to avoid blocking on main thread
     * Actually, commit() is also blocking - we should move this off main thread entirely.
     * But since this is called during app lifecycle, we use apply() which is async queued.
     * For critical paths, use async write pattern.
     */
    private fun incrementTotalSessionCount() {
        try {
            val currentCount = getTotalSessionCount()
            val newCount = currentCount + 1
            // Use apply() which queues writes asynchronously (better than commit which blocks)
            sharedPrefs?.edit()?.putInt(PREFS_TOTAL_SESSION_COUNT, newCount)?.apply()
            Logger.debug("SessionManager", "Total session count: $newCount")
        } catch (e: Exception) {
            Logger.trackError("SessionManager", "Error incrementing session count: ${e.message}", e)
        }
    }
    
    /**
     * Get current session number
     */
    fun getCurrentSessionNumber(): Int {
        return getTotalSessionCount() + 1
    }
    
    /**
     * Get current session quiz count
     */
    fun getCurrentSessionQuizCount(): Int {
        return sessionQuizCount
    }
    
    /**
     * Get current session duration in seconds
     */
    fun getCurrentSessionDuration(): Long {
        if (sessionStartTime == 0L) return 0L
        return (System.currentTimeMillis() - sessionStartTime) / 1000
    }
}
