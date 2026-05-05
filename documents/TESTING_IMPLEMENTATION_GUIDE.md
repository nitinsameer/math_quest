# Testing Implementation Guide - BrightMinds App

## Quick Start: Adding Tests to Your Project

### Step 1: Update Dependencies

Add to `gradle/libs.versions.toml`:

```toml
[versions]
# ... existing versions ...
hiltTesting = "2.52"
kotest = "5.8.0"
detekt = "1.23.5"

[libraries]
# ... existing libraries ...
hilt-android-testing = { group = "com.google.dagger", name = "hilt-android-testing", version.ref = "hiltTesting" }
kotest-runner-junit5 = { group = "io.kotest", name = "kotest-runner-junit5", version.ref = "kotest" }
kotest-assertions-core = { group = "io.kotest", name = "kotest-assertions-core", version.ref = "kotest" }

[plugins]
detekt = { id = "io.gitlab.arturbosch.detekt", version.ref = "detekt" }
```

Update `app/build.gradle.kts`:

```gradle
plugins {
    // ... existing plugins ...
    alias(libs.plugins.detekt)
}

dependencies {
    // ... existing dependencies ...
    
    // Testing
    testImplementation(libs.hilt.android.testing)
    testImplementation(libs.kotest.runner.junit5)
    testImplementation(libs.kotest.assertions.core)
    
    androidTestImplementation(libs.hilt.android.testing)
}

// Detekt configuration
detekt {
    config = files("detekt.yml")
    buildUponDefaultConfig = true
}
```

### Step 2: Create Test Utilities

Create `app/src/test/java/com/nishaantech/mathwiz/util/TestDispatchers.kt`:

```kotlin
package com.nishaantech.mathwiz.util

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.rules.TestWatcher
import org.junit.runner.Description

@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule : TestWatcher() {
    private val testDispatcher = StandardTestDispatcher()

    override fun starting(description: Description) {
        Dispatchers.setMain(testDispatcher)
    }

    override fun finished(description: Description) {
        Dispatchers.resetMain()
    }
}
```

### Step 3: Write Unit Tests

#### Example 1: Repository Test

Create `app/src/test/java/com/nishaantech/mathwiz/data/QuizRepositoryTest.kt`:

```kotlin
package com.nishaantech.mathwiz.data

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.nishaantech.mathwiz.data.db.QuizDatabase
import com.nishaantech.mathwiz.data.model.Chapter
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
class QuizRepositoryTest {
    
    private lateinit var context: Context
    private lateinit var repository: QuizRepository
    private lateinit var database: QuizDatabase

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        database = QuizDatabase.getInstance(context)
        repository = QuizRepository(context)
    }

    @Test
    fun `loadChapters should return non-empty list`() = runTest {
        // Act
        val chapters = repository.getChapters()

        // Assert
        assertNotNull(chapters)
        assert(chapters.isNotEmpty())
    }

    @Test
    fun `getQuestionsByChapter should return questions for valid chapter`() = runTest {
        // Arrange
        val chapterId = "math_chapter_1"

        // Act
        val questions = repository.getQuestionsByChapter(chapterId)

        // Assert
        assertNotNull(questions)
        assert(questions.isNotEmpty())
    }

    @Test
    fun `getQuestionsByChapter should return empty list for invalid chapter`() = runTest {
        // Arrange
        val invalidChapterId = "invalid_chapter_xyz"

        // Act
        val questions = repository.getQuestionsByChapter(invalidChapterId)

        // Assert
        assertEquals(emptyList(), questions)
    }

    @Test
    fun `getSetsByChapter should return correct number of sets`() = runTest {
        // Arrange
        val chapterId = "math_chapter_1"
        val expectedSetCount = 4

        // Act
        val sets = repository.getSetsByChapter(chapterId)

        // Assert
        assertEquals(expectedSetCount, sets.size)
    }
}
```

#### Example 2: ViewModel Test

Create `app/src/test/java/com/nishaantech/mathwiz/ui/PlayerViewModelTest.kt`:

