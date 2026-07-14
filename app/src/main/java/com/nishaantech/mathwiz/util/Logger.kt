package com.nishaantech.mathwiz.util

import android.util.Log
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Comprehensive logging system for the MathWiz app.
 * 
 * Features:
 * - Multiple log levels (DEBUG, INFO, WARNING, ERROR, CRITICAL)
 * - Structured logging with tags and context
 * - Performance tracking
 * - User action tracking
 * - Error tracking with stack traces
 * - Conditional logging based on build type
 */
object Logger {

    enum class Level {
        DEBUG, INFO, WARNING, ERROR, CRITICAL
    }

    private const val TAG = "MathWiz"
    private val dateFormat = SimpleDateFormat("HH:mm:ss.SSS", Locale.US)

    // ── Debug Logging ─────────────────────────────────────────────────────────

    /**
     * Log debug message
     */
    fun debug(tag: String, message: String, throwable: Throwable? = null) {
        log(Level.DEBUG, tag, message, throwable)
    }

    /**
     * Log info message
     */
    fun info(tag: String, message: String, throwable: Throwable? = null) {
        log(Level.INFO, tag, message, throwable)
    }

    /**
     * Log warning message
     */
    fun warning(tag: String, message: String, throwable: Throwable? = null) {
        log(Level.WARNING, tag, message, throwable)
    }

    /**
     * Log error message
     */
    fun error(tag: String, message: String, throwable: Throwable? = null) {
        log(Level.ERROR, tag, message, throwable)
    }

    /**
     * Log critical message
     */
    fun critical(tag: String, message: String, throwable: Throwable? = null) {
        log(Level.CRITICAL, tag, message, throwable)
    }

    // ── User Action Tracking ──────────────────────────────────────────────────

    /**
     * Track user action
     */
    fun trackAction(action: String, details: Map<String, String> = emptyMap()) {
        val detailsStr = details.entries.joinToString(", ") { "${it.key}=${it.value}" }
        val message = if (detailsStr.isNotEmpty()) {
            "ACTION: $action | $detailsStr"
        } else {
            "ACTION: $action"
        }
        info("UserAction", message)
    }

    /**
     * Track screen view
     */
    fun trackScreenView(screenName: String) {
        info("ScreenView", "Navigated to: $screenName")
    }

    /**
     * Track quiz start
     */
    fun trackQuizStart(chapterId: String, setIndex: Int, timedMode: Boolean) {
        trackAction("QuizStart", mapOf(
            "chapter" to chapterId,
            "set" to setIndex.toString(),
            "timedMode" to timedMode.toString()
        ))
    }

    /**
     * Track quiz completion
     */
    fun trackQuizCompletion(chapterId: String, score: Int, correct: Int, total: Int) {
        trackAction("QuizComplete", mapOf(
            "chapter" to chapterId,
            "score" to score.toString(),
            "correct" to correct.toString(),
            "total" to total.toString()
        ))
    }

    /**
     * Log quiz started
     * ✅ DEPRECATED: Use FirebaseAnalyticsManager directly instead
     */
    @Deprecated("Use FirebaseAnalyticsManager.logQuizStart() directly", level = DeprecationLevel.WARNING)
    fun logQuizStarted(chapterId: String, setIndex: Int, timedMode: Boolean) {
        trackQuizStart(chapterId, setIndex, timedMode)
    }

    /**
     * Log quiz completed
     * ✅ DEPRECATED: Use FirebaseAnalyticsManager directly instead
     */
    @Deprecated("Use FirebaseAnalyticsManager.logQuizComplete() directly", level = DeprecationLevel.WARNING)
    fun logQuizCompleted(chapterId: String, score: Int, correct: Int, total: Int, timeTaken: Long = 0) {
        trackQuizCompletion(chapterId, score, correct, total)
    }

    /**
     * Log daily challenge started
     * ✅ DEPRECATED: Use FirebaseAnalyticsManager directly instead
     */
    @Deprecated("Use FirebaseAnalyticsManager directly instead", level = DeprecationLevel.WARNING)
    fun logDailyChallengeStarted(challengeId: String) {
        trackAction("DailyChallengeStart", mapOf("challengeId" to challengeId))
    }

    /**
     * Log daily challenge completed
     * ✅ DEPRECATED: Use FirebaseAnalyticsManager directly instead
     */
    @Deprecated("Use FirebaseAnalyticsManager directly instead", level = DeprecationLevel.WARNING)
    fun logDailyChallengeCompleted(challengeId: String, score: Int, streak: Int) {
        trackAction("DailyChallengeComplete", mapOf(
            "challengeId" to challengeId,
            "score" to score.toString(),
            "streak" to streak.toString()
        ))
    }

    /**
     * Track error occurrence
     */
    fun trackError(errorType: String, message: String, throwable: Throwable? = null) {
        error("ErrorTracking", "[$errorType] $message", throwable)
    }

    // ── Performance Tracking ──────────────────────────────────────────────────

    /**
     * Start performance measurement
     */
    fun startTimer(label: String): Long {
        val startTime = System.currentTimeMillis()
        debug("Performance", "⏱️ START: $label")
        return startTime
    }

    /**
     * End performance measurement and log duration
     */
    fun endTimer(label: String, startTime: Long) {
        val duration = System.currentTimeMillis() - startTime
        val level = when {
            duration > 5000 -> Level.WARNING  // > 5 seconds
            duration > 1000 -> Level.INFO     // > 1 second
            else -> Level.DEBUG
        }
        logWithLevel(level, "Performance", "⏱️ END: $label (${duration}ms)")
    }

    /**
     * Log performance metric
     */
    fun logMetric(name: String, value: Long, unit: String = "ms") {
        info("Metric", "📊 $name: $value$unit")
    }

    // ── Internal Logging ──────────────────────────────────────────────────────

    private fun log(level: Level, tag: String, message: String, throwable: Throwable? = null) {
        logWithLevel(level, tag, message)
        if (throwable != null) {
            logWithLevel(level, tag, throwable.stackTraceToString())
        }
    }

    private fun logWithLevel(level: Level, tag: String, message: String) {
        val timestamp = dateFormat.format(Date())
        val fullTag = "$TAG:$tag"
        val fullMessage = "[$timestamp] $message"

        when (level) {
            Level.DEBUG -> Log.d(fullTag, fullMessage)
            Level.INFO -> Log.i(fullTag, fullMessage)
            Level.WARNING -> Log.w(fullTag, fullMessage)
            Level.ERROR -> Log.e(fullTag, fullMessage)
            Level.CRITICAL -> Log.e(fullTag, "🔴 CRITICAL: $fullMessage")
        }
    }

    // ── Batch Logging ─────────────────────────────────────────────────────────

    /**
     * Log multiple messages at once
     */
    fun logBatch(tag: String, messages: List<String>) {
        messages.forEach { message ->
            info(tag, message)
        }
    }

    /**
     * Log key-value pairs
     */
    fun logKeyValues(tag: String, pairs: Map<String, Any>) {
        val message = pairs.entries.joinToString("\n") { "  ${it.key}: ${it.value}" }
        info(tag, "Key-Value Data:\n$message")
    }
}
