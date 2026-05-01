# 📊 CODE COVERAGE ANALYSIS & PHASE-WISE PLAN

**Date**: May 1, 2026  
**Status**: 🔴 **LOW COVERAGE** - Needs Improvement  
**Current Coverage**: ~17% (11 test files / 65 source files)

---

## 📈 CURRENT COVERAGE SUMMARY

### Overall Statistics

| Metric | Count | Coverage |
|--------|-------|----------|
| **Total Source Files** | 65 | - |
| **Total Test Files** | 11 | - |
| **File Coverage** | 16.92% | 🔴 Low |
| **Estimated Line Coverage** | ~15-20% | 🔴 Low |
| **Target Coverage** | 70%+ | 🎯 Goal |

---

## ✅ WHAT'S CURRENTLY TESTED

### 1. ViewModels (2/9 = 22%)
- ✅ **PlayerViewModel** - `PlayerViewModelTest.kt`
- ✅ **QuizViewModel** - `QuizViewModelTest.kt`
- ❌ HomeViewModel
- ❌ ProgressViewModel
- ❌ ChapterDetailViewModel
- ❌ OnboardingViewModel
- ❌ DailyChallengeViewModel
- ❌ DailyChallengeQuizViewModel
- ❌ ThemeViewModel

### 2. Data Models (1/7 = 14%)
- ✅ **PlayerState** - `PlayerStateTest.kt`
- ❌ Chapter
- ❌ QuizQuestion
- ❌ QuizSet
- ❌ DailyChallenge
- ❌ Badge
- ❌ SetProgress

### 3. Data Layer (1/8 = 13%)
- ✅ **DailyChallengeManager** - `DailyChallengeTest.kt`
- ❌ QuizRepository
- ❌ PlayerRepository
- ❌ AdaptiveDifficultyManager
- ❌ BadgeDefinitions
- ❌ SoundManager
- ❌ QuizDao
- ❌ QuizDatabase

### 4. AI Features (2/3 = 67%)
- ✅ **HintGenerator** - `HintGeneratorTest.kt`
- ✅ **QuestionGenerator** - `QuestionGeneratorTest.kt`
- ❌ AIFeaturesDemo

### 5. UI Screens (3/12 = 25%)
- ✅ **HomeScreen** - `HomeScreenTest.kt`
- ✅ **OnboardingScreen** - `OnboardingScreenTest.kt`
- ✅ **QuizScreen** - `QuizScreenTest.kt`
- ❌ ChapterDetailScreen
- ❌ ProgressScreen
- ❌ ProfileScreen
- ❌ BadgesScreen
- ❌ DailyChallengeScreen
- ❌ DailyChallengeQuizScreen
- ❌ ResultScreen
- ❌ SubjectScreen
- ❌ PracticeModeScreen

### 6. Navigation (1/3 = 33%)
- ✅ **Navigation** - `NavigationTest.kt`
- ❌ BottomNavBar
- ❌ Screen (sealed class)

### 7. Theme System (1/5 = 20%)
- ✅ **AppThemes** - `AppThemesTest.kt`
- ❌ ThemeViewModel
- ❌ ThemeSwitcher
- ❌ Type
- ❌ Constants

---

## 🎯 COVERAGE GOALS BY PHASE

### Phase 1: Critical Business Logic (Target: 70%)
**Priority**: 🔴 **CRITICAL**  
**Timeline**: Week 1 (5-7 days)  
**Estimated Effort**: 16-20 hours

#### Focus Areas:
1. **ViewModels** (Most Critical)
   - HomeViewModel
   - ChapterDetailViewModel
   - ProgressViewModel
   - DailyChallengeViewModel

2. **Data Layer** (Core Business Logic)
   - QuizRepository
   - PlayerRepository
   - AdaptiveDifficultyManager

3. **Data Models** (State Management)
   - Chapter
   - QuizQuestion
   - QuizSet

**Expected Coverage After Phase 1**: 40-45%

---

### Phase 2: User Flows & Integration (Target: 60%)
**Priority**: 🟠 **HIGH**  
**Timeline**: Week 2 (5-7 days)  
**Estimated Effort**: 12-16 hours

#### Focus Areas:
1. **Remaining ViewModels**
   - OnboardingViewModel
   - DailyChallengeQuizViewModel
   - ThemeViewModel

2. **UI Integration Tests**
   - ChapterDetailScreen
   - ProgressScreen
   - ProfileScreen
   - DailyChallengeScreen

