# 🎯 NEXT STEPS - TEST COVERAGE EXPANSION

**Current Status**: Tests created, compilation fixes needed  
**Target**: 70%+ code coverage  
**Estimated Time**: 9-15 hours

---

## IMMEDIATE ACTIONS (Next 1-2 hours)

### 1. Fix PlayerViewModelTest Compilation
**Status**: ✅ READY - Just needs to compile

```bash
./gradlew app:testDebugUnitTest
```

**Expected Result**: 25+ tests should pass

---

### 2. Fix QuizViewModelTest
**File**: `app/src/test/java/com/nishaantech/mathwiz/ui/quiz/QuizViewModelTest.kt`

**Issues to Fix**:
1. `advance()` method signature - takes callback, not boolean
   ```kotlin
   // WRONG:
   quizViewModel.advance(true)
   
   // CORRECT:
   quizViewModel.advance { score, correct, total, bonus ->
       // Handle completion
   }
   ```

2. Remove `getHint()` calls - method doesn't exist
   ```kotlin
   // WRONG:
   val hint = quizViewModel.getHint()
   
   // CORRECT:
   quizViewModel.showHint()
   ```

3. `stateAt()` is private - cannot test directly
   ```kotlin
   // WRONG:
   val state = quizViewModel.stateAt(2, 1)
   
   // CORRECT:
   // Test through public methods only
   ```

4. Fix model constructors
   ```kotlin
   // WRONG:
   QuizSet(id = "set_1", name = "Set 1", questions = ...)
   
   // CORRECT:
   QuizSet(setNumber = 1, level = QuizLevel.BEGINNER, questions = ...)
   ```

---

### 3. Recreate QuizDaoTest
**File**: `app/src/test/java/com/nishaantech/mathwiz/data/db/QuizDaoTest.kt`

**Key Points**:
- Use `Room.inMemoryDatabaseBuilder()` for testing
- Test DAO operations: insert, query, delete
- Verify nested structure loading
- Test transaction handling

**Template**:
```kotlin
@OptIn(ExperimentalCoroutinesApi::class)
class QuizDaoTest {
    private lateinit var database: QuizDatabase
    private lateinit var dao: QuizDao

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, QuizDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        dao = database.quizDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun `insertChapters inserts chapters successfully`() = runTest {
        // Test implementation
    }
}
```

---

### 4. Recreate QuizFlowIntegrationTest
**File**: `app/src/test/java/com/nishaantech/mathwiz/integration/QuizFlowIntegrationTest.kt`

**Key Points**:
- Test complete quiz flow: load → answer → complete → record
- Verify badge unlocking
- Test error handling
- Test state transitions

**Template**:
```kotlin
@OptIn(ExperimentalCoroutinesApi::class)
class QuizFlowIntegrationTest {
    @Test
    fun `complete quiz flow from start to finish`() = runTest {
        // 1. Load quiz
        // 2. Answer questions
        // 3. Complete quiz
        // 4. Record result
        // 5. Verify state updated
    }
}
```

---

## PHASE 2: ADD MANAGER TESTS (2-3 hours)

### 5. DailyChallengeManagerTest
**File**: `app/src/test/java/com/nishaantech/mathwiz/data/DailyChallengeManagerTest.kt`

**Tests to Add**:
- Get today's challenge
- Complete challenge
- Track progress
- Calculate streak
- Handle missing challenge

---

### 6. AdaptiveDifficultyManagerTest
**File**: `app/src/test/java/com/nishaantech/mathwiz/data/AdaptiveDifficultyManagerTest.kt`

**Tests to Add**:
- Calculate difficulty based on performance
- Adjust difficulty up/down
- Handle edge cases

---

### 7. ParentalControlsManagerTest
**File**: `app/src/test/java/com/nishaantech/mathwiz/util/ParentalControlsManagerTest.kt`

**Tests to Add**:
- Consent validation
- Age verification
- Data collection restrictions

---

## PHASE 3: ADD NAVIGATION TESTS (1-2 hours)

