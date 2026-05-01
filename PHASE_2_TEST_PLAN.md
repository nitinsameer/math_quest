# 🚀 PHASE 2: USER FLOWS & INTEGRATION TESTS

**Date**: May 1, 2026  
**Status**: 🟡 **IN-PROGRESS**  
**Target Coverage**: 60-65%  
**Estimated Effort**: 12-16 hours  
**Timeline**: Week 2

---

## 📋 PHASE 2 OBJECTIVES

### Primary Goals
1. ✅ Create tests for all remaining ViewModels (8 total)
2. ✅ Create Repository tests with proper mocking
3. ✅ Create integration tests for key user flows
4. ✅ Increase coverage from 17% to 60-65%

### ViewModels to Test (8 total)
1. **PlayerViewModel** - Player state management
2. **OnboardingViewModel** - Player name input
3. **ThemeViewModel** - Theme selection
4. **QuizViewModel** - Quiz execution
5. **ProgressViewModel** - Progress tracking
6. **ChapterDetailViewModel** - Chapter details
7. **DailyChallengeViewModel** - Daily challenge management
8. **DailyChallengeQuizViewModel** - Daily challenge quiz

### Repositories to Test (3 total)
1. **QuizRepository** - Quiz data access
2. **PlayerRepository** - Player data persistence
3. **DailyChallengeManager** - Daily challenge logic

---

## 📊 CURRENT STATUS

### Phase 1 Results
- ✅ Build: SUCCESSFUL
- ✅ Tests: 141 passing (139 + 2 pre-existing failures)
- ✅ Data Models: 3 tested (Chapter, QuizQuestion, PlayerState)
- ✅ AI Features: 2 tested (HintGenerator, QuestionGenerator)

### Phase 2 Starting Point
- Current Coverage: ~17%
- Test Files: 5 (down from 11 problematic ones)
- Build Status: ✅ CLEAN

---

## 🎯 PHASE 2 IMPLEMENTATION PLAN

### Week 1: ViewModel Tests (Days 1-5)

#### Day 1: Simple ViewModels (4-5 hours)
**PlayerViewModel** (1-2 hours)
- Test: playerState flow emits correctly
- Test: playerState updates from repository
- Test: handles repository errors

**OnboardingViewModel** (1-2 hours)
- Test: nameInput state updates
- Test: saveName() persists name
- Test: handles save errors

**ThemeViewModel** (1-2 hours)
- Test: theme selection updates
- Test: theme persists to preferences
- Test: loads saved theme on init

#### Day 2: Quiz ViewModels (4-5 hours)
**QuizViewModel** (2-3 hours)
- Test: loads quiz questions
- Test: tracks current question index
- Test: validates answer selection
- Test: calculates score correctly
- Test: handles quiz completion

**ProgressViewModel** (2-3 hours)
- Test: loads all chapters
- Test: calculates overall progress
- Test: groups chapters by subject
- Test: updates on player state changes

#### Day 3: Challenge ViewModels (4-5 hours)
**ChapterDetailViewModel** (2-3 hours)
- Test: loads chapter by ID
- Test: tracks set progress
- Test: calculates completion percentage
- Test: updates player state on completion

**DailyChallengeViewModel** (2-3 hours)
- Test: loads today's challenge
- Test: checks if challenge completed
- Test: tracks streak correctly
- Test: handles challenge completion

#### Day 4: Daily Challenge Quiz (3-4 hours)
**DailyChallengeQuizViewModel** (3-4 hours)
- Test: loads daily challenge
- Test: tracks current question
- Test: validates answers
- Test: calculates score
- Test: handles completion

#### Day 5: Repository Tests (4-5 hours)
**QuizRepository** (2-3 hours)
- Test: getAllChapters() returns data
- Test: getChapter() by ID
- Test: handles database errors
- Test: StateFlow updates

**PlayerRepository** (1-2 hours)
- Test: savePlayerName() persists
- Test: savePlayerState() persists
- Test: playerStateFlow emits updates

**DailyChallengeManager** (1-2 hours)
- Test: getTodayChallenge() generates challenge
- Test: completeDailyChallenge() updates state
- Test: getProgress() returns progress
- Test: getStats() returns statistics

