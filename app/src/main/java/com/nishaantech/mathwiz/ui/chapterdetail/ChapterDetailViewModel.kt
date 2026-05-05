package com.nishaantech.mathwiz.ui.chapterdetail

import androidx.lifecycle.SavedStateHandle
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
 * ViewModel for the Chapter Detail screen.
 * 
 * ✅ Uses Hilt for dependency injection.
 * SavedStateHandle is automatically injected to retrieve navigation arguments.
 * ✅ Integrated logging for data operations
 */
@HiltViewModel
class ChapterDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repo: PlayerRepository,
    private val quizRepository: QuizRepository
) : ViewModel() {

    // Extract chapterId from navigation arguments
    private val chapterId: String = checkNotNull(savedStateHandle["chapterId"])

    // ✅ FIX: Load chapter asynchronously
    private val _chapter = MutableStateFlow<Chapter?>(null)
    val chapter: StateFlow<Chapter?> = _chapter.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    val playerState: StateFlow<PlayerState> = repo.playerStateFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PlayerState())

    init {
        // Log screen view
        FirebaseAnalyticsManager.logScreenView("chapter_detail_screen")
        loadChapter()
    }

    private fun loadChapter() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            // ✅ Log chapter loading
            val startTime = Logger.startTimer("ChapterDetailViewModel.loadChapter")
            Logger.info("ChapterDetailViewModel", "Loading chapter: $chapterId")
            
            try {
                val chapters = quizRepository.getAllChapters()
                _chapter.value = chapters.find { it.id == chapterId }
                Logger.info("ChapterDetailViewModel", "✅ Loaded chapter: $chapterId")
                Logger.endTimer("ChapterDetailViewModel.loadChapter", startTime)
                if (_chapter.value == null) {
                    _error.value = "Chapter not found"
                    Logger.warning("ChapterDetailViewModel", "⚠️ Chapter not found: $chapterId")
                }
                
                _isLoading.value = false
            } catch (e: Exception) {
                _error.value = "Failed to load chapter: ${e.message}"
                _isLoading.value = false
                Logger.trackError("ChapterDetailViewModel", "Failed to load chapter", e)
            }
        }
    }

    fun retry() {
        loadChapter()
    }
}


