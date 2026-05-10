# Quick Test Commands Reference

## Compilation

### Compile All Unit Tests
```bash
.\gradlew.bat app:compileDebugUnitTestKotlin
```

### Compile Specific Test File
```bash
# QuizDaoTest only
.\gradlew.bat app:compileDebugUnitTestKotlin --include-build app -x :app:compileDebugUnitTestKotlin

# Or just compile the main app
.\gradlew.bat app:compileDebugKotlin
```

---

## Running Tests

### Run All Unit Tests
```bash
.\gradlew.bat app:testDebugUnitTest
```

### Run Specific Test Class
```bash
# QuizDaoTest
.\gradlew.bat app:testDebugUnitTest --tests "*QuizDaoTest*"

# ParentalControlsManagerTest
.\gradlew.bat app:testDebugUnitTest --tests "*ParentalControlsManagerTest*"
```

### Run Specific Test Method
```bash
# Single test method
.\gradlew.bat app:testDebugUnitTest --tests "*QuizDaoTest.insertAndRetrieveChapters"
```

### Run Tests with Verbose Output
```bash
.\gradlew.bat app:testDebugUnitTest --info
```

### Run Tests with Debug Output
```bash
.\gradlew.bat app:testDebugUnitTest --debug
```

---

## Coverage Reports

### Generate Coverage Report
```bash
.\gradlew.bat app:koverHtmlReport
```

### View Coverage Report
```bash
# After running koverHtmlReport, open:
app/build/reports/kover/html/index.html
```

### Generate Coverage Report with Specific Format
```bash
# XML format (for CI/CD)
.\gradlew.bat app:koverXmlReport

# Verify format
.\gradlew.bat app:koverVerify
```

---

## Android Instrumented Tests

### Run Instrumented Tests (on device/emulator)
```bash
.\gradlew.bat app:connectedAndroidTest
```

### Run Specific Instrumented Test
```bash
.\gradlew.bat app:connectedAndroidTest --tests "*HomeScreenTest*"
```

---

## Combined Commands

### Full Test Suite (Compile + Unit Tests + Coverage)
```bash
.\gradlew.bat app:compileDebugUnitTestKotlin app:testDebugUnitTest app:koverHtmlReport
```

### Quick Test (No Coverage)
```bash
.\gradlew.bat app:testDebugUnitTest
```

### Full CI/CD Pipeline
```bash
.\gradlew.bat clean app:compileDebugKotlin app:testDebugUnitTest app:koverHtmlReport
```

---

## Troubleshooting

### Clear Build Cache
```bash
.\gradlew.bat clean
```

### Rebuild Everything
```bash
.\gradlew.bat clean build
```

### Check Gradle Version
```bash
.\gradlew.bat --version
```

### Run with No Daemon (Slower but More Reliable)
```bash
.\gradlew.bat app:testDebugUnitTest --no-daemon
```

### Stop Gradle Daemon
```bash
.\gradlew.bat --stop
```

---

## Test Results Location

### Unit Test Results
```
app/build/test-results/debugUnitTest/
```

### Coverage Report
```
app/build/reports/kover/html/
```

### Test Logs
```
app/build/outputs/unit_test_logs/
```

---

## Key Test Files

### Fixed Tests (Just Completed)
- `app/src/test/java/com/nishaantech/mathwiz/data/db/QuizDaoTest.kt` (15+ tests)
- `app/src/test/java/com/nishaantech/mathwiz/util/ParentalControlsManagerTest.kt` (26 tests)

### Core Tests
- `app/src/test/java/com/nishaantech/mathwiz/ui/quiz/QuizViewModelTest.kt` (25+ tests)
- `app/src/test/java/com/nishaantech/mathwiz/ui/PlayerViewModelTest.kt` (25+ tests)
- `app/src/test/java/com/nishaantech/mathwiz/integration/QuizFlowIntegrationTest.kt` (15+ tests)

### Manager Tests
- `app/src/test/java/com/nishaantech/mathwiz/data/AdaptiveDifficultyManagerTest.kt` (12+ tests)
- `app/src/test/java/com/nishaantech/mathwiz/data/DailyChallengeManagerTest.kt` (10+ tests)

---

## Expected Results

### Successful Compilation
```
> Task :app:compileDebugUnitTestKotlin
BUILD SUCCESSFUL in Xs
```

### Successful Tests
```
> Task :app:testDebugUnitTest
150+ tests passed
BUILD SUCCESSFUL in Xs
```

### Coverage Report
```
> Task :app:koverHtmlReport
Coverage report generated at: app/build/reports/kover/html/index.html
BUILD SUCCESSFUL in Xs
```

---

## Performance Tips

1. **Use `--no-daemon` for CI/CD** (more reliable)
2. **Use daemon for local development** (faster)
3. **Run specific tests first** (faster feedback)
4. **Generate coverage only when needed** (slower)
5. **Clear cache if tests fail mysteriously** (`.\gradlew.bat clean`)

---

## Common Issues & Solutions

### Issue: "Gradle build failed"
**Solution**: Run `.\gradlew.bat clean` and try again

### Issue: "Tests timeout"
**Solution**: Increase timeout in build.gradle.kts or run with `--no-daemon`

### Issue: "Coverage report not generated"
**Solution**: Ensure tests pass first, then run `.\gradlew.bat app:koverHtmlReport`

### Issue: "Cannot find test class"
**Solution**: Verify file path and package name match

### Issue: "Import errors in tests"
**Solution**: Run `.\gradlew.bat clean` and rebuild

---

## Next Steps

1. **Run compilation**:
   ```bash
   .\gradlew.bat app:compileDebugUnitTestKotlin
   ```

2. **Run tests**:
   ```bash
   .\gradlew.bat app:testDebugUnitTest
   ```

3. **Generate coverage**:
   ```bash
   .\gradlew.bat app:koverHtmlReport
   ```

4. **View results**:
   - Open `app/build/reports/kover/html/index.html` in browser
   - Check coverage percentage
   - Identify gaps for additional tests

---

**Last Updated**: May 10, 2026
**Status**: Ready to Use