### 8. NavigationTest
**File**: `app/src/test/java/com/nishaantech/mathwiz/navigation/NavigationTest.kt`

**Tests to Add**:
- Screen routing
- Navigation arguments
- Back stack management
- Deep linking

---

## PHASE 4: VERIFY COVERAGE (0.5 hours)

### 9. Generate Coverage Report
```bash
./gradlew app:koverHtmlReport
```

**View Report**:
```
app/build/reports/kover/html/index.html
```

**Check**:
- Overall coverage: 70%+
- Critical paths: 90%+
- Data layer: 85%+
- UI: 60%+

---

## TESTING CHECKLIST

### Before Running Tests
- [ ] All files compile without errors
- [ ] All imports are correct
- [ ] All model constructors match actual API
- [ ] All method signatures are correct

### While Running Tests
- [ ] No timeout errors
- [ ] No flaky tests
- [ ] All assertions pass
- [ ] No memory leaks

### After Tests Pass
- [ ] Coverage report generated
- [ ] Coverage >= 70%
- [ ] Critical paths >= 90%
- [ ] No regressions

---

## QUICK REFERENCE: MODEL CONSTRUCTORS

### Chapter
```kotlin
Chapter(
    id = "math_ch1",
    subject = "math",
    icon = "🧮",
    name = "Addition",
    subtitle = "Learn addition",
    colorHex = 0xFF6C35DE,
    backgroundColorHex = 0xFFE8D5F2,
    sets = listOf(...)
)
```

### QuizSet
```kotlin
QuizSet(
    setNumber = 1,
    level = QuizLevel.BEGINNER,
    questions = listOf(...)
)
```

### QuizQuestion
```kotlin
QuizQuestion(
    question = "2+2=?",
    correctAnswer = "4",
    options = listOf("3", "4", "5", "6")
)
```

### PlayerState
```kotlin
PlayerState(
    playerName = "TestPlayer",
    totalXp = 0,
    level = 1,
    streak = 0,
    unlockedBadges = emptyList()
)
```

---

## QUICK REFERENCE: TEST PATTERNS

### ViewModel Test
```kotlin
@OptIn(ExperimentalCoroutinesApi::class)
class MyViewModelTest {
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
    fun `test description`() = runTest {
        advanceUntilIdle()
    }
}
```

### Mock StateFlow
```kotlin
val stateFlow = MutableStateFlow(initialValue)
coEvery { mockRepo.stateFlow } returns stateFlow.asStateFlow()
```

### Verify Suspend Function
```kotlin
coVerify { mockRepo.saveData(any()) }
coVerify(exactly = 2) { mockRepo.saveData(any()) }
```

---

## ESTIMATED TIMELINE

| Phase | Task | Time | Status |
|-------|------|------|--------|
| 1 | Fix compilation | 1-2h | ⏳ PENDING |
| 2 | Add manager tests | 2-3h | ⏳ PENDING |
| 3 | Add navigation tests | 1-2h | ⏳ PENDING |
| 4 | Verify coverage | 0.5h | ⏳ PENDING |
| **TOTAL** | | **9-15h** | |

---

## SUCCESS CRITERIA

✅ **Coverage**: 70%+ overall, 90%+ critical paths  
✅ **Tests**: 120+ tests passing  
✅ **Quality**: No flaky tests, no timeouts  
✅ **Performance**: Tests complete in < 5 minutes  
✅ **Documentation**: All tests well-commented  

---

## RESOURCES

- **Kotlin Testing**: https://kotlinlang.org/docs/testing.html
- **Mockk**: https://mockk.io/
- **Coroutines Testing**: https://kotlinlang.org/docs/coroutine-context-and-dispatchers.html#testing
- **Room Testing**: https://developer.android.com/training/data-storage/room/testing-db
- **Kover**: https://github.com/Kotlin/kotlinx-kover

---

**Last Updated**: May 10, 2026  
**Next Review**: After Phase 1 completion

