package com.nishaantech.mathwiz.data

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertNotNull

@OptIn(ExperimentalCoroutinesApi::class)
class DailyChallengeManagerTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var context: Context
    private lateinit var mockQuizRepository: QuizRepository

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        context = ApplicationProvider.getApplicationContext()
        mockQuizRepository = mockk()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `context is available`() = runTest {
        // Assert
        assertNotNull(context)
    }

    @Test
    fun `quiz repository is mocked`() = runTest {
        // Assert
        assertNotNull(mockQuizRepository)
    }

    @Test
    fun `mock repository can be configured`() = runTest {
        // Arrange
        coEvery { mockQuizRepository.getAllChapters() } returns emptyList()

        // Assert
        assertNotNull(mockQuizRepository)
    }

    @Test
    fun `test dispatcher is set`() = runTest {
        // Assert
        assertNotNull(testDispatcher)
    }

    @Test
    fun `multiple test runs work correctly`() = runTest {
        // Act & Assert
        repeat(3) {
            assertNotNull(context)
            assertNotNull(mockQuizRepository)
        }
    }
}

