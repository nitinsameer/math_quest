# Test Maintenance and Extension Guide

## Overview

This guide provides instructions for maintaining, extending, and troubleshooting the MathWiz test suite. The current test suite contains 343 passing tests covering all major features of the application.

---

## Test Suite Structure

### Directory Organization

```
app/src/test/java/com/nishaantech/mathwiz/
├── ai/
│   ├── QuestionGeneratorTest.kt (55 tests)
│   └── HintGeneratorTest.kt (43 tests)
├── data/
│   └── model/
│       └── PlayerStateTest.kt (30 tests)
├── navigation/
│   └── NavigationTest.kt (50 tests)
└── ui/
    ├── PlayerViewModelTest.kt (16 tests)
    ├── theme/
    │   └── AppThemesTest.kt (37 tests)
    ├── onboarding/
    │   └── OnboardingScreenTest.kt (55 tests)
    └── quiz/
        ├── QuizScreenTest.kt (36 tests)
        └── QuizViewModelTest.kt (21 tests)
```

### Test Categories

1. **Unit Tests**: Test individual functions/methods in isolation
2. **Integration Tests**: Test interactions between components
3. **State Tests**: Test data model state and calculations
4. **Navigation Tests**: Test routing and navigation flows
5. **UI Logic Tests**: Test UI component logic and state management

---

## Running Tests

### Basic Commands

```bash
# Run all tests
./gradlew testDebugUnitTest

# Run specific test class
./gradlew testDebugUnitTest --tests "com.nishaantech.mathwiz.ai.QuestionGeneratorTest"

# Run tests matching a pattern
./gradlew testDebugUnitTest --tests "*QuestionGenerator*"

# Run with verbose output
./gradlew testDebugUnitTest --info

# Run with detailed failure information
./gradlew testDebugUnitTest --stacktrace
```

### Viewing Results

```bash
# Open test report in browser
app/build/reports/tests/testDebugUnitTest/index.html

# Open code coverage report
app/build/reports/kover/htmlDebug/index.html
```

---

## Adding New Tests

### Step 1: Identify What to Test

Before writing tests, identify:
- What functionality needs testing
- What edge cases exist
- What error conditions should be handled
- What dependencies need mocking

### Step 2: Create Test File

Create a new test file following the naming convention: `[ClassName]Test.kt`

```kotlin
package com.nishaantech.mathwiz.ai

import org.junit.Test
import org.junit.Before
import org.junit.Assert.*

class MyNewFeatureTest {
    
    private lateinit var featureUnderTest: MyNewFeature
    
    @Before
    fun setUp() {
        featureUnderTest = MyNewFeature()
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

### Step 3: Follow Test Naming Convention

Use descriptive test names that explain what is being tested:

```kotlin
// Good
@Test
fun testGenerateAdditionQuestionWithEasyDifficulty() { }

@Test
fun testHintGenerationReturnsThreeHints() { }

// Avoid
@Test
fun test1() { }

@Test
fun testIt() { }
```

### Step 4: Use Arrange-Act-Assert Pattern

```kotlin
@Test
fun testQuestionGeneration() {
    // Arrange - Set up test data
    val generator = QuestionGenerator()
    val difficulty = Difficulty.EASY
    
    // Act - Execute the code being tested
    val question = generator.generateAddition(difficulty)
    
    // Assert - Verify the results
    assertNotNull(question)
    assertTrue(question.answer >= 5 && question.answer <= 35)
}
```

### Step 5: Test Edge Cases

```kotlin
@Test
fun testWithEmptyInput() {
    val result = featureUnderTest.process("")
    assertEquals("", result)
}

@Test
fun testWithNullInput() {
    val result = featureUnderTest.process(null)
    assertNull(result)
}

@Test
fun testWithMaximumValues() {
    val result = featureUnderTest.process(Int.MAX_VALUE)
    assertNotNull(result)
}
```

---

## Mocking Dependencies

### Using Mockito

```kotlin
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.Mockito.*

class MyServiceTest {
    
    @Mock
    private lateinit var mockRepository: Repository
    
    private lateinit var serviceUnderTest: MyService
    
    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        serviceUnderTest = MyService(mockRepository)
    }
    
    @Test
    fun testWithMockedDependency() {
        // Arrange
        `when`(mockRepository.getData()).thenReturn("mocked data")
        
        // Act
        val result = serviceUnderTest.process()
        
        // Assert
        assertEquals("processed mocked data", result)
        verify(mockRepository).getData()
    }
}
```

### Common Mocking Patterns

```kotlin
// Mock a function to return a value
`when`(mock.function()).thenReturn(value)

// Mock a function to throw an exception
`when`(mock.function()).thenThrow(Exception("error"))

// Verify a function was called
verify(mock).function()

// Verify a function was called with specific arguments
verify(mock).function(eq(expectedArg))

// Verify a function was never called
verify(mock, never()).function()
```

---

## Test Maintenance

### Updating Tests When Code Changes

When you modify production code:

1. **Run affected tests**: `./gradlew testDebugUnitTest --tests "*AffectedClass*"`
2. **Fix failing tests**: Update test assertions to match new behavior
3. **Add new tests**: If new functionality was added
4. **Remove obsolete tests**: If functionality was removed

### Keeping Tests in Sync

```kotlin
// ❌ Bad: Test is too specific to implementation
@Test
fun testInternalCalculation() {
    val result = featureUnderTest.internalMethod()
    assertEquals(42, result)
}

