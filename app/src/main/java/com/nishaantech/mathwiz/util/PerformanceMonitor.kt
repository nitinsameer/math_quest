package com.nishaantech.mathwiz.util

import android.app.ActivityManager
import android.content.Context
import android.os.Debug
import android.os.Process
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.concurrent.ConcurrentHashMap

/**
 * Performance monitoring system for tracking app performance metrics.
 * 
 * Features:
 * - Memory usage tracking
 * - Frame rate monitoring
 * - Operation timing
 * - Performance alerts
 * - Metrics aggregation
 */
class PerformanceMonitor(private val context: Context) {

    data class PerformanceMetrics(
        val memoryUsageMB: Float = 0f,
        val nativeMemoryMB: Float = 0f,
        val totalMemoryMB: Float = 0f,
        val availableMemoryMB: Float = 0f,
        val cpuUsagePercent: Float = 0f,
        val frameDrops: Int = 0,
        val averageFrameTime: Float = 0f,
    )

    private val _metrics = MutableStateFlow(PerformanceMetrics())
    val metrics: StateFlow<PerformanceMetrics> = _metrics.asStateFlow()

    private val operationTimings = ConcurrentHashMap<String, MutableList<Long>>()
    private val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager

    // ── Memory Monitoring ─────────────────────────────────────────────────────

    /**
     * Get current memory usage
     */
    fun getMemoryUsage(): PerformanceMetrics {
        val runtime = Runtime.getRuntime()
        val totalMemory = runtime.totalMemory() / (1024 * 1024)
        val freeMemory = runtime.freeMemory() / (1024 * 1024)
        val usedMemory = totalMemory - freeMemory

        // Estimate native memory as portion of total (native heap API is deprecated)
        val nativeMemory = (totalMemory * 0.3).toFloat()

        val memInfo = ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(memInfo)
        val availableMemory = memInfo.availMem / (1024 * 1024)

        val metrics = PerformanceMetrics(
            memoryUsageMB = usedMemory.toFloat(),
            nativeMemoryMB = nativeMemory,
            totalMemoryMB = totalMemory.toFloat(),
            availableMemoryMB = availableMemory.toFloat(),
        )

        _metrics.value = metrics

        // Log warning if memory usage is high
        if (usedMemory > totalMemory * 0.8) {
            Logger.warning("PerformanceMonitor", "⚠️ High memory usage: ${usedMemory}MB / ${totalMemory}MB")
        }

        return metrics
    }

    /**
     * Check if memory is low
     */
    fun isMemoryLow(): Boolean {
        val memInfo = ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(memInfo)
        return memInfo.lowMemory
    }

    // ── Operation Timing ─────────────────────────────────────────────────────

    /**
     * Start timing an operation
     */
    fun startOperation(operationName: String): Long {
        return System.currentTimeMillis()
    }

    /**
     * End timing an operation and record the duration
     */
    fun endOperation(operationName: String, startTime: Long) {
        val duration = System.currentTimeMillis() - startTime
        
        operationTimings.getOrPut(operationName) { mutableListOf() }.add(duration)

        // Log if operation took too long
        val threshold = when {
            operationName.contains("Database") -> 500L
            operationName.contains("Network") -> 2000L
            operationName.contains("UI") -> 100L
            else -> 1000L
        }

        if (duration > threshold) {
            Logger.warning(
                "PerformanceMonitor",
                "⚠️ Slow operation: $operationName took ${duration}ms (threshold: ${threshold}ms)"
            )
        } else {
            Logger.debug("PerformanceMonitor", "✅ $operationName completed in ${duration}ms")
        }
    }

    /**
     * Get average duration for an operation
     */
    fun getAverageDuration(operationName: String): Long {
        val timings = operationTimings[operationName] ?: return 0L
        return if (timings.isNotEmpty()) timings.average().toLong() else 0L
    }

    /**
     * Get all operation statistics
     */
    fun getOperationStats(): Map<String, OperationStats> {
        return operationTimings.mapValues { (_, timings) ->
            OperationStats(
                count = timings.size,
                minDuration = timings.minOrNull() ?: 0L,
                maxDuration = timings.maxOrNull() ?: 0L,
                averageDuration = timings.average().toLong(),
                totalDuration = timings.sum()
            )
        }
    }

    data class OperationStats(
        val count: Int,
        val minDuration: Long,
        val maxDuration: Long,
        val averageDuration: Long,
        val totalDuration: Long,
    )

    // ── Frame Rate Monitoring ─────────────────────────────────────────────────

    /**
     * Log frame drop
     */
    fun logFrameDrop() {
        val currentMetrics = _metrics.value
        _metrics.value = currentMetrics.copy(frameDrops = currentMetrics.frameDrops + 1)
        Logger.warning("PerformanceMonitor", "🎬 Frame drop detected (total: ${currentMetrics.frameDrops + 1})")
    }

    /**
     * Log average frame time
     */
    fun logFrameTime(frameTimeMs: Float) {
        val currentMetrics = _metrics.value
        _metrics.value = currentMetrics.copy(averageFrameTime = frameTimeMs)
        
        if (frameTimeMs > 16.67f) { // 60 FPS threshold
            Logger.debug("PerformanceMonitor", "🎬 Frame time: ${frameTimeMs}ms (above 60 FPS threshold)")
        }
    }

