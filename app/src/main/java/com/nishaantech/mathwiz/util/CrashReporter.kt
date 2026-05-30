package com.nishaantech.mathwiz.util

import android.content.Context
import android.util.Log
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * CrashReporter provides centralized crash and error logging.
 * ✅ FIX #39: Removed local file storage for privacy compliance
 * All crashes are sent to Firebase Crashlytics only (no local persistence)
 */
class CrashReporter(private val context: Context) {

    companion object {
        private const val TAG = "CrashReporter"
    }

    /**
     * Log a crash or exception
     */
    fun logCrash(
        exception: Throwable,
        tag: String = "App",
        severity: Severity = Severity.ERROR,
        context: String = ""
    ) {
        try {
            val timestamp = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(Date())
            val stackTrace = exception.stackTraceToString()
            
            val logMessage = buildString {
                appendLine("[$timestamp] $severity - $tag")
                if (context.isNotEmpty()) {
                    appendLine("Context: $context")
                }
                appendLine("Exception: ${exception.javaClass.simpleName}")
                appendLine("Message: ${exception.message}")
                appendLine("Stack Trace:")
                appendLine(stackTrace)
                appendLine("-".repeat(80))
            }

            // Log to Logcat (ephemeral, not persisted)
            when (severity) {
                Severity.DEBUG -> Log.d(tag, logMessage)
                Severity.INFO -> Log.i(tag, logMessage)
                Severity.WARNING -> Log.w(tag, logMessage)
                Severity.ERROR -> Log.e(tag, logMessage)
                Severity.CRITICAL -> Log.e(tag, "CRITICAL: $logMessage")
            }

            // ✅ FIX #39: Send to Firebase Crashlytics only (no local storage)
            when (severity) {
                Severity.CRITICAL, Severity.ERROR -> {
                    FirebaseCrashlyticsManager.recordException(exception, tag)
                }
                Severity.WARNING -> {
                    FirebaseCrashlyticsManager.recordError(exception.message ?: "Warning", exception, tag)
                }
                else -> {
                    FirebaseCrashlyticsManager.log("[$tag] $logMessage")
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to log crash", e)
        }
    }

    /**
     * Log a non-fatal error
     */
    fun logError(
        message: String,
        exception: Throwable? = null,
        tag: String = "App",
        context: String = ""
    ) {
        logCrash(
            exception = exception ?: Exception(message),
            tag = tag,
            severity = Severity.ERROR,
            context = context
        )
    }

    /**
     * Log a warning
     */
    fun logWarning(
        message: String,
        tag: String = "App",
        context: String = ""
    ) {
        logCrash(
            exception = Exception(message),
            tag = tag,
            severity = Severity.WARNING,
            context = context
        )
    }

    enum class Severity {
        DEBUG, INFO, WARNING, ERROR, CRITICAL
    }
}
