package com.nishaantech.mathwiz.util

import android.content.Context
import android.util.Log
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * CrashReporter provides centralized crash and error logging.
 * Logs are stored locally and can be sent to analytics services.
 */
class CrashReporter(private val context: Context) {

    companion object {
        private const val TAG = "CrashReporter"
        private const val CRASH_LOG_DIR = "crash_logs"
        private const val MAX_LOG_FILES = 10
    }

    private val crashLogDir: File by lazy {
        File(context.filesDir, CRASH_LOG_DIR).apply {
            if (!exists()) mkdirs()
        }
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

            // Log to Logcat
            when (severity) {
                Severity.DEBUG -> Log.d(tag, logMessage)
                Severity.INFO -> Log.i(tag, logMessage)
                Severity.WARNING -> Log.w(tag, logMessage)
                Severity.ERROR -> Log.e(tag, logMessage)
                Severity.CRITICAL -> Log.e(tag, "CRITICAL: $logMessage")
            }

            // Save to file
            saveCrashLog(logMessage, severity)

            // Send to Firebase Crashlytics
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

    /**
     * Save crash log to file
     */
    private fun saveCrashLog(logMessage: String, severity: Severity) {
        try {
            val fileName = "crash_${System.currentTimeMillis()}.log"
            val logFile = File(crashLogDir, fileName)
            logFile.writeText(logMessage)

            // Clean up old logs if exceeding max
            cleanupOldLogs()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save crash log", e)
        }
    }

    /**
     * Clean up old crash logs
     */
    private fun cleanupOldLogs() {
        try {
            val files = crashLogDir.listFiles() ?: return
            if (files.size > MAX_LOG_FILES) {
                files.sortedBy { it.lastModified() }
                    .take(files.size - MAX_LOG_FILES)
                    .forEach { it.delete() }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to cleanup logs", e)
        }
    }

    /**
     * Get all crash logs for debugging
     */
    fun getCrashLogs(): List<String> {
        return try {
            crashLogDir.listFiles()?.map { it.readText() } ?: emptyList()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to read crash logs", e)
            emptyList()
        }
    }

    /**
     * Clear all crash logs
     */
    fun clearCrashLogs() {
        try {
            crashLogDir.listFiles()?.forEach { it.delete() }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to clear crash logs", e)
        }
    }

    enum class Severity {
        DEBUG, INFO, WARNING, ERROR, CRITICAL
    }
}
