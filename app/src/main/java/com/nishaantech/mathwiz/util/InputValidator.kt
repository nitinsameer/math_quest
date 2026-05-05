package com.nishaantech.mathwiz.util

import androidx.annotation.StringRes
import com.nishaantech.mathwiz.R

/**
 * InputValidator provides comprehensive input validation for user data.
 * Ensures data integrity and security across the application.
 * All error messages use string resources for localization support.
 */
object InputValidator {

    /**
     * Validation result with localized error messages
     */
    data class ValidationResult(
        val isValid: Boolean,
        @StringRes val errorMessageRes: Int = 0
    )

    // ── Player Name Validation ────────────────────────────────────────────────

    /**
     * Validate player name
     * - Min 2 characters, max 8 characters
     * - Only alphanumeric, spaces, and hyphens allowed
     * - No leading/trailing spaces
     */
    fun validatePlayerName(name: String): ValidationResult {
        val trimmed = name.trim()

        return when {
            trimmed.isEmpty() -> ValidationResult(false, R.string.validation_name_empty)
            trimmed.length < 2 -> ValidationResult(false, R.string.validation_name_too_short)
            trimmed.length > 8 -> ValidationResult(false, R.string.validation_name_too_long)
            !trimmed.matches(Regex("^[a-zA-Z0-9\\s\\-']+$")) -> 
                ValidationResult(false, R.string.validation_name_invalid_chars)
            else -> ValidationResult(true)
        }
    }

    // ── Emoji Validation ──────────────────────────────────────────────────────

    /**
     * Validate emoji selection
     * - Must be a single emoji character
     * - Must be from approved list
     */
    fun validateEmoji(emoji: String, approvedEmojis: List<String>): ValidationResult {
        return when {
            emoji.isEmpty() -> ValidationResult(false, R.string.validation_emoji_empty)
            emoji.length > 2 -> ValidationResult(false, R.string.validation_emoji_invalid)
            !approvedEmojis.contains(emoji) -> ValidationResult(false, R.string.validation_emoji_not_approved)
            else -> ValidationResult(true)
        }
    }

    // ── Quiz Answer Validation ────────────────────────────────────────────────

    /**
     * Validate quiz answer
     * - Must not be empty
     * - Must be within reasonable length
     */
    fun validateQuizAnswer(answer: String): ValidationResult {
        val trimmed = answer.trim()

        return when {
            trimmed.isEmpty() -> ValidationResult(false, R.string.validation_answer_empty)
            trimmed.length > 1000 -> ValidationResult(false, R.string.validation_answer_too_long)
            else -> ValidationResult(true)
        }
    }

    // ── Email Validation (for future parental contact) ────────────────────────

    /**
     * Validate email address
     */
    fun validateEmail(email: String): ValidationResult {
        val trimmed = email.trim()
        val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

        return when {
            trimmed.isEmpty() -> ValidationResult(false, R.string.validation_email_empty)
            !trimmed.matches(emailRegex) -> ValidationResult(false, R.string.validation_email_invalid)
            trimmed.length > 254 -> ValidationResult(false, R.string.validation_email_too_long)
            else -> ValidationResult(true)
        }
    }

    // ── Grade/Level Validation ────────────────────────────────────────────────

    /**
     * Validate grade level
     * - Must be between 1 and 12
     */
    fun validateGrade(grade: Int): ValidationResult {
        return when {
            grade < 1 || grade > 12 -> ValidationResult(false, R.string.validation_grade_invalid)
            else -> ValidationResult(true)
        }
    }

    // ── Age Validation ────────────────────────────────────────────────────────

    /**
     * Validate age for app usage (6-10 years)
     */
    fun validateAge(age: Int): ValidationResult {
        return when {
            age < 6 -> ValidationResult(false, R.string.validation_age_too_young)
            age > 10 -> ValidationResult(false, R.string.validation_age_too_old)
            else -> ValidationResult(true)
        }
    }

    // ── Consent Validation ────────────────────────────────────────────────────

    /**
     * Validate parental consent
     * - Parent confirmation required
     * - Privacy policy acceptance required
     */
    fun validateParentalConsent(
        parentConfirmed: Boolean,
        privacyAccepted: Boolean
    ): ValidationResult {
        return when {
            !parentConfirmed -> ValidationResult(false, R.string.validation_consent_parent_required)
            !privacyAccepted -> ValidationResult(false, R.string.validation_consent_privacy_required)
            else -> ValidationResult(true)
        }
    }

    // ── Sanitization ──────────────────────────────────────────────────────────

    /**
     * Sanitize user input to prevent injection attacks
     */
    fun sanitizeInput(input: String): String {
        return input
            .trim()
            .replace(Regex("[<>\"'%;()&+]"), "")
            .take(1000) // Limit length
    }

    /**
     * Sanitize player name specifically
     */
    fun sanitizePlayerName(name: String): String {
        return name
            .trim()
            .replace(Regex("[^a-zA-Z0-9\\s\\-']"), "")
            .take(8)
    }

    // ── Batch Validation ──────────────────────────────────────────────────────

    /**
     * Validate multiple fields at once
     */
    fun validateAll(validations: List<ValidationResult>): ValidationResult {
        val firstInvalid = validations.firstOrNull { !it.isValid }
        return firstInvalid ?: ValidationResult(true)
    }
}