3. **Navigation Tests**
   - BottomNavBar
   - Screen routing

**Expected Coverage After Phase 2**: 60-65%

---

### Phase 3: Edge Cases & Polish (Target: 75%)
**Priority**: 🟡 **MEDIUM**  
**Timeline**: Week 3 (3-5 days)  
**Estimated Effort**: 8-12 hours

#### Focus Areas:
1. **Remaining UI Screens**
   - BadgesScreen
   - ResultScreen
   - SubjectScreen
   - PracticeModeScreen

2. **Remaining Data Models**
   - DailyChallenge
   - Badge
   - SetProgress

3. **Utilities & Helpers**
   - BadgeDefinitions
   - SoundManager

**Expected Coverage After Phase 3**: 70-75%

---

### Phase 4: Comprehensive Coverage (Target: 85%+)
**Priority**: 🔵 **LOW**  
**Timeline**: Week 4 (2-3 days)  
**Estimated Effort**: 6-8 hours

#### Focus Areas:
1. **Theme System**
   - ThemeSwitcher
   - Type
   - Constants

2. **Database Layer**
   - QuizDao
   - QuizDatabase

3. **Edge Cases**
   - Error scenarios
   - Boundary conditions
   - Race conditions

**Expected Coverage After Phase 4**: 80-85%

---

## 📋 DETAILED PHASE 1 PLAN

### Week 1: Critical Business Logic

#### Day 1-2: ViewModel Tests (8-10 hours)

**HomeViewModel** (2-3 hours)
```kotlin
// Tests to write:
- ✅ Initial state is correct
- ✅ loadChapters() loads data successfully
- ✅ loadChapters() handles errors
- ✅ retryLoadChapters() retries with backoff
- ✅ resetProgress() resets player state
- ✅ playerState flow emits updates
```

**ChapterDetailViewModel** (2-3 hours)
```kotlin
// Tests to write:
- ✅ Loads chapter by ID
- ✅ Handles chapter not found
- ✅ Tracks set progress
- ✅ Calculates completion percentage
- ✅ Updates player state on set completion
```

**ProgressViewModel** (2-3 hours)
```kotlin
// Tests to write:
- ✅ Loads all chapters
- ✅ Calculates overall progress
- ✅ Groups chapters by subject
- ✅ Handles empty state
- ✅ Updates on player state changes
```

**DailyChallengeViewModel** (2-3 hours)
```kotlin
// Tests to write:
- ✅ Loads today's challenge
- ✅ Checks if challenge is completed
- ✅ Tracks streak correctly
- ✅ Handles challenge completion
- ✅ Loads statistics
```

#### Day 3-4: Repository Tests (6-8 hours)

**QuizRepository** (3-4 hours)
```kotlin
// Tests to write:
- ✅ getAllChapters() returns cached data
- ✅ getAllChapters() seeds database on first call
- ✅ getChapter() returns correct chapter
- ✅ getChapter() returns null for invalid ID
- ✅ seedDatabase() handles errors with retry
- ✅ Room relations work correctly
- ✅ StateFlow updates on data changes
```

**PlayerRepository** (2-3 hours)
```kotlin
// Tests to write:
- ✅ savePlayerName() persists name
- ✅ savePlayerState() persists state
- ✅ playerStateFlow emits updates
- ✅ Handles DataStore errors
- ✅ Default state is correct
```

**AdaptiveDifficultyManager** (1-2 hours)
```kotlin
// Tests to write:
- ✅ getWeakTopics() identifies weak chapters
- ✅ Threshold calculation is correct
- ✅ Handles empty progress
- ✅ Sorts by accuracy
```

#### Day 5: Data Model Tests (2-3 hours)

**Chapter** (30 min)
```kotlin
// Tests to write:
- ✅ Serialization/deserialization works
- ✅ Default values are correct
- ✅ Validation logic works
```

**QuizQuestion** (30 min)
```kotlin
// Tests to write:
- ✅ Correct answer validation
- ✅ Options are shuffled correctly
- ✅ Hints are optional
```

**QuizSet** (30 min)
```kotlin
// Tests to write:
- ✅ Level enum works
- ✅ Questions are validated
- ✅ Set number is correct
```

---

## 📊 COVERAGE METRICS TO TRACK

### Line Coverage
- **Current**: ~15-20%
- **Phase 1 Target**: 40-45%
- **Phase 2 Target**: 60-65%
- **Phase 3 Target**: 70-75%
- **Phase 4 Target**: 80-85%

