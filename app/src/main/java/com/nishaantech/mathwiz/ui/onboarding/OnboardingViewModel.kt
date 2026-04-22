package com.nishaantech.mathwiz.ui.onboarding

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.data.PlayerRepository
import kotlinx.coroutines.launch

class OnboardingViewModel(private val repo: PlayerRepository) : ViewModel() {

    var nameInput by mutableStateOf("")
        private set

    fun onNameChange(value: String) {
        nameInput = value
    }

    fun onConfirm(onDone: () -> Unit) {
        val name = nameInput.trim()
        if (name.length < 2) return
        viewModelScope.launch {
            repo.savePlayerName(name)
            onDone()
        }
    }

    companion object {
        fun factory(app: MathWizApp): ViewModelProvider.Factory = viewModelFactory {
            initializer { OnboardingViewModel(app.playerRepository) }
        }
    }
}


