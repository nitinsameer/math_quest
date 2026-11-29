# MathWiz Developer Quick Reference

## Quick Start

### Logging
```kotlin
// Import
import com.nishaantech.mathwiz.util.Logger

// Log messages
Logger.debug("Tag", "Debug message")
Logger.info("Tag", "Info message")
Logger.warning("Tag", "Warning message")
Logger.error("Tag", "Error message")
Logger.critical("Tag", "Critical message")

// Track user actions
Logger.trackAction("ButtonClicked", mapOf("button" to "submit"))
Logger.trackScreenView("HomeScreen")
Logger.trackQuizStart("math", 0, false)
Logger.trackQuizCompletion("math", 85, 17, 20)
Logger.trackError("NetworkError", "Failed to load data", exception)

// Performance tracking
val startTime = Logger.startTimer("MyOperation")
// ... do work ...
Logger.endTimer("MyOperation", startTime)
Logger.logMetric("QueryTime", 245, "ms")
```

### Performance Monitoring
```kotlin
// Import
import com.nishaantech.mathwiz.util.PerformanceMonitor

// Get instance from MathWizApp
val app = context.applicationContext as MathWizApp
val monitor = app.getPerformanceMonitor()

// Track operations
val startTime = monitor.startOperation("DatabaseQuery")
// ... do work ...
monitor.endOperation("DatabaseQuery", startTime)

// Get metrics
val metrics = monitor.getMemoryUsage()
val stats = monitor.getOperationStats()
val report = monitor.generateReport()

// Log report
monitor.logReport()
```

### Accessibility
```kotlin
// Import
import com.nishaantech.mathwiz.util.AccessibilityHelper
import com.nishaantech.mathwiz.util.AccessibilityHelper.accessibleButton
import com.nishaantech.mathwiz.util.AccessibilityHelper.accessibleDescription
import com.nishaantech.mathwiz.util.AccessibilityHelper.accessibleProgress
import com.nishaantech.mathwiz.util.AccessibilityHelper.accessibleError

// Add accessibility to composables
Box(
    modifier = Modifier
        .accessibleButton("Submit Answer")
)

Text(
    text = "Question",
    modifier = Modifier.accessibleDescription("Math question")
)

Box(
    modifier = Modifier
        .accessibleProgress(5, 10, "Quiz progress")
)

Box(
    modifier = Modifier
        .accessibleError("Rate limit exceeded")
)

// Check accessibility status
val isScreenReaderEnabled = AccessibilityHelper.isScreenReaderEnabled(context)
val audit = AccessibilityHelper.generateAccessibilityAudit(context)
AccessibilityHelper.logAccessibilityAudit(context)
```

### Error Recovery
```kotlin
// Import
import com.nishaantech.mathwiz.util.ErrorRecovery
import com.nishaantech.mathwiz.util.retryWithBackoff

// Use retry with backoff
val result = retryWithBackoff(
    config = ErrorRecovery.Presets.QUICK
) {
    // Operation that might fail
    performRiskyOperation()
}

when (result) {
    is ErrorRecovery.RetryResult.Success -> {
        val value = result.value
        // Handle success
    }
    is ErrorRecovery.RetryResult.Failure -> {
        val exception = result.exception
        val attempts = result.attempts
        // Handle failure after retries
    }
}

// Retry presets
ErrorRecovery.Presets.QUICK        // 2 attempts, 50-500ms
ErrorRecovery.Presets.STANDARD     // 3 attempts, 100-5000ms
ErrorRecovery.Presets.AGGRESSIVE   // 5 attempts, 50-10000ms
ErrorRecovery.Presets.PATIENT      // 10 attempts, 500-30000ms
```

### Rate Limiting
```kotlin
// Import
import com.nishaantech.mathwiz.util.RateLimiter

// Create rate limiter
val limiter = RateLimiter(maxRequests = 5, windowMs = 5000L)

// Check if request allowed
if (limiter.allowRequest()) {
    // Process request
} else {
    val waitTime = limiter.getWaitTimeMs()
    // Show user: "Please wait ${waitTime}ms"
}

// Get request count
val count = limiter.getRequestCount()

// Reset
limiter.reset()
```