### Branch Coverage
- **Current**: ~10-15%
- **Phase 1 Target**: 35-40%
- **Phase 2 Target**: 55-60%
- **Phase 3 Target**: 65-70%
- **Phase 4 Target**: 75-80%

### Method Coverage
- **Current**: ~20-25%
- **Phase 1 Target**: 50-55%
- **Phase 2 Target**: 70-75%
- **Phase 3 Target**: 80-85%
- **Phase 4 Target**: 90-95%

---

## 🛠️ TOOLS & SETUP

### Required Dependencies

```kotlin
// build.gradle.kts (app level)
dependencies {
    // Testing
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.3")
    testImplementation("io.mockk:mockk:1.13.8")
    testImplementation("app.cash.turbine:turbine:1.0.0")
    
    // Android Testing
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    
    // Coverage
    // JaCoCo is built into Gradle
}
```

### Enable JaCoCo Coverage

```kotlin
// build.gradle.kts (app level)
android {
    buildTypes {
        debug {
            enableUnitTestCoverage = true
            enableAndroidTestCoverage = true
        }
    }
}

// Add JaCoCo task
tasks.register("jacocoTestReport", JacocoReport::class) {
    dependsOn("testDebugUnitTest")
    
    reports {
        xml.required.set(true)
        html.required.set(true)
    }
    
    sourceDirectories.setFrom(files("src/main/java"))
    classDirectories.setFrom(files("build/tmp/kotlin-classes/debug"))
    executionData.setFrom(files("build/jacoco/testDebugUnitTest.exec"))
}
```

### Run Coverage Report

```bash
# Run tests with coverage
./gradlew testDebugUnitTest jacocoTestReport

# View report
open app/build/reports/jacoco/jacocoTestReport/html/index.html
```

---

## 📝 TEST WRITING GUIDELINES

### 1. Test Structure (AAA Pattern)

```kotlin
@Test
fun `test description in plain English`() = runTest {
    // Arrange - Set up test data and mocks
    val mockRepo = mockk<QuizRepository>()
    coEvery { mockRepo.getAllChapters() } returns listOf(...)
    
    // Act - Execute the code under test
    val viewModel = HomeViewModel(mockRepo)
    advanceUntilIdle()
    
    // Assert - Verify the results
    assertEquals(expected, viewModel.uiState.value.chapters)
}
```

### 2. ViewModel Testing Pattern

```kotlin
@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }
    
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
    
    @Test
    fun `loadChapters updates uiState with chapters`() = runTest {
        // Test implementation
    }
}
```

### 3. Repository Testing Pattern

```kotlin
@Test
fun `getAllChapters returns cached data when available`() = runTest {
    // Given
    val mockDao = mockk<QuizDao>()
    val mockContext = mockk<Context>(relaxed = true)
    coEvery { mockDao.getChaptersWithSets() } returns listOf(...)
    
    // When
    val repository = QuizRepository(mockContext)
    val result = repository.getAllChapters()
    
    // Then
    assertEquals(expectedChapters, result)
    coVerify(exactly = 1) { mockDao.getChaptersWithSets() }
}
```

### 4. StateFlow Testing Pattern

```kotlin
@Test
fun `playerState emits updates when data changes`() = runTest {
    val repository = PlayerRepository(mockContext)
    
    // Collect emissions
    val emissions = mutableListOf<PlayerState>()
    val job = launch {
        repository.playerStateFlow.collect { emissions.add(it) }
    }
    
    // Trigger update
    repository.savePlayerState(newState)
    advanceUntilIdle()
    
    // Verify
    assertEquals(2, emissions.size) // Initial + update
    assertEquals(newState, emissions.last())
    
    job.cancel()
}
```

---

## 🎯 SUCCESS CRITERIA

### Phase 1 Complete When:
- ✅ All critical ViewModels have tests (4/4)
- ✅ Core repositories have tests (3/3)
- ✅ Core data models have tests (3/3)
- ✅ Line coverage ≥ 40%
- ✅ All tests pass
- ✅ No flaky tests

### Phase 2 Complete When:
- ✅ All ViewModels have tests (9/9)
- ✅ Key UI screens have integration tests (7/12)
- ✅ Navigation is fully tested
- ✅ Line coverage ≥ 60%
- ✅ All tests pass consistently

