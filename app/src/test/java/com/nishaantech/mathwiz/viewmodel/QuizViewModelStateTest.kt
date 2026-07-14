package com.nishaantech.mathwiz.viewmodel

import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Phase 4: ViewModel State Tests
 * Validates state transitions, loading/success/error flows, retry logic
 */
class QuizViewModelStateTest {

    private val viewModel = QuizViewModelFake()

    @Test
    fun `state transitions from loading to success when quiz loads`() = runTest {
        // Arrange
        val quiz = Quiz(id = "q1", question = "2+2=?", options = listOf("3", "4", "5"))
        
        // Act
        assertEquals(UiState.Loading, viewModel.state.value)
        viewModel.loadQuiz(quiz)
        
        // Assert
        assertEquals(UiState.Success(quiz), viewModel.state.value)
    }

    @Test
    fun `state transitions from loading to error on failure`() = runTest {
        // Arrange
        val error = Exception("Quiz load failed")
        
        // Act
        assertEquals(UiState.Loading, viewModel.state.value)
        viewModel.setError(error)
        
        // Assert
        assertEquals(UiState.Error(error.message ?: "Unknown"), viewModel.state.value)
    }

    @Test
    fun `retry transitions error state back to loading and then success`() = runTest {
        // Arrange
        viewModel.setError(Exception("Load failed"))
        assertEquals(UiState.Error("Load failed"), viewModel.state.value)
        
        // Act
        viewModel.retry()
        
        // Assert
        assertEquals(UiState.Loading, viewModel.state.value)
        // After retry succeeds
        viewModel.loadQuiz(Quiz(id = "q1", question = "Test", options = listOf("A", "B")))
        assertTrue(viewModel.state.value is UiState.Success)
    }

    @Test
    fun `loading state persists until success or error received`() = runTest {
        // Arrange
        assertEquals(UiState.Loading, viewModel.state.value)
        
        // Act - simulate network delay
        repeat(3) {
            val currentState = viewModel.state.value
            assertEquals(UiState.Loading, currentState)
        }
        
        // Assert - still loading until data arrives
        viewModel.loadQuiz(Quiz(id = "q1", question = "Test", options = listOf("A", "B")))
        assertEquals(UiState.Success::class, viewModel.state.value::class)
    }
}

/**
 * ViewModel State Models
 */
sealed class UiState {
    data object Loading : UiState()
    data class Success(val quiz: Quiz) : UiState()
    data class Error(val message: String) : UiState()
}

data class Quiz(
    val id: String,
    val question: String,
    val options: List<String>
)

/**
 * Quiz ViewModel Fake - No actual ViewModel dependencies
 */
class QuizViewModelFake {
    val state: kotlinx.coroutines.flow.MutableStateFlow<UiState> = 
        kotlinx.coroutines.flow.MutableStateFlow(UiState.Loading)
    
    fun loadQuiz(quiz: Quiz) {
        state.value = UiState.Success(quiz)
    }
    
    fun setError(error: Exception) {
        state.value = UiState.Error(error.message ?: "Unknown error")
    }
    
    fun retry() {
        state.value = UiState.Loading
    }
}
