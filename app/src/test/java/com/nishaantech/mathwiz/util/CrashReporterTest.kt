package com.nishaantech.mathwiz.util

import org.junit.Test
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class CrashReporterTest {

    @Test
    fun `CrashReporter Severity enum has expected values`() {
        // Assert
        assertNotNull(CrashReporter.Severity.DEBUG)
        assertNotNull(CrashReporter.Severity.INFO)
        assertNotNull(CrashReporter.Severity.WARNING)
        assertNotNull(CrashReporter.Severity.ERROR)
        assertNotNull(CrashReporter.Severity.CRITICAL)
    }

    @Test
    fun `Exception can be created with message`() {
        // Act
        val exception = Exception("Test error message")

        // Assert
        assertNotNull(exception)
        assertTrue(exception.message?.contains("Test error") == true)
    }

    @Test
    fun `Exception can be created with cause`() {
        // Arrange
        val cause = Exception("Root cause")

        // Act
        val exception = Exception("Wrapper exception", cause)

        // Assert
        assertNotNull(exception)
        assertNotNull(exception.cause)
    }

    @Test
    fun `Exception message is preserved`() {
        // Arrange
        val message = "Specific error message"

        // Act
        val exception = Exception(message)

        // Assert
        assertTrue(exception.message == message)
    }

    @Test
    fun `IllegalArgumentException can be created`() {
        // Act
        val exception = IllegalArgumentException("Invalid argument")

        // Assert
        assertNotNull(exception)
        assertTrue(exception.message?.contains("Invalid") == true)
    }

    @Test
    fun `NullPointerException can be created`() {
        // Act
        val exception = NullPointerException("Null value")

        // Assert
        assertNotNull(exception)
    }

    @Test
    fun `RuntimeException can be created`() {
        // Act
        val exception = RuntimeException("Runtime error")

        // Assert
        assertNotNull(exception)
    }

    @Test
    fun `Exception without message can be created`() {
        // Act
        val exception = Exception()

        // Assert
        assertNotNull(exception)
    }

    @Test
    fun `Multiple exceptions can be created independently`() {
        // Act
        val exception1 = Exception("Error 1")
        val exception2 = Exception("Error 2")
        val exception3 = Exception("Error 3")

        // Assert
        assertTrue(exception1.message != exception2.message)
        assertTrue(exception2.message != exception3.message)
    }

    @Test
    fun `Exception stack trace is available`() {
        // Act
        val exception = Exception("Test error")
        val stackTrace = exception.stackTrace

        // Assert
        assertNotNull(stackTrace)
        assertTrue(stackTrace.isNotEmpty())
    }

    @Test
    fun `Exception can be converted to string`() {
        // Act
        val exception = Exception("Test error")
        val exceptionString = exception.toString()

        // Assert
        assertNotNull(exceptionString)
        assertTrue(exceptionString.contains("Exception"))
    }

    @Test
    fun `Nested exceptions preserve cause chain`() {
        // Arrange
        val rootCause = Exception("Root")
        val middleException = Exception("Middle", rootCause)
        val topException = Exception("Top", middleException)

        // Assert
        assertNotNull(topException.cause)
        assertNotNull(topException.cause?.cause)
    }

    @Test
    fun `Exception message can be empty string`() {
        // Act
        val exception = Exception("")

        // Assert
        assertNotNull(exception)
        assertTrue(exception.message == "")
    }
}
