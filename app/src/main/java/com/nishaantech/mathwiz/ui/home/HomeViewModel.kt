package com.nishaantech.mathwiz.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nishaantech.mathwiz.data.DailyChallengeManager
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.DailyChallenge
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.util.FirebaseAnalyticsManager
import com.nishaantech.mathwiz.util.Logger
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Home screen.
 * 
 * ✅ Uses Hilt for dependency injection.
 * All dependencies are automatically injected by Hilt.
 * ✅ Integrated logging for data operations
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repo: PlayerRepository,
    private val quizRepository: QuizRepository,
    private val dailyChallengeManager: DailyChallengeManager
) : ViewModel() {

    val playerState: StateFlow<PlayerState> = repo.playerStateFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PlayerState())

    // ✅ FIX: Load chapters asynchronously with proper state management
    private val _chapters = MutableStateFlow<List<Chapter>>(emptyList())
    val chapters: StateFlow<List<Chapter>> = _chapters.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _dailyChallenge = MutableStateFlow<DailyChallenge?>(null)
    val dailyChallenge: StateFlow<DailyChallenge?> = _dailyChallenge.asStateFlow()

    private val _isChallengeCompleted = MutableStateFlow(false)
    val isChallengeCompleted: StateFlow<Boolean> = _isChallengeCompleted.asStateFlow()

    init {
        // Log screen view
        FirebaseAnalyticsManager.logScreenView("home_screen")
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            // ✅ Log data loading start
            val startTime = Logger.startTimer("HomeViewModel.loadData")
            
            try {
                // Load chapters asynchronously
                _chapters.value = quizRepository.getAllChapters()
                Logger.info("HomeViewModel", "✅ Loaded ${_chapters.value.size} chapters")
                
                // Load daily challenge
                _dailyChallenge.value = dailyChallengeManager.getTodayChallenge()
                _isChallengeCompleted.value = dailyChallengeManager.isTodayChallengeCompleted()
                Logger.info("HomeViewModel", "✅ Loaded daily challenge")
                
                _isLoading.value = false
                Logger.endTimer("HomeViewModel.loadData", startTime)
            } catch (e: Exception) {
                _error.value = "Failed to load data: ${e.message}"
                _isLoading.value = false
                Logger.trackError("HomeViewModel", "Failed to load data", e)
            }
        }
    }

    fun retry() {
        Logger.info("HomeViewModel", "Retrying data load")
        loadData()
    }

    fun resetProgress() {
        viewModelScope.launch {
            repo.savePlayerState(PlayerState(playerName = playerState.value.playerName))
        }
    }
}


