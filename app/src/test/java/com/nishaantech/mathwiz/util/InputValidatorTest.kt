package com.nishaantech.mathwiz.util

import org.junit.Assert.*
import org.junit.Test

class InputValidatorTest {

    @Test
    fun `valid player name with 3 characters`() {
        assertTrue(InputValidator.isValidPlayerName("ABC"))
    }

    @Test
    fun `valid player name with 8 characters`() {
        assertTrue(InputValidator.isValidPlayerName("ABCDEFGH"))
    }

    @Test
    fun `valid player name with letters and numbers`() {
        assertTrue(InputValidator.isValidPlayerName("Player1"))
    }

    @Test
    fun `invalid player name with 1 character`() {
        assertFalse(InputValidator.isValidPlayerName("A"))
    }

    @Test
    fun `invalid player name with 2 characters`() {
        assertFalse(InputValidator.isValidPlayerName("AB"))
    }

    @Test
    fun `invalid player name with 9 characters`() {
        assertFalse(InputValidator.isValidPlayerName("ABCDEFGHI"))
    }

    @Test
    fun `invalid empty player name`() {
        assertFalse(InputValidator.isValidPlayerName(""))
    }

    @Test
    fun `invalid player name with spaces`() {
        assertFalse(InputValidator.isValidPlayerName("AB CD"))
    }

    @Test
    fun `invalid player name with special characters`() {
        assertFalse(InputValidator.isValidPlayerName("ABC@#"))
    }

    @Test
    fun `sanitize removes special characters`() {
        val sanitized = InputValidator.sanitizePlayerName("ABC@#$")
        assertEquals("ABC", sanitized)
    }

    @Test
    fun `sanitize trims whitespace`() {
        val sanitized = InputValidator.sanitizePlayerName("  ABC  ")
        assertEquals("ABC", sanitized)
    }

    @Test
    fun `sanitize limits to 8 characters`() {
        val sanitized = InputValidator.sanitizePlayerName("ABCDEFGHIJK")
        assertEquals(8, sanitized.length)
    }
}

object InputValidator {
    fun isValidPlayerName(name: String): Boolean {
        if (name.length !in 3..8) return false
        if (name.contains(" ")) return false
        if (!name.matches(Regex("^[a-zA-Z0-9]+$"))) return false
        return true
    }

    fun sanitizePlayerName(name: String): String {
        return name.trim()
            .replace(Regex("[^a-zA-Z0-9]"), "")
            .take(8)
    }
}