---

## 🛠️ TESTING PATTERNS

### ViewModel Test Template
```kotlin
@OptIn(ExperimentalCoroutinesApi::class)
class MyViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var mockRepo: MyRepository
    private lateinit var viewModel: MyViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockRepo = mockk(relaxed = true)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `test description`() = runTest {
        // Arrange
        coEvery { mockRepo.getData() } returns testData

        // Act
        viewModel = MyViewModel(mockRepo)
        advanceUntilIdle()

        // Assert
        assertEquals(expected, viewModel.uiState.value.data)
    }
}
```

### Repository Test Template
```kotlin
class MyRepositoryTest {
    private lateinit var mockContext: Context
    private lateinit var mockDao: MyDao
    private lateinit var repository: MyRepository

    @Before
    fun setup() {
        mockContext = mockk(relaxed = true)
        mockDao = mockk(relaxed = true)
    }

    @Test
    fun `test description`() = runTest {
        // Arrange
        coEvery { mockDao.getData() } returns testData
        repository = MyRepository(mockContext)

        // Act
        val result = repository.getData()

        // Assert
        assertEquals(testData, result)
    }
}
```

---

## 📈 COVERAGE TARGETS

### By Component
| Component | Current | Phase 2 Target | Phase 2 Effort |
|-----------|---------|----------------|----------------|
| ViewModels | 0% | 80% | 8-10h |
| Repositories | 0% | 70% | 3-4h |
| Data Models | 43% | 100% | 1-2h |
| AI Features | 67% | 80% | 1h |
| **TOTAL** | **17%** | **60-65%** | **12-16h** |

### By File Type
- **ViewModel Tests**: 8 files (40-50 tests)
- **Repository Tests**: 3 files (15-20 tests)
- **Data Model Tests**: 3 files (15-20 tests)
- **Total New Tests**: ~70-90 tests

---

## ✅ SUCCESS CRITERIA

### Phase 2 Complete When:
- ✅ All 8 ViewModels have tests
- ✅ All 3 Repositories have tests
- ✅ Coverage ≥ 60%
- ✅ All tests pass
- ✅ Build is clean

### Quality Metrics:
- ✅ Each test has clear Arrange-Act-Assert
- ✅ Tests use proper mocking (mockk)
- ✅ Tests handle async operations (runTest)
- ✅ Tests verify state changes
- ✅ Tests verify error handling

---

## 🚀 QUICK START

### 1. Create ViewModel Test
```bash
touch app/src/test/java/com/nishaantech/mathwiz/ui/PlayerViewModelTest.kt
```

### 2. Run Tests
```bash
./gradlew testDebugUnitTest
```

### 3. Check Coverage
```bash
./gradlew testDebugUnitTest jacocoTestReport
```

---

## 📝 NOTES

### Key Considerations
1. **Async Operations**: Use `runTest` and `advanceUntilIdle()`
2. **StateFlow**: Collect and verify emissions
3. **Error Handling**: Test both success and failure paths
4. **Mocking**: Use mockk for dependencies
5. **Coroutine Scope**: Properly manage test dispatcher

### Common Pitfalls to Avoid
- ❌ Not using `runTest` for suspend functions
- ❌ Not calling `advanceUntilIdle()` after operations
- ❌ Not resetting Main dispatcher in tearDown
- ❌ Not mocking all dependencies
- ❌ Not testing error paths

---

## 📊 PROGRESS TRACKING

### Completion Checklist
- [ ] PlayerViewModel tests
- [ ] OnboardingViewModel tests
- [ ] ThemeViewModel tests
- [ ] QuizViewModel tests
- [ ] ProgressViewModel tests
- [ ] ChapterDetailViewModel tests
- [ ] DailyChallengeViewModel tests
- [ ] DailyChallengeQuizViewModel tests
- [ ] QuizRepository tests
- [ ] PlayerRepository tests
- [ ] DailyChallengeManager tests
- [ ] Coverage ≥ 60%
- [ ] All tests passing
- [ ] Build clean

---

**Status**: 🟡 **READY TO START**  
**Next Action**: Create PlayerViewModel tests  
**Estimated Time**: 12-16 hours  
**Target Completion**: End of Week 2