```kotlin
package com.nishaantech.mathwiz.ui

import androidx.lifecycle.SavedStateHandle
import com.nishaantech.mathwiz.data.DailyChallengeManager
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.data.model.BadgeType
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PlayerViewModelTest {
    
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var viewModel: PlayerViewModel
    private val mockPlayerRepo = mockk<PlayerRepository>(relaxed = true)
    private val mockQuizRepo = mockk<QuizRepository>(relaxed = true)
    private val mockDailyChallengeManager = mockk<DailyChallengeManager>(relaxed = true)

    @Before
    fun setup() {
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()

        viewModel = PlayerViewModel(mockPlayerRepo, mockQuizRepo, mockDailyChallengeManager)
    }

    @Test
    fun `playerState should emit initial state`() = runTest {
        // Act
        val state = viewModel.playerState.value

        // Assert
        assertEquals("", state.playerName)
        assertEquals(0, state.totalXp)
    }

    @Test
    fun `recordQuizResult should update player state`() = runTest {
        // Arrange
        val chapterId = "math_chapter_1"
        val setIndex = 0
        val score = 85
        val correctCount = 8

        // Act
        viewModel.recordQuizResult(chapterId, setIndex, score, correctCount)

        // Assert
        coVerify { mockPlayerRepo.recordQuizResult(chapterId, setIndex, score, correctCount) }
    }

    @Test
    fun `badgeEvent should emit when badge is unlocked`() = runTest {
        // Arrange
        val expectedBadge = Badge(
            id = "first_quiz",
            name = "First Quiz",
            description = "Complete your first quiz",
            type = BadgeType.FIRST_QUIZ,
            emoji = "🎯"
        )

        // Act
        viewModel.recordQuizResult("math_chapter_1", 0, 100, 10)

        // Assert - Badge event should be emitted
        // (Implementation depends on your badge unlock logic)
    }
}
```

#### Example 3: Utility Test

Create `app/src/test/java/com/nishaantech/mathwiz/data/AdaptiveDifficultyManagerTest.kt`:

```kotlin
package com.nishaantech.mathwiz.data

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.nishaantech.mathwiz.data.model.ChapterAccuracy
import com.nishaantech.mathwiz.data.model.DifficultyLevel
import com.nishaantech.mathwiz.data.model.PlayerState
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.assertEquals

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
class AdaptiveDifficultyManagerTest {

    private lateinit var context: Context
    private lateinit var manager: AdaptiveDifficultyManager
    private val mockQuizRepo = mockk<QuizRepository>(relaxed = true)

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        manager = AdaptiveDifficultyManager(context, mockQuizRepo)
    }

    @Test
    fun `recommendDifficulty should return BEGINNER for new chapter`() {
        // Arrange
        val playerState = PlayerState()
        val chapterId = "math_chapter_1"

        // Act
        val difficulty = manager.recommendDifficulty(playerState, chapterId)

        // Assert
        assertEquals(DifficultyLevel.BEGINNER, difficulty)
    }

    @Test
    fun `recommendDifficulty should return INTERMEDIATE for 70% accuracy`() {
        // Arrange
        val accuracy = ChapterAccuracy(
            chapterId = "math_chapter_1",
            accuracy = 70,
            totalAttempts = 10
        )
        val playerState = PlayerState(
            chapterAccuracy = mapOf("math_chapter_1" to accuracy)
        )

        // Act
        val difficulty = manager.recommendDifficulty(playerState, "math_chapter_1")

        // Assert
        assertEquals(DifficultyLevel.INTERMEDIATE, difficulty)
    }

    @Test
    fun `recommendDifficulty should return PRO for 85% accuracy`() {
        // Arrange
        val accuracy = ChapterAccuracy(
            chapterId = "math_chapter_1",
            accuracy = 85,
            totalAttempts = 20
        )
        val playerState = PlayerState(
            chapterAccuracy = mapOf("math_chapter_1" to accuracy)
        )

        // Act
        val difficulty = manager.recommendDifficulty(playerState, "math_chapter_1")

        // Assert
        assertEquals(DifficultyLevel.PRO, difficulty)
    }

    @Test
    fun `getWeakAreas should identify chapters below 60% accuracy`() {
        // Arrange
        val accuracies = mapOf(
            "math_chapter_1" to ChapterAccuracy("math_chapter_1", 50, 10),
            "math_chapter_2" to ChapterAccuracy("math_chapter_2", 75, 10),
            "math_chapter_3" to ChapterAccuracy("math_chapter_3", 55, 10)
        )
        val playerState = PlayerState(chapterAccuracy = accuracies)

        // Act
        val weakAreas = manager.getWeakAreas(playerState)

        // Assert
        assertEquals(2, weakAreas.size)
        assert(weakAreas.contains("math_chapter_1"))
        assert(weakAreas.contains("math_chapter_3"))
    }
}
```

