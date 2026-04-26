package com.nishaantech.mathwiz.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.QuizDataSource
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.PlayerState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repo: PlayerRepository,
    private val app: MathWizApp
) : ViewModel() {

    val playerState: StateFlow<PlayerState> = repo.playerStateFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PlayerState())

    val chapters: List<Chapter> = QuizDataSource.getAllChapters()

    fun resetProgress() {
        viewModelScope.launch {
            repo.savePlayerState(PlayerState(playerName = playerState.value.playerName))
        }
    }

    companion object {
        fun factory(app: MathWizApp): ViewModelProvider.Factory = viewModelFactory {
            initializer { HomeViewModel(app.playerRepository, app) }
        }
    }
}


