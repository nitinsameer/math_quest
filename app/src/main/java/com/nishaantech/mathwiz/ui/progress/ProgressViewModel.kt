package com.nishaantech.mathwiz.ui.progress

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.data.model.Chapter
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
 * ViewModel for the Progress screen.
 * 
 * ✅ Uses Hilt for dependency injection.
 * ✅ Integrated logging for data operations
 */
@HiltViewModel
class ProgressViewModel @Inject constructor(
    repo: PlayerRepository,
    private val quizRepository: QuizRepository
) : ViewModel() {

    val playerState: StateFlow<PlayerState> = repo.playerStateFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PlayerState())

    // ✅ FIX: Load chapters asynchronously
    private val _chapters = MutableStateFlow<List<Chapter>>(emptyList())
    val chapters: StateFlow<List<Chapter>> = _chapters.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        // Log screen view
        FirebaseAnalyticsManager.logScreenView("progress_screen")
        loadChapters()
    }

    private fun loadChapters() {
        viewModelScope.launch {
            _isLoading.value = true
            
            // ✅ Log chapter loading
            val startTime = Logger.startTimer("ProgressViewModel.loadChapters")
            
            try {
                _chapters.value = quizRepository.getAllChapters()
                Logger.info("ProgressViewModel", "✅ Loaded ${_chapters.value.size} chapters for progress tracking")
                Logger.endTimer("ProgressViewModel.loadChapters", startTime)
            } catch (e: Exception) {
                Logger.trackError("ProgressViewModel", "Failed to load chapters", e)
            } finally {
                _isLoading.value = false
            }
        }
    }
}


