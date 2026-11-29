# ⚡ QUICK START - TEST COVERAGE EXPANSION

**Goal**: Increase code coverage from 25-30% to 70%+  
**Time**: 9-15 hours  
**Status**: Tests created, compilation fixes needed

---

## 🚀 START HERE

### Step 1: Compile Tests (5 minutes)
```bash
./gradlew app:testDebugUnitTest
```

**Expected Result**: 
- PlayerViewModelTest: ✅ PASS (25+ tests)
- QuizViewModelTest: ❌ FAIL (needs fixes)
- Other tests: ❌ FAIL (need recreation)

### Step 2: Fix QuizViewModelTest (1-2 hours)
**File**: `app/src/test/java/com/nishaantech/mathwiz/ui/quiz/QuizViewModelTest.kt`

**Changes Needed**:
1. Replace `advance(true)` with:
   ```kotlin
   var completed = false
   quizViewModel.advance { score, correct, total, bonus ->
       completed = true
   }
   ```

2. Remove all `getHint()` calls - method doesn't exist

3. Remove `stateAt()` tests - method is private

4. Fix model constructors:
   ```kotlin
   // WRONG:
   QuizSet(id = "set_1", name = "Set 1", questions = ...)
   
   // CORRECT:
   QuizSet(setNumber = 1, level = QuizLevel.BEGINNER, questions = ...)
   ```

### Step 3: Recreate QuizDaoTest (1-2 hours)
**File**: `app/src/test/java/com/nishaantech/mathwiz/data/db/QuizDaoTest.kt`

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

### Step 4: Recreate QuizFlowIntegrationTest (1-2 hours)
**File**: `app/src/test/java/com/nishaantech/mathwiz/integration/QuizFlowIntegrationTest.kt`

**Key Tests**:
- Load quiz
- Answer questions
- Complete quiz
- Record result
- Verify state updated

### Step 5: Add Manager Tests (2-3 hours)
**Files to Create**:
- `DailyChallengeManagerTest.kt`
- `AdaptiveDifficultyManagerTest.kt`
- `ParentalControlsManagerTest.kt`

### Step 6: Add Navigation Tests (1-2 hours)
**File**: `NavigationTest.kt`

**Tests**:
- Screen routing
- Navigation arguments
- Back stack management

### Step 7: Verify Coverage (30 minutes)
```bash
./gradlew app:koverHtmlReport
```

**View**: `app/build/reports/kover/html/index.html`

**Check**:
- Overall: 70%+
- Critical paths: 90%+
- Data layer: 85%+

---

## 📋 CHECKLIST

### Before Starting
- [ ] Read `NEXT_STEPS_TEST_COVERAGE.md`
- [ ] Understand model constructors
- [ ] Know testing patterns

### While Working
- [ ] Fix one test file at a time
- [ ] Compile after each fix
- [ ] Run tests to verify
- [ ] Commit changes

### After Completion
- [ ] All tests pass
- [ ] Coverage >= 70%
- [ ] No regressions
- [ ] Documentation updated

---

## 🔧 COMMON FIXES

### Fix 1: Wrong Method Signature
```kotlin
// WRONG:
quizViewModel.advance(true)

// CORRECT:
quizViewModel.advance { score, correct, total, bonus ->
    // Handle completion
}
```

### Fix 2: Wrong Model Constructor
```kotlin
// WRONG:
Chapter(id = "ch1", name = "Chapter 1", subject = "math", sets = ...)

// CORRECT:
Chapter(
    id = "ch1",
    subject = "math",
    icon = "🧮",
    name = "Chapter 1",
    subtitle = "Learn chapter 1",
    colorHex = 0xFF6C35DE,
    backgroundColorHex = 0xFFE8D5F2,
    sets = ...
)
```

### Fix 3: Missing Import
```kotlin
// Add to imports:
import androidx.compose.ui.Modifier
import androidx.compose.material3.CircularProgressIndicator
```

### Fix 4: Private Method Access
```kotlin
// WRONG:
val state = quizViewModel.stateAt(2, 1)

// CORRECT:
// Test through public methods only
```

---

## 📊 PROGRESS TRACKING

### Coverage Goals
| Milestone | Coverage | Tests | Status |
|-----------|----------|-------|--------|
| Start | 25-30% | 24 | ✅ |
| After PlayerVM | 30-35% | 49 | ⏳ |
| After QuizVM | 35-40% | 79 | ⏳ |
| After Database | 40-50% | 99 | ⏳ |
| After Managers | 55-65% | 120+ | ⏳ |
| After Navigation | 65-70% | 135+ | ⏳ |
| Final | 70%+ | 150+ | ⏳ |

---

## ⏱️ TIME ESTIMATES

| Task | Time | Priority |
|------|------|----------|
| Fix QuizViewModelTest | 1-2h | 🔴 |
| Recreate QuizDaoTest | 1-2h | 🔴 |
| Recreate QuizFlowIntegrationTest | 1-2h | 🔴 |
| Add Manager Tests | 2-3h | 🟠 |
| Add Navigation Tests | 1-2h | 🟠 |
| Verify Coverage | 0.5h | 🟠 |
| **TOTAL** | **9-15h** | |

---

## 🎯 SUCCESS CRITERIA

✅ **All tests compile**  
✅ **All tests pass**  
✅ **Coverage >= 70%**  
✅ **Critical paths >= 90%**  
✅ **No regressions**  

---

## 📚 RESOURCES

### Model Constructors
```kotlin
// Chapter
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

// QuizSet
QuizSet(
    setNumber = 1,
    level = QuizLevel.BEGINNER,
    questions = listOf(...)
)

// QuizQuestion
QuizQuestion(
    question = "2+2=?",
    correctAnswer = "4",
    options = listOf("3", "4", "5", "6")
)

// PlayerState
PlayerState(
    playerName = "TestPlayer",
    totalXp = 0,
    level = 1,
    streak = 0,
    unlockedBadges = emptyList()
)
```

### Test Pattern
```kotlin
@OptIn(ExperimentalCoroutinesApi::class)
class MyTest {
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

---

## 🆘 TROUBLESHOOTING

### Tests Won't Compile
1. Check imports
2. Verify model constructors
3. Check method signatures
4. Look at error messages

### Tests Timeout
1. Use `advanceUntilIdle()` properly
2. Check for infinite loops
3. Verify coroutine cancellation

### Coverage Not Increasing
1. Verify tests are actually running
2. Check coverage report
3. Add more tests for untested code

---

## 📞 NEED HELP?

### Check These Files
1. `NEXT_STEPS_TEST_COVERAGE.md` - Detailed instructions
2. `TEST_COVERAGE_IMPLEMENTATION_SUMMARY.md` - Progress summary
3. `PRODUCTION_READINESS_STATUS.md` - Overall status

### Common Issues
- Model constructor errors → See "COMMON FIXES"
- Method signature errors → See "COMMON FIXES"
- Import errors → See "COMMON FIXES"

---

**Last Updated**: May 10, 2026  
**Status**: Ready to start  
**Estimated Completion**: 2-3 days