---

## Common Patterns

### Screen Navigation with Logging
```kotlin
@Composable
fun MyScreen() {
    LaunchedEffect(Unit) {
        Logger.trackScreenView("MyScreen")
    }
    
    // Screen content
}
```

### ViewModel Data Loading with Logging
```kotlin
private fun loadData() {
    viewModelScope.launch {
        val startTime = Logger.startTimer("ViewModel.loadData")
        
        try {
            _data.value = repository.getData()
            Logger.info("ViewModel", "✅ Data loaded")
            Logger.endTimer("ViewModel.loadData", startTime)
        } catch (e: Exception) {
            Logger.trackError("ViewModel", "Failed to load data", e)
        }
    }
}
```

### Quiz Completion Logging
```kotlin
fun completeQuiz(score: Int, correct: Int, total: Int) {
    Logger.trackQuizCompletion(chapterId, score, correct, total)
    Logger.info("QuizViewModel", "✅ Quiz completed: $score%")
}
```

### Accessible Button
```kotlin
@Composable
fun AccessibleButton(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true
) {
    Box(
        modifier = Modifier
            .clickable(enabled = enabled, onClick = onClick)
            .accessibleButton(text)
    ) {
        Text(text)
    }
}
```

### Performance Monitoring
```kotlin
fun expensiveOperation() {
    val startTime = Logger.startTimer("ExpensiveOp")
    
    // Do work
    val result = computeResult()
    
    Logger.endTimer("ExpensiveOp", startTime)
    return result
}
```

---

## File Locations

### Utilities
- Logger: `app/src/main/java/com/nishaantech/mathwiz/util/Logger.kt`
- PerformanceMonitor: `app/src/main/java/com/nishaantech/mathwiz/util/PerformanceMonitor.kt`
- AccessibilityHelper: `app/src/main/java/com/nishaantech/mathwiz/util/AccessibilityHelper.kt`
- ErrorRecovery: `app/src/main/java/com/nishaantech/mathwiz/util/ErrorRecovery.kt`
- RateLimiter: `app/src/main/java/com/nishaantech/mathwiz/util/RateLimiter.kt`

### Database
- Migrations: `app/src/main/java/com/nishaantech/mathwiz/data/db/DatabaseMigrations.kt`
- Database: `app/src/main/java/com/nishaantech/mathwiz/data/db/QuizDatabase.kt`

### Screens with Logging
- QuizScreen: `app/src/main/java/com/nishaantech/mathwiz/ui/quiz/QuizScreen.kt`
- HomeScreen: `app/src/main/java/com/nishaantech/mathwiz/ui/home/HomeScreen.kt`
- OnboardingScreen: `app/src/main/java/com/nishaantech/mathwiz/ui/onboarding/OnboardingScreen.kt`

### ViewModels with Logging
- HomeViewModel: `app/src/main/java/com/nishaantech/mathwiz/ui/home/HomeViewModel.kt`
- QuizViewModel: `app/src/main/java/com/nishaantech/mathwiz/ui/quiz/QuizViewModel.kt`
- ChapterDetailViewModel: `app/src/main/java/com/nishaantech/mathwiz/ui/chapterdetail/ChapterDetailViewModel.kt`
- ProgressViewModel: `app/src/main/java/com/nishaantech/mathwiz/ui/progress/ProgressViewModel.kt`

---

## Debugging Tips

### View Logs
```bash
# All MathWiz logs
adb logcat | grep "MathWiz"

# Specific tag
adb logcat | grep "QuizViewModel"

# Performance logs
adb logcat | grep "Performance"

# Error logs
adb logcat | grep "ERROR"
```

### Performance Profiling
```kotlin
// Get performance report
val monitor = app.getPerformanceMonitor()
val report = monitor.generateReport()
Logger.info("Performance", report)
```

### Accessibility Audit
```kotlin
// Run accessibility audit
AccessibilityHelper.logAccessibilityAudit(context)

// Check if screen reader enabled
val enabled = AccessibilityHelper.isScreenReaderEnabled(context)
```