### Step 4: Write Instrumented Tests

Create `app/src/androidTest/java/com/nishaantech/mathwiz/ui/HomeScreenTest.kt`:

```kotlin
package com.nishaantech.mathwiz.ui

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HomeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun homeScreen_displaysTitle() {
        composeTestRule.setContent {
            HomeScreen()
        }

        composeTestRule.onNodeWithText("BrightMinds").assertExists()
    }

    @Test
    fun homeScreen_displaysChapters() {
        composeTestRule.setContent {
            HomeScreen()
        }

        composeTestRule.onNodeWithText("Mathematics").assertExists()
        composeTestRule.onNodeWithText("English").assertExists()
    }

    @Test
    fun homeScreen_navigatesToChapterDetail_onChapterClick() {
        composeTestRule.setContent {
            HomeScreen()
        }

        composeTestRule.onNodeWithText("Mathematics").performClick()

        // Verify navigation occurred
        composeTestRule.onNodeWithText("Chapter Details").assertExists()
    }
}
```

### Step 5: Run Tests

```bash
# Run all unit tests
./gradlew testDebugUnitTest

# Run specific test class
./gradlew testDebugUnitTest --tests PlayerViewModelTest

# Run instrumented tests
./gradlew connectedAndroidTest

# Generate coverage report
./gradlew koverHtmlReport

# Run code quality checks
./gradlew detekt
```

---

## Test Coverage Targets by Module

### Data Layer (Target: 85%)

**PlayerRepository**
- [ ] Save player state
- [ ] Load player state
- [ ] Update XP
- [ ] Update streak
- [ ] Handle encryption/decryption

**QuizRepository**
- [ ] Load chapters
- [ ] Load questions by chapter
- [ ] Load sets by chapter
- [ ] Handle database errors

**DailyChallengeManager**
- [ ] Generate daily challenge
- [ ] Check if challenge completed
- [ ] Update challenge status
- [ ] Handle streak logic

**AdaptiveDifficultyManager**
- [ ] Recommend difficulty
- [ ] Identify weak areas
- [ ] Calculate accuracy
- [ ] Handle edge cases

### ViewModel Layer (Target: 80%)

**PlayerViewModel**
- [ ] Record quiz result
- [ ] Unlock badges
- [ ] Update streak
- [ ] Handle state emissions
- [ ] Handle errors

### UI Layer (Target: 60%)

**HomeScreen**
- [ ] Display chapters
- [ ] Navigate to chapter detail
- [ ] Display player stats

**QuizScreen**
- [ ] Display questions
- [ ] Handle answer selection
- [ ] Display timer (if timed mode)
- [ ] Navigate to result screen

**ResultScreen**
- [ ] Display score
- [ ] Display badges
- [ ] Display streak
- [ ] Navigate back to home

### Utility Layer (Target: 75%)

**CrashReporter**
- [ ] Report crashes
- [ ] Handle network errors
- [ ] Verify crash data

**Logger**
- [ ] Log messages
- [ ] Handle different log levels
- [ ] Verify log output

**ParentalControlsManager**
- [ ] Enable/disable controls
- [ ] Verify restrictions
- [ ] Handle edge cases

---

## CI/CD Pipeline Setup

### GitHub Actions Workflow

Create `.github/workflows/test.yml`:

