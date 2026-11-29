# Test Quick Reference Card

## Quick Commands

```bash
# Run all tests
./gradlew testDebugUnitTest

# Run specific test class
./gradlew testDebugUnitTest --tests "QuestionGeneratorTest"

# Run tests matching pattern
./gradlew testDebugUnitTest --tests "*Hint*"

# Run with verbose output
./gradlew testDebugUnitTest --info

# View test report
app/build/reports/tests/testDebugUnitTest/index.html

# View coverage report
app/build/reports/kover/htmlDebug/index.html
```

---

## Test File Locations

| Feature | Test File | Tests |
|---------|-----------|-------|
| Question Generation | `ai/QuestionGeneratorTest.kt` | 55 |
| Hint Generation | `ai/HintGeneratorTest.kt` | 43 |
| Player State | `data/model/PlayerStateTest.kt` | 30 |
| Navigation | `navigation/NavigationTest.kt` | 50 |
| Themes | `ui/theme/AppThemesTest.kt` | 37 |
| Onboarding | `ui/onboarding/OnboardingScreenTest.kt` | 55 |
| Quiz Screen | `ui/quiz/QuizScreenTest.kt` | 36 |
| Quiz ViewModel | `ui/quiz/QuizViewModelTest.kt` | 21 |
| Player ViewModel | `ui/PlayerViewModelTest.kt` | 16 |

---

## Test Template

```kotlin
package com.nishaantech.mathwiz.feature

import org.junit.Test
import org.junit.Before
import org.junit.Assert.*

class MyFeatureTest {
    
    private lateinit var featureUnderTest: MyFeature
    
    @Before
    fun setUp() {
        featureUnderTest = MyFeature()
    }
    
    @Test
    fun testBasicFunctionality() {
        // Arrange
        val input = "test"
        
        // Act
        val result = featureUnderTest.process(input)
        
        // Assert
        assertEquals("expected", result)
    }
}
```

---

## Common Assertions

```kotlin
// Equality
assertEquals(expected, actual)
assertNotEquals(unexpected, actual)

// Boolean
assertTrue(condition)
assertFalse(condition)

// Null checks
assertNull(value)
assertNotNull(value)

// Collections
assertTrue(list.contains(item))
assertEquals(3, list.size)

// Ranges
assertTrue(value in 1..100)
assertTrue(value >= 0 && value <= 100)

// Exceptions
assertThrows(Exception::class.java) {
    featureUnderTest.throwException()
}
```

---

## Mocking Quick Reference

```kotlin
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.Mockito.*

// Setup
@Mock
private lateinit var mockDependency: Dependency

@Before
fun setUp() {
    MockitoAnnotations.openMocks(this)
}

// Mock return values
`when`(mockDependency.method()).thenReturn(value)

// Verify calls
verify(mockDependency).method()
verify(mockDependency, times(2)).method()
verify(mockDependency, never()).method()

// Throw exceptions
`when`(mockDependency.method()).thenThrow(Exception())

// Argument matchers
verify(mockDependency).method(eq(expectedArg))
verify(mockDependency).method(any())
```

---

## Test Naming Convention

```kotlin
// Pattern: test[What][Condition][Expected Result]

// Good examples
testGenerateAdditionWithEasyDifficulty()
testHintGenerationReturnsThreeHints()
testPlayerStateWithZeroXp()
testNavigationFromHomeToQuiz()
testThemeColorValidation()

// Avoid
test1()
testIt()
testFunction()
```

---

## Current Test Coverage

```
Total Tests: 343 ✅
Pass Rate: 100% ✅
Execution Time: 10.4 seconds ✅

By Package:
- AI Features: 98 tests
- Data Models: 30 tests
- Navigation: 50 tests
- UI Components: 148 tests
- Other: 17 tests
```

---

## Debugging Tips

```bash
# Run single test with stack trace
./gradlew testDebugUnitTest --tests "QuestionGeneratorTest.testGenerateAddition" --stacktrace

# Run with debug output
./gradlew testDebugUnitTest --debug

# Clean and rebuild
./gradlew clean testDebugUnitTest

# Check test compilation
./gradlew compileDebugUnitTestKotlin
```

---

## Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| Test won't compile | Check imports, verify class names |
| Mock not working | Verify @Mock annotation, check initialization |
| Assertion fails | Print actual value, check expected value |
| Test is flaky | Remove random data, mock external calls |
| Test is slow | Reduce data size, mock expensive operations |
| Coverage report missing | Run `./gradlew koverHtmlReport` |

---

## Test Organization

```
app/src/test/java/com/nishaantech/mathwiz/
├── ai/                          # AI features
│   ├── QuestionGeneratorTest.kt
│   └── HintGeneratorTest.kt
├── data/                        # Data layer
│   └── model/
│       └── PlayerStateTest.kt
├── navigation/                  # Navigation
│   └── NavigationTest.kt
└── ui/                          # UI layer
    ├── PlayerViewModelTest.kt
    ├── theme/
    │   └── AppThemesTest.kt
    ├── onboarding/
    │   └── OnboardingScreenTest.kt
    └── quiz/
        ├── QuizScreenTest.kt
        └── QuizViewModelTest.kt
```

---

## Before Committing

```bash
# 1. Run all tests
./gradlew testDebugUnitTest

# 2. Check coverage
./gradlew koverHtmlReport

# 3. Verify no compilation errors
./gradlew compileDebugUnitTestKotlin

# 4. Run specific affected tests
./gradlew testDebugUnitTest --tests "*YourFeature*"

# 5. Commit only if all tests pass ✅
```

---

## Documentation Files

- **TEST_CASES_SUMMARY.md** - Detailed AI test cases
- **UI_TESTS_SUMMARY.md** - Detailed UI test cases
- **TESTING_QUICK_START.md** - Getting started guide
- **TEST_EXECUTION_SUMMARY.md** - Current test status
- **TEST_MAINTENANCE_GUIDE.md** - Maintenance and extension guide
- **TEST_QUICK_REFERENCE.md** - This file

---

## Key Statistics

| Metric | Value |
|--------|-------|
| Total Tests | 343 |
| Pass Rate | 100% |
| Execution Time | 10.4s |
| Test Files | 9 |
| Code Coverage | 62% |
| Fastest Test | 0.005s |
| Slowest Test | 8.986s |

---

## Next Steps

1. ✅ Run tests: `./gradlew testDebugUnitTest`
2. ✅ View report: `app/build/reports/tests/testDebugUnitTest/index.html`
3. ✅ Check coverage: `app/build/reports/kover/htmlDebug/index.html`
4. ✅ Add new tests as features are added
5. ✅ Keep tests updated with code changes

---

## Resources

- [JUnit 4 Docs](https://junit.org/junit4/)
- [Mockito Docs](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)
- [Kotlin Testing](https://kotlinlang.org/docs/testing.html)
- [Android Testing](https://developer.android.com/training/testing)

---

**Last Updated**: April 22, 2026  
**Test Suite Status**: ✅ All 343 tests passing

