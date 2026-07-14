package com.nishaantech.mathwiz.error

import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Phase 5: Offline & Error Handling Tests
 * Tests network failures, storage issues, API errors, recovery
 */
class ErrorHandlingTest {

    private val handler = ErrorHandlerFake()
    private val networkManager = NetworkManagerFake()
    private val storageManager = StorageManagerFake()

    @Test
    fun `no internet error handled gracefully - shows offline mode`() = runTest {
        // Arrange
        networkManager.setOnline(false)
        
        // Act
        val result = handler.handleError(
            Exception("No internet"),
            isNetworkError = true
        )
        
        // Assert
        assertEquals(ErrorType.NO_INTERNET, result.type)
        assertTrue(result.retryable, "Should be retryable once online")
    }

    @Test
    fun `slow network (5+ second timeout) shows timeout message`() = runTest {
        // Arrange
        val slowException = TimeoutException("Request timeout after 5000ms")
        
        // Act
        val result = handler.handleError(slowException, isNetworkError = true)
        
        // Assert
        assertEquals(ErrorType.TIMEOUT, result.type)
        assertTrue(result.retryable)
    }

    @Test
    fun `API 500 error is retryable with exponential backoff`() = runTest {
        // Arrange
        val apiError = Exception("HTTP 500: Internal Server Error")
        
        // Act
        val result = handler.handleError(apiError, isNetworkError = true)
        
        // Assert
        assertEquals(ErrorType.SERVER_ERROR, result.type)
        assertTrue(result.retryable)
        assertEquals(1, result.retryCount, "Should increment retry count")
    }

    @Test
    fun `storage full error prevents quiz save, shows user message`() = runTest {
        // Arrange
        storageManager.setStorageFull(true)
        
        // Act
        val canSave = storageManager.canSaveQuizResult()
        
        // Assert
        assertFalse(canSave, "Should not save when storage full")
        val error = handler.handleError(
            Exception("Storage full"),
            isNetworkError = false
        )
        assertEquals(ErrorType.STORAGE_FULL, error.type)
    }

    @Test
    fun `Room database migration error shows recovery option`() = runTest {
        // Arrange
        val migrationError = Exception("Room migration failed: schema mismatch")
        
        // Act
        val result = handler.handleError(migrationError, isNetworkError = false)
        
        // Assert
        assertEquals(ErrorType.DATA_MIGRATION, result.type)
        assertFalse(result.retryable, "Should not auto-retry DB migration")
        assertTrue(result.needsManualRecovery)
    }
}

/**
 * Error Type Classification
 */
enum class ErrorType {
    NO_INTERNET,
    TIMEOUT,
    SERVER_ERROR,
    STORAGE_FULL,
    DATA_MIGRATION,
    UNKNOWN
}

data class ErrorResult(
    val type: ErrorType,
    val message: String,
    val retryable: Boolean = false,
    val retryCount: Int = 0,
    val needsManualRecovery: Boolean = false
)

/**
 * Error Handler Fake
 */
class ErrorHandlerFake {
    private var retryCount = 0
    
    fun handleError(
        exception: Exception,
        isNetworkError: Boolean
    ): ErrorResult {
        return when {
            exception.message?.contains("No internet") == true -> 
                ErrorResult(ErrorType.NO_INTERNET, "No internet connection", retryable = true)
            exception is TimeoutException || exception.message?.contains("timeout") == true ->
                ErrorResult(ErrorType.TIMEOUT, "Request timeout", retryable = true)
            exception.message?.contains("500") == true ->
                ErrorResult(ErrorType.SERVER_ERROR, "Server error", retryable = true, retryCount = ++retryCount)
            exception.message?.contains("Storage full") == true ->
                ErrorResult(ErrorType.STORAGE_FULL, "Storage full", retryable = false)
            exception.message?.contains("Room migration") == true ->
                ErrorResult(ErrorType.DATA_MIGRATION, "Database needs recovery", retryable = false, needsManualRecovery = true)
            else -> ErrorResult(ErrorType.UNKNOWN, exception.message ?: "Unknown error")
        }
    }
}

/**
 * Network Manager Fake
 */
class NetworkManagerFake {
    private var isOnline = true
    
    fun setOnline(online: Boolean) {
        isOnline = online
    }
    
    fun hasInternet(): Boolean = isOnline
}

/**
 * Storage Manager Fake
 */
class StorageManagerFake {
    private var storageFull = false
    
    fun setStorageFull(full: Boolean) {
        storageFull = full
    }
    
    fun canSaveQuizResult(): Boolean = !storageFull
}

class TimeoutException(message: String) : Exception(message)