### Phase 3 Complete When:
- ✅ All UI screens have tests (12/12)
- ✅ All data models have tests (7/7)
- ✅ Utilities are tested
- ✅ Line coverage ≥ 70%
- ✅ Branch coverage ≥ 65%

### Phase 4 Complete When:
- ✅ Theme system fully tested
- ✅ Database layer tested
- ✅ Edge cases covered
- ✅ Line coverage ≥ 80%
- ✅ Branch coverage ≥ 75%
- ✅ Method coverage ≥ 90%

---

## 📊 PROGRESS TRACKING

### Current Status (Baseline)

| Component | Files | Tested | Coverage | Status |
|-----------|-------|--------|----------|--------|
| **ViewModels** | 9 | 2 | 22% | 🔴 Low |
| **Repositories** | 3 | 0 | 0% | 🔴 None |
| **Data Models** | 7 | 1 | 14% | 🔴 Low |
| **UI Screens** | 12 | 3 | 25% | 🔴 Low |
| **AI Features** | 3 | 2 | 67% | 🟢 Good |
| **Navigation** | 3 | 1 | 33% | 🟡 Medium |
| **Theme** | 5 | 1 | 20% | 🔴 Low |
| **Database** | 2 | 0 | 0% | 🔴 None |
| **Utilities** | 3 | 1 | 33% | 🟡 Medium |
| **TOTAL** | 65 | 11 | 17% | 🔴 **LOW** |

---

## 🚀 GETTING STARTED

### Step 1: Fix Build Issues
```bash
# Stop Gradle daemon
./gradlew --stop

# Clean build
./gradlew clean

# Run tests
./gradlew testDebugUnitTest
```

### Step 2: Set Up Coverage
```bash
# Add JaCoCo configuration to build.gradle.kts
# (See "Tools & Setup" section above)

# Run coverage report
./gradlew testDebugUnitTest jacocoTestReport
```

### Step 3: Start Phase 1
```bash
# Create test file
touch app/src/test/java/com/nishaantech/mathwiz/ui/home/HomeViewModelTest.kt

# Write first test
# (See "Test Writing Guidelines" section above)

# Run tests
./gradlew testDebugUnitTest --tests "*HomeViewModelTest"
```

---

## 📚 RESOURCES

### Testing Documentation
- [Android Testing Guide](https://developer.android.com/training/testing)
- [Kotlin Coroutines Testing](https://kotlinlang.org/docs/coroutines-testing.html)
- [MockK Documentation](https://mockk.io/)
- [Turbine (Flow Testing)](https://github.com/cashapp/turbine)

### Coverage Tools
- [JaCoCo Documentation](https://www.jacoco.org/jacoco/trunk/doc/)
- [Android Test Coverage](https://developer.android.com/studio/test/test-coverage)

### Best Practices
- [Test Pyramid](https://martinfowler.com/articles/practical-test-pyramid.html)
- [Testing Best Practices](https://developer.android.com/training/testing/fundamentals/test-doubles)

---

## 🎯 FINAL GOALS

### Production Readiness Checklist

- [ ] **Line Coverage**: ≥ 70% (Currently: ~17%)
- [ ] **Branch Coverage**: ≥ 65% (Currently: ~10%)
- [ ] **Method Coverage**: ≥ 85% (Currently: ~20%)
- [ ] **All Critical Paths Tested**: ViewModels, Repositories, Business Logic
- [ ] **No Flaky Tests**: All tests pass consistently
- [ ] **Fast Test Suite**: < 2 minutes for unit tests
- [ ] **CI/CD Integration**: Tests run on every commit
- [ ] **Coverage Reports**: Generated and reviewed regularly

---

## 💡 KEY TAKEAWAYS

1. **Current coverage is low (17%)** - Needs significant improvement
2. **AI features are well-tested (67%)** - Good example to follow
3. **Critical business logic needs tests** - ViewModels and Repositories first
4. **Phase-wise approach is manageable** - 4 phases over 4 weeks
5. **Tools are available** - JaCoCo, MockK, Turbine ready to use
6. **Clear path to 70%+ coverage** - Achievable with focused effort

---

**Status**: 📋 **PLAN READY**  
**Next Step**: 🚀 **Start Phase 1 - Critical Business Logic**  
**Timeline**: 4 weeks to 70%+ coverage  
**Effort**: 42-56 hours total

---

*Last Updated: May 1, 2026*  
*Analysis Duration: 45 minutes*  
*Files Analyzed: 65 source, 11 test*  
*Coverage Goal: 70%+ (from 17%)*

