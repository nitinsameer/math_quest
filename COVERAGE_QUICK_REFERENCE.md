# 📊 CODE COVERAGE - QUICK REFERENCE

**Current Coverage**: 🔴 **17%** (11/65 files)  
**Target Coverage**: 🎯 **70%+**  
**Timeline**: 4 weeks  
**Effort**: 42-56 hours

---

## 🎯 PHASE OVERVIEW

| Phase | Focus | Timeline | Effort | Target Coverage |
|-------|-------|----------|--------|-----------------|
| **Phase 1** | Critical Business Logic | Week 1 | 16-20h | 40-45% |
| **Phase 2** | User Flows & Integration | Week 2 | 12-16h | 60-65% |
| **Phase 3** | Edge Cases & Polish | Week 3 | 8-12h | 70-75% |
| **Phase 4** | Comprehensive Coverage | Week 4 | 6-8h | 80-85% |

---

## 📋 CURRENT STATUS

### ✅ What's Tested (17%)

```
AI Features        ████████████████░░░░  67% (2/3)
Navigation         ████████░░░░░░░░░░░░  33% (1/3)
UI Screens         █████░░░░░░░░░░░░░░░  25% (3/12)
ViewModels         ████░░░░░░░░░░░░░░░░  22% (2/9)
Theme System       ████░░░░░░░░░░░░░░░░  20% (1/5)
Data Models        ███░░░░░░░░░░░░░░░░░  14% (1/7)
Data Layer         ███░░░░░░░░░░░░░░░░░  13% (1/8)
Database           ░░░░░░░░░░░░░░░░░░░░   0% (0/2)
```

### ❌ What Needs Testing (83%)

**Critical (Must Test)**:
- 7 ViewModels (HomeViewModel, ChapterDetailViewModel, etc.)
- 3 Repositories (QuizRepository, PlayerRepository, AdaptiveDifficultyManager)
- 6 Data Models (Chapter, QuizQuestion, QuizSet, etc.)

**Important (Should Test)**:
- 9 UI Screens (ChapterDetailScreen, ProgressScreen, etc.)
- 2 Navigation components
- 4 Theme components
- 2 Database components

---

## 🚀 PHASE 1: CRITICAL BUSINESS LOGIC

**Week 1 | 16-20 hours | Target: 40-45%**

### Day 1-2: ViewModels (8-10h)
- [ ] HomeViewModel (2-3h)
- [ ] ChapterDetailViewModel (2-3h)
- [ ] ProgressViewModel (2-3h)
- [ ] DailyChallengeViewModel (2-3h)

### Day 3-4: Repositories (6-8h)
- [ ] QuizRepository (3-4h)
- [ ] PlayerRepository (2-3h)
- [ ] AdaptiveDifficultyManager (1-2h)

### Day 5: Data Models (2-3h)
- [ ] Chapter (30min)
- [ ] QuizQuestion (30min)
- [ ] QuizSet (30min)

---

## 🛠️ QUICK START

### 1. Run Existing Tests
```bash
./gradlew testDebugUnitTest
```

### 2. Generate Coverage Report
```bash
./gradlew testDebugUnitTest jacocoTestReport
open app/build/reports/jacoco/jacocoTestReport/html/index.html
```

### 3. Create New Test
```bash
# Example: HomeViewModel test
touch app/src/test/java/com/nishaantech/mathwiz/ui/home/HomeViewModelTest.kt
```

### 4. Test Template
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
    fun `test description`() = runTest {
        // Arrange
        val mockRepo = mockk<QuizRepository>()
        
        // Act
        val viewModel = HomeViewModel(mockRepo)
        advanceUntilIdle()
        
        // Assert
        assertEquals(expected, actual)
    }
}
```

---

## 📊 COVERAGE GOALS

```
Current:  ████░░░░░░░░░░░░░░░░  17%
Phase 1:  ████████░░░░░░░░░░░░  40%
Phase 2:  ████████████░░░░░░░░  60%
Phase 3:  ██████████████░░░░░░  70%
Phase 4:  ████████████████░░░░  80%
Target:   ██████████████░░░░░░  70%+
```

---

## ✅ SUCCESS CRITERIA

### Phase 1 Complete When:
- ✅ 4 ViewModels tested
- ✅ 3 Repositories tested
- ✅ 3 Data Models tested
- ✅ Coverage ≥ 40%
- ✅ All tests pass

### Production Ready When:
- ✅ Coverage ≥ 70%
- ✅ All critical paths tested
- ✅ No flaky tests
- ✅ Tests run in < 2 minutes

---

## 📚 KEY FILES

- **Full Plan**: `CODE_COVERAGE_ANALYSIS_AND_PLAN.md`
- **Test Examples**: `app/src/test/java/com/nishaantech/mathwiz/`
- **Coverage Report**: `app/build/reports/jacoco/jacocoTestReport/html/index.html`

---

**Next Action**: 🚀 Start Phase 1 - Test HomeViewModel

