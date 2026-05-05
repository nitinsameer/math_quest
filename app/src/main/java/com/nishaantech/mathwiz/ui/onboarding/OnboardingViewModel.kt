package com.nishaantech.mathwiz.ui.onboarding

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.util.InputValidator
import com.nishaantech.mathwiz.R
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Onboarding screen.
 * 
 * ✅ Uses Hilt for dependency injection.
 * ✅ Integrates InputValidator for comprehensive input validation.
 * ✅ All error messages use string resources for localization.
 */
@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val repo: PlayerRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    var nameInput by mutableStateOf("")
        private set

    var nameError by mutableStateOf("")
        private set

    var selectedEmoji by mutableStateOf("🦁")
        private set

    var emojiError by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun onNameChange(value: String) {
        // Limit to 8 characters
        if (value.length <= 8) {
            nameInput = value
            // Clear error when user starts typing
            if (nameError.isNotEmpty()) {
                nameError = ""
            }
        }
    }

    fun onEmojiChange(emoji: String) {
        selectedEmoji = emoji
        // Clear error when user selects emoji
        if (emojiError.isNotEmpty()) {
            emojiError = ""
        }
    }

    /**
     * Validate and confirm onboarding
     * Returns true if validation passes, false otherwise
     */
    fun onConfirm(onDone: () -> Unit): Boolean {
        // Validate name
        val nameValidation = InputValidator.validatePlayerName(nameInput)
        if (!nameValidation.isValid) {
            nameError = context.getString(nameValidation.errorMessageRes)
            return false
        }

        // Validate emoji
        val approvedEmojis = listOf(
            "🦁", "🐯", "🐻", "🐼", "🐨", "🦊", "🐶", "🐱", "🐰",
            "🐹", "🐭", "🐷", "🐮", "🐸", "🐵", "🦉", "🦄", "🐙",
            "🦖", "🦕", "🐢", "🐝", "🦋", "🐞", "🚀", "⭐", "🌈", "🎈"
        )
        val emojiValidation = InputValidator.validateEmoji(selectedEmoji, approvedEmojis)
        if (!emojiValidation.isValid) {
            emojiError = context.getString(emojiValidation.errorMessageRes)
            return false
        }

        // All validations passed, save data
        isLoading = true
        viewModelScope.launch {
            try {
                repo.savePlayerNameAndEmoji(nameInput.trim(), selectedEmoji)
                onDone()
            } catch (e: Exception) {
                nameError = context.getString(R.string.validation_failed_to_save)
            } finally {
                isLoading = false
            }
        }
        return true
    }
}


