package com.nishaantech.mathwiz.ui.chapterdetail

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

class ChapterDetailViewModel(
    chapterId: String,
    repo: PlayerRepository,
    app: MathWizApp
) : ViewModel() {

    val chapter: Chapter? = QuizDataSource.getAllChapters().find { it.id == chapterId }

    val playerState: StateFlow<PlayerState> = repo.playerStateFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PlayerState())

    companion object {
        fun factory(chapterId: String, app: MathWizApp): ViewModelProvider.Factory = viewModelFactory {
            initializer { ChapterDetailViewModel(chapterId, app.playerRepository, app) }
        }
    }
}