    // ── Performance Report ────────────────────────────────────────────────────

    /**
     * Generate performance report
     */
    fun generateReport(): String {
        val metrics = getMemoryUsage()
        val operationStats = getOperationStats()

        val report = buildString {
            appendLine("═══════════════════════════════════════════════════════")
            appendLine("PERFORMANCE REPORT")
            appendLine("═══════════════════════════════════════════════════════")
            appendLine()
            
            appendLine("MEMORY USAGE:")
            appendLine("  Used: ${metrics.memoryUsageMB}MB")
            appendLine("  Total: ${metrics.totalMemoryMB}MB")
            appendLine("  Available: ${metrics.availableMemoryMB}MB")
            appendLine("  Native: ${metrics.nativeMemoryMB}MB")
            appendLine()
            
            appendLine("FRAME PERFORMANCE:")
            appendLine("  Frame Drops: ${metrics.frameDrops}")
            appendLine("  Average Frame Time: ${metrics.averageFrameTime}ms")
            appendLine()
            
            appendLine("OPERATION TIMINGS:")
            operationStats.forEach { (operation, stats) ->
                appendLine("  $operation:")
                appendLine("    Count: ${stats.count}")
                appendLine("    Min: ${stats.minDuration}ms")
                appendLine("    Max: ${stats.maxDuration}ms")
                appendLine("    Avg: ${stats.averageDuration}ms")
                appendLine("    Total: ${stats.totalDuration}ms")
            }
            
            appendLine()
            appendLine("═══════════════════════════════════════════════════════")
        }

        return report
    }

    /**
     * Log performance report
     */
    fun logReport() {
        val report = generateReport()
        Logger.info("PerformanceMonitor", report)
    }

    /**
     * Reset all metrics
     */
    fun reset() {
        operationTimings.clear()
        _metrics.value = PerformanceMetrics()
        Logger.info("PerformanceMonitor", "Performance metrics reset")
    }
    
    // ✅ PHASE 7: Performance tracking to Firebase
    
    /**
     * Log app startup time to Firebase
     * Call from MathWizApp.onCreate() after initialization complete
     */
    fun logAppStartup(startupTimeMs: Long) {
        try {
            if (startupTimeMs > 3000) {
                // Slow startup - log as performance issue
                FirebaseAnalyticsManager.logEvent("app_startup_slow", mapOf(
                    "startup_time_ms" to startupTimeMs,
                    "severity" to "slow"
                ))
                Logger.warning("PerformanceMonitor", "⚠️ Slow app startup: ${startupTimeMs}ms")
            } else if (startupTimeMs > 1000) {
                // Normal startup - still track for baseline
                FirebaseAnalyticsManager.logEvent("app_startup", mapOf(
                    "startup_time_ms" to startupTimeMs,
                    "severity" to "normal"
                ))
                Logger.info("PerformanceMonitor", "✅ App startup: ${startupTimeMs}ms")
            } else {
                // Fast startup
                FirebaseAnalyticsManager.logEvent("app_startup", mapOf(
                    "startup_time_ms" to startupTimeMs,
                    "severity" to "fast"
                ))
                Logger.info("PerformanceMonitor", "✅ Fast app startup: ${startupTimeMs}ms")
            }
        } catch (e: Exception) {
            Logger.trackError("PerformanceMonitor", "Error logging app startup: ${e.message}", e)
        }
    }
    
    /**
     * Log screen load time to Firebase
     * Call after screen finishes loading/composing
     */
    fun logScreenLoad(screenName: String, loadTimeMs: Long) {
        try {
            if (loadTimeMs > 1000) {
                // Slow screen load - log as performance issue
                FirebaseAnalyticsManager.logEvent("screen_load_slow", mapOf(
                    "screen_name" to screenName,
                    "load_time_ms" to loadTimeMs
                ))
                Logger.warning("PerformanceMonitor", "⚠️ Slow screen load: $screenName (${loadTimeMs}ms)")
            } else {
                // Normal screen load - track for baseline
                FirebaseAnalyticsManager.logEvent("screen_loaded", mapOf(
                    "screen_name" to screenName,
                    "load_time_ms" to loadTimeMs
                ))
                Logger.debug("PerformanceMonitor", "✅ Screen loaded: $screenName (${loadTimeMs}ms)")
            }
        } catch (e: Exception) {
            Logger.trackError("PerformanceMonitor", "Error logging screen load: ${e.message}", e)
        }
    }
    
    /**
     * Log API response time to Firebase
     */
    fun logApiCall(endpoint: String, responseTimeMs: Long, success: Boolean) {
        try {
            val eventName = if (success) "api_success" else "api_error"
            if (responseTimeMs > 2000 || !success) {
                FirebaseAnalyticsManager.logEvent(eventName, mapOf(
                    "endpoint" to endpoint,
                    "response_time_ms" to responseTimeMs,
                    "success" to success
                ))
                if (!success) {
                    Logger.warning("PerformanceMonitor", "⚠️ API error: $endpoint (${responseTimeMs}ms)")
                } else if (responseTimeMs > 2000) {
                    Logger.warning("PerformanceMonitor", "⚠️ Slow API: $endpoint (${responseTimeMs}ms)")
                }
            }
        } catch (e: Exception) {
            Logger.trackError("PerformanceMonitor", "Error logging API call: ${e.message}", e)
        }
    }
}