### Check Contrast
```kotlin
// Verify color contrast
val compliant = AccessibilityHelper.isContrastCompliant(
    foreground = Color.BLACK.toArgb(),
    background = Color.WHITE.toArgb(),
    isLargeText = false
)
```

---

## Best Practices

### Logging
- ✅ Use appropriate log levels (DEBUG, INFO, WARNING, ERROR, CRITICAL)
- ✅ Include context in log messages
- ✅ Use tags for filtering
- ✅ Log errors with exceptions
- ✅ Track user actions for analytics
- ❌ Don't log sensitive data (passwords, tokens)
- ❌ Don't log in production release builds

### Performance Monitoring
- ✅ Monitor database operations
- ✅ Monitor UI rendering
- ✅ Monitor network operations
- ✅ Set performance thresholds
- ✅ Alert on slow operations
- ❌ Don't monitor every operation (overhead)
- ❌ Don't ignore performance warnings

### Accessibility
- ✅ Add semantic descriptions to all interactive elements
- ✅ Use 48dp minimum touch targets
- ✅ Ensure 4.5:1 color contrast
- ✅ Support keyboard navigation
- ✅ Test with screen readers
- ❌ Don't rely on color alone
- ❌ Don't use tiny touch targets
- ❌ Don't ignore accessibility warnings

### Error Recovery
- ✅ Use appropriate retry presets
- ✅ Provide user feedback
- ✅ Log errors with context
- ✅ Use circuit breaker for cascading failures
- ❌ Don't retry indefinitely
- ❌ Don't ignore errors silently
- ❌ Don't retry on user errors

---

## Common Issues & Solutions

### Issue: Logs not appearing
**Solution**: Check log level and tag filtering
```bash
adb logcat | grep "MathWiz"
```

### Issue: Performance monitor not initialized
**Solution**: Ensure MathWizApp.onCreate() is called
```kotlin
val app = context.applicationContext as MathWizApp
val monitor = app.getPerformanceMonitor()
```

### Issue: Accessibility not working
**Solution**: Verify semantic modifiers are applied
```kotlin
.accessibleButton("Label")
.accessibleDescription("Description")
```

### Issue: Rate limiting too strict
**Solution**: Adjust rate limiter parameters
```kotlin
val limiter = RateLimiter(maxRequests = 10, windowMs = 5000L)
```

### Issue: Retry not working
**Solution**: Use correct retry preset
```kotlin
val result = retryWithBackoff(
    config = ErrorRecovery.Presets.STANDARD
) { /* operation */ }
```

---

## Testing Checklist

### Before Committing
- [ ] Logs are appropriate and informative
- [ ] Performance metrics are tracked
- [ ] Accessibility modifiers are applied
- [ ] Error handling is in place
- [ ] Rate limiting is configured
- [ ] No compilation errors
- [ ] 0 diagnostics

### Before Release
- [ ] Accessibility tested with TalkBack
- [ ] Keyboard navigation tested
- [ ] Color contrast verified
- [ ] Performance profiled
- [ ] Logs reviewed for sensitive data
- [ ] Error recovery tested
- [ ] Rate limiting tested

---

## Resources

### Documentation
- Logger: See `Logger.kt` for all available methods
- PerformanceMonitor: See `PerformanceMonitor.kt` for all metrics
- AccessibilityHelper: See `AccessibilityHelper.kt` for all modifiers
- ErrorRecovery: See `ErrorRecovery.kt` for retry strategies

### Testing Guides
- Accessibility: See `ACCESSIBILITY_TESTING_GUIDE.md`
- Performance: See `WEEK2_SUMMARY.md`
- Logging: See `WEEK2_PHASE2_COMPLETION.md`

### External Resources
- WCAG 2.1: https://www.w3.org/WAI/WCAG21/quickref/
- Android Accessibility: https://developer.android.com/guide/topics/ui/accessibility
- Jetpack Compose: https://developer.android.com/jetpack/compose/accessibility

---

## Version History

| Version | Date | Changes |
|---------|------|---------|
| 1.0 | May 3, 2026 | Initial release with logging, performance monitoring, accessibility, and error recovery |

---

**Last Updated**: May 3, 2026
**Maintained By**: MathWiz Development Team