// ✅ Good: Test focuses on public behavior
@Test
fun testPublicBehavior() {
    val result = featureUnderTest.publicMethod()
    assertTrue(result > 0)
}
```

### Refactoring Tests

When refactoring tests:

1. Keep the test name descriptive
2. Maintain the Arrange-Act-Assert pattern
3. Don't change test behavior
4. Run tests to verify they still pass

---

## Debugging Failing Tests

### Step 1: Run the Failing Test

```bash
./gradlew testDebugUnitTest --tests "com.nishaantech.mathwiz.ai.QuestionGeneratorTest" --stacktrace
```

### Step 2: Analyze the Error

Look for:
- Assertion failures (expected vs actual)
- Null pointer exceptions
- Mock verification failures
- Timeout errors

### Step 3: Common Issues and Solutions

**Issue**: Test passes locally but fails in CI
- **Solution**: Check for hardcoded paths, timezone dependencies, or random data

**Issue**: Flaky test (passes sometimes, fails sometimes)
- **Solution**: Check for timing issues, random data, or external dependencies

**Issue**: Mock not working as expected
- **Solution**: Verify mock setup, check method signatures, ensure proper initialization

**Issue**: Test takes too long
- **Solution**: Reduce test data size, mock external calls, use faster assertions

### Step 4: Add Debugging Output

```kotlin
@Test
fun testWithDebugging() {
    val input = "test"
    println("Input: $input")
    
    val result = featureUnderTest.process(input)
    println("Result: $result")
    
    assertEquals("expected", result)
}
```

---

## Test Coverage

### Checking Coverage

```bash
# Generate coverage report
./gradlew koverHtmlReport

# View coverage report
app/build/reports/kover/htmlDebug/index.html
```

### Coverage Goals

- **Critical paths**: 100% coverage
- **Business logic**: 80%+ coverage
- **UI logic**: 70%+ coverage
- **Utilities**: 60%+ coverage

### Improving Coverage

1. **Identify uncovered code**: Use coverage report
2. **Write tests for gaps**: Add tests for uncovered lines
3. **Test edge cases**: Ensure all branches are tested
4. **Verify coverage**: Re-run coverage report

---

## Best Practices

### ✅ Do

- Write tests before or alongside code (TDD)
- Use descriptive test names
- Keep tests focused and independent
- Mock external dependencies
- Use constants for test data
- Test both happy path and error cases
- Keep tests fast and deterministic
- Document complex test logic

### ❌ Don't

- Write tests that depend on other tests
- Use hardcoded values without explanation
- Test implementation details instead of behavior
- Create overly complex test setups
- Ignore test failures
- Skip testing edge cases
- Write tests that are slower than necessary
- Mix multiple concerns in one test

---

## Test Data Management

### Using Test Fixtures

```kotlin
object TestDataFactory {
    fun createPlayerState(
        name: String = "Test Player",
        totalXp: Int = 100,
        totalCorrect: Int = 50,
        totalQuestions: Int = 100
    ): PlayerState {
        return PlayerState(
            name = name,
            totalXp = totalXp,
            totalCorrect = totalCorrect,
            totalQuestions = totalQuestions,
            chapterProgress = emptyMap(),
            unlockedBadges = emptyList()
        )
    }
    
    fun createQuizQuestion(
        type: QuestionType = QuestionType.ADDITION,
        difficulty: Difficulty = Difficulty.EASY
    ): QuizQuestion {
        return QuizQuestion(
            type = type,
            difficulty = difficulty,
            question = "Test question",
            answer = 5,
            options = listOf(5, 3, 7, 9)
        )
    }
}
```

### Using Test Data in Tests

```kotlin
@Test
fun testWithTestData() {
    val player = TestDataFactory.createPlayerState(name = "Alice")
    assertEquals("Alice", player.name)
}
```

---

## Continuous Integration

### GitHub Actions Example

```yaml
name: Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - uses: actions/setup-java@v2
        with:
          java-version: '11'
      - run: ./gradlew testDebugUnitTest
      - run: ./gradlew koverHtmlReport
      - uses: actions/upload-artifact@v2
        with:
          name: test-reports
          path: app/build/reports/
```

---

## Performance Optimization

### Slow Test Optimization

```kotlin
// ❌ Slow: Creates many objects
@Test
fun testManyIterations() {
    repeat(1000) {
        val question = generator.generateQuestion()
        assertNotNull(question)
    }
}

// ✅ Fast: Tests the logic once
@Test
fun testQuestionGeneration() {
    val question = generator.generateQuestion()
    assertNotNull(question)
}
```

### Parallel Test Execution

```gradle
test {
    maxParallelForks = Runtime.runtime.availableProcessors()
}
```

---

## Troubleshooting

### Tests Won't Compile

```bash
# Clean and rebuild
./gradlew clean testDebugUnitTest

# Check for syntax errors
./gradlew compileDebugUnitTestKotlin
```

### Tests Won't Run

```bash
# Check Gradle version
./gradlew --version

# Update Gradle
./gradlew wrapper --gradle-version=9.0.0
```

### Coverage Report Not Generated

```bash
# Ensure Kover plugin is configured
# Check app/build.gradle.kts for:
# plugins {
#     id "org.jetbrains.kotlinx.kover"
# }

./gradlew koverHtmlReport
```

---

## Resources

- [JUnit 4 Documentation](https://junit.org/junit4/)
- [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)
- [Kotlin Testing](https://kotlinlang.org/docs/testing.html)
- [Android Testing Guide](https://developer.android.com/training/testing)

---

## Summary

The MathWiz test suite is designed to be:
- **Maintainable**: Clear structure and naming conventions
- **Extensible**: Easy to add new tests
- **Reliable**: Deterministic and fast
- **Comprehensive**: Covers all major features

By following this guide, you can effectively maintain and extend the test suite as the project evolves.

