package com.nishaantech.mathwiz.util

import android.util.Log
import kotlinx.coroutines.delay
import kotlin.math.min

/**
 * ErrorRecovery provides automatic retry logic with exponential backoff.
 * Helps recover from transient failures gracefully.
 */
object ErrorRecovery {

    private const val TAG = "ErrorRecovery"

    /**
     * Retry configuration
     */
    data class RetryConfig(
        val maxAttempts: Int = 3,
        val initialDelayMs: Long = 100L,
        val maxDelayMs: Long = 5000L,
        val backoffMultiplier: Double = 2.0,
        val jitterFraction: Double = 0.1 // 10% jitter
    )

    /**
     * Retry result
     */
    sealed class RetryResult<T> {
        data class Success<T>(val value: T) : RetryResult<T>()
        data class Failure<T>(val exception: Exception, val attempts: Int) : RetryResult<T>()
    }

/**
 * Execute operation with automatic retry and exponential backoff
 */
suspend inline fun <T> retryWithBackoff(
    config: ErrorRecovery.RetryConfig = ErrorRecovery.RetryConfig(),
    crossinline operation: suspend () -> T
): ErrorRecovery.RetryResult<T> {
    var lastException: Exception? = null
    var delay = config.initialDelayMs

    repeat(config.maxAttempts) { attempt ->
        try {
            val result = operation()
            if (attempt > 0) {
                Logger.debug("ErrorRecovery", "Operation succeeded on attempt ${attempt + 1}")
            }
            return ErrorRecovery.RetryResult.Success(result)
        } catch (e: Exception) {
            lastException = e
            Logger.warning("ErrorRecovery", "Attempt ${attempt + 1} failed: ${e.message}")

            if (attempt < config.maxAttempts - 1) {
                // Calculate delay with jitter
                val jitter = (delay * config.jitterFraction * Math.random()).toLong()
                val actualDelay = delay + jitter
                delay(actualDelay)

                // Exponential backoff for next attempt
                delay = (delay * config.backoffMultiplier).toLong()
                    .coerceAtMost(config.maxDelayMs)
            }
        }
    }

    return ErrorRecovery.RetryResult.Failure(
        lastException ?: Exception("Unknown error"),
        config.maxAttempts
    )
}

    /**
     * Execute operation with retry, returning null on failure
     */
    suspend inline fun <T> retryOrNull(
        config: RetryConfig = RetryConfig(),
        crossinline operation: suspend () -> T
    ): T? {
        return when (val result = retryWithBackoff(config, operation)) {
            is RetryResult.Success -> result.value
            is RetryResult.Failure -> null
        }
    }

    /**
     * Execute operation with retry, returning default value on failure
     */
    suspend inline fun <T> retryOrDefault(
        default: T,
        config: RetryConfig = RetryConfig(),
        crossinline operation: suspend () -> T
    ): T {
        return when (val result = retryWithBackoff(config, operation)) {
            is RetryResult.Success -> result.value
            is RetryResult.Failure -> default
        }
    }

    /**
     * Execute operation with retry, throwing exception on failure
     */
    suspend inline fun <T> retryOrThrow(
        config: RetryConfig = RetryConfig(),
        crossinline operation: suspend () -> T
    ): T {
        return when (val result = retryWithBackoff(config, operation)) {
            is RetryResult.Success -> result.value
            is RetryResult.Failure -> throw result.exception
        }
    }

    /**
     * Retry configuration presets
     */
    object Presets {
        val QUICK = RetryConfig(
            maxAttempts = 2,
            initialDelayMs = 50L,
            maxDelayMs = 500L
        )

        val STANDARD = RetryConfig(
            maxAttempts = 3,
            initialDelayMs = 100L,
            maxDelayMs = 5000L
        )

        val AGGRESSIVE = RetryConfig(
            maxAttempts = 5,
            initialDelayMs = 50L,
            maxDelayMs = 10000L
        )

        val PATIENT = RetryConfig(
            maxAttempts = 10,
            initialDelayMs = 500L,
            maxDelayMs = 30000L
        )
    }
}

/**
 * Circuit breaker pattern for preventing cascading failures
 */
class CircuitBreaker(
    private val failureThreshold: Int = 5,
    private val successThreshold: Int = 2,
    private val timeoutMs: Long = 60000L // 1 minute
) {

    enum class State {
        CLOSED,      // Normal operation
        OPEN,        // Failing, reject requests
        HALF_OPEN    // Testing if service recovered
    }

    private var state = State.CLOSED
    private var failureCount = 0
    private var successCount = 0
    private var lastFailureTime = 0L

    /**
     * Check if operation is allowed
     */
    fun canExecute(): Boolean {
        return when (state) {
            State.CLOSED -> true
            State.OPEN -> {
                // Check if timeout has passed
                if (System.currentTimeMillis() - lastFailureTime > timeoutMs) {
                    state = State.HALF_OPEN
                    successCount = 0
                    true
                } else {
                    false
                }
            }
            State.HALF_OPEN -> true
        }
    }

    /**
     * Record successful operation
     */
    fun recordSuccess() {
        failureCount = 0

        when (state) {
            State.CLOSED -> {} // Stay closed
            State.HALF_OPEN -> {
                successCount++
                if (successCount >= successThreshold) {
                    state = State.CLOSED
                    Logger.debug("ErrorRecovery", "Circuit breaker closed - service recovered")
                }
            }
            State.OPEN -> {} // Shouldn't happen
        }
    }

    /**
     * Record failed operation
     */
    fun recordFailure() {
        failureCount++
        lastFailureTime = System.currentTimeMillis()

        when (state) {
            State.CLOSED -> {
                if (failureCount >= failureThreshold) {
                    state = State.OPEN
                    Logger.error("ErrorRecovery", "Circuit breaker opened - too many failures")
                }
            }
            State.HALF_OPEN -> {
                state = State.OPEN
                Logger.error("ErrorRecovery", "Circuit breaker reopened - recovery failed")
            }
            State.OPEN -> {} // Stay open
        }
    }

    /**
     * Get current state
     */
    fun getState(): State = state

    /**
     * Reset circuit breaker
     */
    fun reset() {
        state = State.CLOSED
        failureCount = 0
        successCount = 0
        lastFailureTime = 0L
    }
}

/**
 * Fallback strategy for graceful degradation
 */
sealed class FallbackStrategy<T> {
    data class ReturnDefault<T>(val value: T) : FallbackStrategy<T>()
    class ReturnNull<T> : FallbackStrategy<T>()
    data class ReturnEmpty<T>(val value: T) : FallbackStrategy<T>()
    data class Throw<T>(val exception: Exception) : FallbackStrategy<T>()
}

/**
 * Execute operation with fallback strategy
 */
suspend inline fun <T> executeWithFallback(
    strategy: FallbackStrategy<T>,
    crossinline operation: suspend () -> T
): T? {
    return try {
        operation()
    } catch (e: Exception) {
        Logger.error("ErrorRecovery", "Operation failed, applying fallback strategy", e)
        when (strategy) {
            is FallbackStrategy.ReturnDefault -> strategy.value
            is FallbackStrategy.ReturnNull -> null
            is FallbackStrategy.ReturnEmpty -> strategy.value
            is FallbackStrategy.Throw -> throw strategy.exception
        }
    }
}