```yaml
name: Tests & Coverage

on:
  push:
    branches: [ main, develop ]
  pull_request:
    branches: [ main, develop ]

jobs:
  test:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v3
    
    - name: Set up JDK 17
      uses: actions/setup-java@v3
      with:
        java-version: '17'
        distribution: 'temurin'
    
    - name: Run Unit Tests
      run: ./gradlew testDebugUnitTest
    
    - name: Run Instrumented Tests
      uses: reactivecircus/android-emulator-runner@v2
      with:
        api-level: 33
        script: ./gradlew connectedAndroidTest
    
    - name: Generate Coverage Report
      run: ./gradlew koverHtmlReport
    
    - name: Upload Coverage to Codecov
      uses: codecov/codecov-action@v3
      with:
        files: ./build/reports/kover/report.xml
        flags: unittests
        name: codecov-umbrella
    
    - name: Run Detekt
      run: ./gradlew detekt
    
    - name: Run Lint
      run: ./gradlew lint
    
    - name: Comment PR with Coverage
      if: github.event_name == 'pull_request'
      uses: actions/github-script@v6
      with:
        script: |
          const fs = require('fs');
          const coverage = fs.readFileSync('./build/reports/kover/report.xml', 'utf8');
          // Parse and comment with coverage info
```

---

## Best Practices

### 1. Test Naming Convention

```kotlin
// ✅ Good
fun `recordQuizResult_withValidInput_shouldUpdatePlayerState`() { }
fun `getWeakAreas_withLowAccuracy_shouldIdentifyWeakChapters`() { }

// ❌ Bad
fun testRecordQuizResult() { }
fun test1() { }
```

### 2. Test Structure (AAA Pattern)

```kotlin
@Test
fun `feature_scenario_expectedResult`() {
    // Arrange - Set up test data
    val input = "test"
    
    // Act - Execute the code
    val result = function(input)
    
    // Assert - Verify the result
    assertEquals(expected, result)
}
```

### 3. Mock External Dependencies

```kotlin
// ✅ Good - Mock external dependencies
private val mockRepository = mockk<Repository>()

// ❌ Bad - Don't mock the class under test
private val mockViewModel = mockk<ViewModel>()
```

### 4. Test Edge Cases

```kotlin
@Test
fun `function_withEmptyInput_shouldHandleGracefully`() { }

@Test
fun `function_withNullInput_shouldThrowException`() { }

@Test
fun `function_withLargeInput_shouldPerformEfficiently`() { }
```

### 5. Use Test Fixtures

```kotlin
object TestData {
    fun createPlayerState(
        playerName: String = "Test Player",
        totalXp: Int = 100
    ) = PlayerState(
        playerName = playerName,
        totalXp = totalXp
    )
}
```

---

## Troubleshooting

### Issue: Tests fail with "Hilt not initialized"

**Solution**: Add `@HiltAndroidTest` to instrumented tests:

```kotlin
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class MyTest {
    // ...
}
```

### Issue: Robolectric tests fail with "Context not available"

**Solution**: Use `ApplicationProvider.getApplicationContext()`:

```kotlin
@RunWith(RobolectricTestRunner::class)
class MyTest {
    private val context = ApplicationProvider.getApplicationContext<Context>()
}
```

### Issue: Coroutine tests timeout

**Solution**: Use `runTest` and `advanceUntilIdle()`:

```kotlin
@Test
fun myTest() = runTest {
    // Your async code
    advanceUntilIdle()
}
```

### Issue: Coverage report not generated

**Solution**: Run with coverage flag:

```bash
./gradlew koverHtmlReport --info
```

---

## Resources

- [Android Testing Guide](https://developer.android.com/training/testing)
- [Compose Testing](https://developer.android.com/jetpack/compose/testing)
- [Hilt Testing](https://dagger.dev/hilt/testing)
- [Robolectric](http://robolectric.org/)
- [MockK](https://mockk.io/)
- [Turbine](https://github.com/cashapp/turbine)
- [Kover](https://github.com/Kotlin/kotlinx-kover)

