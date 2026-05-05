package com.nishaantech.mathwiz.util

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * RateLimiter prevents abuse by limiting the frequency of operations.
 * Useful for preventing rapid-fire requests, quiz submissions, etc.
 */
open class RateLimiter(
    protected val maxRequests: Int = 10,
    protected val windowMs: Long = 1000L
) {

    private val requestTimestamps = mutableListOf<Long>()
    private val mutex = Mutex()

    /**
     * Check if an operation is allowed
     * Returns true if within rate limit, false if exceeded
     */
    suspend fun allowRequest(): Boolean = mutex.withLock {
        val now = System.currentTimeMillis()
        
        // Remove old timestamps outside the window
        requestTimestamps.removeAll { now - it > windowMs }

        return if (requestTimestamps.size < maxRequests) {
            requestTimestamps.add(now)
            true
        } else {
            false
        }
    }

    /**
     * Get time until next request is allowed (in milliseconds)
     */
    suspend fun getWaitTimeMs(): Long = mutex.withLock {
        if (requestTimestamps.isEmpty()) return 0L
        
        val now = System.currentTimeMillis()
        val oldestRequest = requestTimestamps.first()
        val timeSinceOldest = now - oldestRequest
        
        return if (timeSinceOldest < windowMs) {
            windowMs - timeSinceOldest
        } else {
            0L
        }
    }

    /**
     * Reset the rate limiter
     */
    suspend fun reset() = mutex.withLock {
        requestTimestamps.clear()
    }

    /**
     * Get current request count
     */
    suspend fun getRequestCount(): Int = mutex.withLock {
        val now = System.currentTimeMillis()
        requestTimestamps.removeAll { now - it > windowMs }
        return requestTimestamps.size
    }
}

/**
 * Per-user rate limiter for tracking multiple users
 */
class PerUserRateLimiter(
    private val maxRequests: Int = 10,
    private val windowMs: Long = 1000L
) {

    private val limiters = mutableMapOf<String, RateLimiter>()
    private val mutex = Mutex()

    /**
     * Check if operation is allowed for a specific user
     */
    suspend fun allowRequest(userId: String): Boolean = mutex.withLock {
        val limiter = limiters.getOrPut(userId) {
            RateLimiter(maxRequests, windowMs)
        }
        return limiter.allowRequest()
    }

    /**
     * Get wait time for a specific user
     */
    suspend fun getWaitTimeMs(userId: String): Long = mutex.withLock {
        val limiter = limiters[userId] ?: return 0L
        return limiter.getWaitTimeMs()
    }

    /**
     * Reset limiter for a specific user
     */
    suspend fun reset(userId: String) = mutex.withLock {
        limiters[userId]?.reset()
    }

    /**
     * Reset all limiters
     */
    suspend fun resetAll() = mutex.withLock {
        limiters.clear()
    }

    /**
     * Clean up old limiters (for long-running apps)
     */
    suspend fun cleanup() = mutex.withLock {
        // Remove limiters that haven't been used recently
        val now = System.currentTimeMillis()
        limiters.entries.removeAll { (_, limiter) ->
            // This is a simple cleanup - in production, track last access time
            true
        }
    }
}

/**
 * Specialized rate limiter for quiz submissions
 * Prevents rapid-fire answer submissions
 */
class QuizSubmissionRateLimiter(
    maxSubmissions: Int = 5,
    windowMs: Long = 5000L // 5 seconds
) : RateLimiter(maxSubmissions, windowMs) {

    /**
     * Check if quiz submission is allowed
     */
    suspend fun canSubmitAnswer(): Boolean = allowRequest()

    /**
     * Get time until next submission is allowed
     */
    suspend fun getTimeUntilNextSubmission(): Long = getWaitTimeMs()
}

/**
 * Specialized rate limiter for API calls (for future use)
 */
class ApiRateLimiter(
    maxRequests: Int = 100,
    windowMs: Long = 60000L // 1 minute
) : RateLimiter(maxRequests, windowMs) {

    /**
     * Check if API call is allowed
     */
    suspend fun canMakeRequest(): Boolean = allowRequest()

    /**
     * Get remaining requests in current window
     */
    suspend fun getRemainingRequests(): Int {
        val count = getRequestCount()
        return maxOf(0, maxRequests - count)
    }
}
