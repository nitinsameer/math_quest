# 🔧 DETAILED CODE FIXES
## BrightMinds - Production Readiness

---

## FIX #1: Remove runBlocking() from QuizViewModel

### File: `app/src/main/java/com/nishaantech/mathwiz/ui/quiz/QuizViewModel.kt`

### BEFORE (BROKEN)
```kotlin
class QuizViewModel(
    val chapterId: String,
    val setIndex: Int,
    private val timedModeEnabled: Boolean = false,
    private val quizRepository: QuizRepository
) : ViewModel() {

    // ❌ BLOCKS MAIN THREAD - WILL CAUSE ANR
    private val questions: List<QuizQuestion> by lazy {
        try {
            val raw = runBlocking {  // ← BLOCKS MAIN THREAD!
                quizRepository.getAllChapters()
                    .find { it.id == chapterId }
                    ?.sets?.getOrNull(setIndex)
                    ?.questions
                    ?: emptyList()
            }
            raw.map { q -> q.copy(options = q.options.shuffled()) }
        } catch (e: Exception) {
            Logger.error("QuizViewModel", "Error loading questions", e)
            emptyList()
        }
    }

    private val _state = MutableStateFlow(stateAt(0, 0))
    val state: StateFlow<QuizUiState> = _state.asStateFlow()

    init {
        // Log quiz started
        viewModelScope.launch {
            val chapter = quizRepository.getAllChapters().find { it.id == chapterId }
            val difficulty = if (timedModeEnabled) "timed" else "normal"
            FirebaseAnalyticsManager.logQuizStarted(chapterId, chapter?.name ?: chapterId, difficulty)
        }
        
        if (timedModeEnabled) startTimer()
    }
}
```

### AFTER (FIXED)
```kotlin
class QuizViewModel(
    val chapterId: String,
    val setIndex: Int,
    private val timedModeEnabled: Boolean = false,
    private val quizRepository: QuizRepository
) : ViewModel() {

    // ✅ ASYNC LOADING - NON-BLOCKING
    private val _questions = MutableStateFlow<List<QuizQuestion>>(emptyList())
    val questions: StateFlow<List<QuizQuestion>> = _questions.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _state = MutableStateFlow(stateAt(0, 0))
    val state: StateFlow<QuizUiState> = _state.asStateFlow()

    init {
        // Load questions asynchronously
        viewModelScope.launch {
            try {
                _isLoading.value = true
                
                val raw = quizRepository.getAllChapters()
                    .find { it.id == chapterId }
                    ?.sets?.getOrNull(setIndex)
                    ?.questions
                    ?: emptyList()
                
                _questions.value = raw.map { q -> 
                    q.copy(options = q.options.shuffled()) 
                }
                
                // Log quiz started
                val chapter = quizRepository.getAllChapters().find { it.id == chapterId }
                val difficulty = if (timedModeEnabled) "timed" else "normal"
                FirebaseAnalyticsManager.logQuizStarted(chapterId, chapter?.name ?: chapterId, difficulty)
                
            } catch (e: Exception) {
                Logger.error("QuizViewModel", "Error loading questions", e)
                _questions.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
        
        if (timedModeEnabled) startTimer()
    }
}
```

### UI Changes Required

In `QuizScreen.kt`:
```kotlin
@Composable
fun QuizScreen(
    chapterId: String,
    setIndex: Int,
    timedModeEnabled: Boolean = false,
    onFinish: (score: Int, correct: Int, total: Int, timedBonusXp: Int, timedModeActive: Boolean) -> Unit,
    onBack: () -> Unit,
    quizRepository: QuizRepository,
    viewModel: QuizViewModel = viewModel(
        key = "$chapterId-$setIndex",
        factory = QuizViewModel.factory(chapterId, setIndex, timedModeEnabled, quizRepository)
    ),
) {
    val theme = LocalAppTheme.current
    val playerVm = LocalPlayerViewModel.current
    val state by viewModel.state.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()  // ← NEW
    val questions by viewModel.questions.collectAsState()  // ← NEW
    var showQuitDialog by remember { mutableStateOf(false) }

    // Show loading indicator while questions load
    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator(
                    color = theme.colors.accentPrimary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Loading quiz...",
                    style = KidsTextStyles.bodyPrimary.copy(
                        color = theme.colors.textPrimary
                    )
                )
            }
        }
    } else if (questions.isEmpty()) {
        // Error state
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Failed to load quiz",
                style = KidsTextStyles.bodyPrimary.copy(
                    color = SemanticColors.ERROR
                )
            )
        }
    } else {
        // Quiz content
        QuizContent(
            state = state,
            questions = questions,
            onBack = onBack,
            onFinish = onFinish,
            // ... other parameters
        )
    }
}
```

---

## FIX #2: Remove runBlocking() from MainActivity

### File: `app/src/main/java/com/nishaantech/mathwiz/MainActivity.kt`

### BEFORE (BROKEN)
```kotlin
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var playerRepository: PlayerRepository
    
    @Inject
    lateinit var quizRepository: QuizRepository

    private val playerViewModel: PlayerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // ❌ BLOCKS MAIN THREAD
        try {
            runBlocking {
                try {
                    quizRepository.getAllChapters()
                }
            }
        }

        // ❌ BLOCKS MAIN THREAD
        val initialState = runBlocking { playerRepository.playerStateFlow.first() }

        // ❌ BLOCKS MAIN THREAD
        val hasValidConsent = runBlocking {
            playerRepository.consentGivenFlow.first()
        }

        val startDestination = when {
            !hasValidConsent -> Screen.ParentalConsent.route
            initialState.playerName.isNotBlank() -> Screen.Home.route
            else -> Screen.Onboarding.route
        }

        setContent {
            val themeViewModel = remember { ThemeViewModel(applicationContext) }
            val currentTheme by themeViewModel.activeTheme.collectAsState()

            MathWizThemeProvider(theme = currentTheme) {
                MathWizNavGraph(
                    startDestination = startDestination,
                    playerViewModel = playerViewModel,
                    themeViewModel = themeViewModel,
                    quizRepository = quizRepository,
                )
            }
        }
    }
}
```

### AFTER (FIXED)
```kotlin
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var playerRepository: PlayerRepository
    
    @Inject
    lateinit var quizRepository: QuizRepository

    private val playerViewModel: PlayerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // ✅ ASYNC LOADING WITH SPLASH SCREEN
        setContent {
            var startDestination by remember { mutableStateOf<String?>(null) }
            var isLoading by remember { mutableStateOf(true) }

            // Load initial state asynchronously
            LaunchedEffect(Unit) {
                try {
                    // Load player state
                    val initialState = playerRepository.playerStateFlow.first()
                    
                    // Load consent status
                    val hasValidConsent = playerRepository.consentGivenFlow.first()
                    
                    // Seed database in background (non-blocking)
                    try {
                        quizRepository.getAllChapters()
                        Logger.info("MainActivity", "✅ Database seeded successfully")
                    } catch (e: Exception) {
                        Logger.trackError("MainActivity", "Failed to seed database: ${e.message}", e)
                        // Continue anyway - HomeViewModel will retry
                    }
                    
                    // Determine start destination
                    startDestination = when {
                        !hasValidConsent -> Screen.ParentalConsent.route
                        initialState.playerName.isNotBlank() -> Screen.Home.route
                        else -> Screen.Onboarding.route
                    }
                } catch (e: Exception) {
                    Logger.trackError("MainActivity", "Error loading initial state: ${e.message}", e)
                    // Default to onboarding on error
                    startDestination = Screen.Onboarding.route
                } finally {
                    isLoading = false
                }
            }

            if (isLoading || startDestination == null) {
                // Show splash screen
                SplashScreen()
            } else {
                val themeViewModel = remember { ThemeViewModel(applicationContext) }
                val currentTheme by themeViewModel.activeTheme.collectAsState()

                MathWizThemeProvider(theme = currentTheme) {
                    MathWizNavGraph(
                        startDestination = startDestination!!,
                        playerViewModel = playerViewModel,
                        themeViewModel = themeViewModel,
                        quizRepository = quizRepository,
                    )
                }
            }
        }
    }
}
```

### Create Splash Screen Component

Create new file: `app/src/main/java/com/nishaantech/mathwiz/ui/SplashScreen.kt`

```kotlin
package com.nishaantech.mathwiz.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily

@Composable
fun SplashScreen() {
    val scale = remember { Animatable(0.8f) }
    
    LaunchedEffect(Unit) {
        scale.animateTo(1f, animationSpec = tween(500))
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Color(0xFF1a1a2e)  // Dark blue background
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.scale(scale.value)
        ) {
            // Logo (using emoji for simplicity)
            Text(
                "🧠",
                fontSize = 80.sp,
                modifier = Modifier.size(120.dp)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // App name
            Text(
                "BrightMinds",
                style = TextStyle(
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontFamily = FredokaOneFontFamily
                )
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Loading indicator
            CircularProgressIndicator(
                color = Color(0xFFFF6B9D),
                modifier = Modifier.size(48.dp)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                "Loading...",
                style = TextStyle(
                    fontSize = 16.sp,
                    color = Color.White
                )
            )
        }
    }
}
```

---

## FIX #3: Verify Database Query Optimization

### File: `app/src/main/java/com/nishaantech/mathwiz/data/QuizRepository.kt`

### Action: Search for all usages of `getAllChapters()`

```kotlin
// ❌ OLD: N+1 queries
val chapters = quizRepository.getAllChapters()

// ✅ NEW: Single query with JOINs
val chaptersWithSets = quizRepository.getChaptersWithSetsAndQuestions()
```

### Verify in QuizRepository
```kotlin
// Make sure this method is used:
suspend fun getAllChaptersOptimized(): List<ChapterWithSets> {
    return quizDao.getChaptersWithSetsAndQuestions()
}
```

---

## FIX #4: Add Loading State to QuizViewModel

### Update QuizViewModel to expose loading state

```kotlin
// Add to QuizViewModel
private val _isLoadingQuestions = MutableStateFlow(false)
val isLoadingQuestions: StateFlow<Boolean> = _isLoadingQuestions.asStateFlow()

// Update state calculation
private fun stateAt(index: Int, correct: Int): QuizUiState {
    if (questions.isEmpty()) {
        return QuizUiState(
            currentIndex = index,
            totalQuestions = 10,
            questionText = "Loading...",
            options = emptyList(),
            correctAnswer = "",
            selectedAnswer = null,
            isAnswered = false,
            correctCount = correct,
            isComplete = false,
        )
    }
    
    // ... rest of state calculation
}
```

---

## TESTING CHECKLIST

### After Implementing Fixes

- [ ] **Performance Test**
  - App startup time < 2 seconds
  - Quiz loading time < 1 second
  - No ANR in logcat

- [ ] **Device Testing**
  - Pixel 3 (mid-range)
  - Pixel 6 (high-end)
  - Low-end device (2GB RAM)
  - Tablet (if applicable)

- [ ] **Functionality Test**
  - Quiz loads correctly
  - Loading indicator shows
  - Quiz plays smoothly
  - Results save correctly

- [ ] **Edge Cases**
  - Device rotation during loading
  - App backgrounding during loading
  - Network interruption (offline)
  - Low memory conditions

---

## VERIFICATION COMMANDS

### Check for remaining runBlocking() calls
```bash
grep -r "runBlocking" app/src/main/java/com/nishaantech/mathwiz/
```

Should return: **0 results** (except in tests)

### Check for main thread blocking
```bash
grep -r "Thread.sleep" app/src/main/java/com/nishaantech/mathwiz/
```

Should return: **0 results**

### Check for synchronous database calls
```bash
grep -r "runBlocking.*getAllChapters" app/src/main/java/com/nishaantech/mathwiz/
```

Should return: **0 results**

---

## ROLLBACK PLAN

If issues occur after implementing fixes:

1. **Revert to previous version**
   ```bash
   git revert <commit-hash>
   ```

2. **Identify root cause**
   - Check logcat for errors
   - Check crash reports
   - Check performance metrics

3. **Fix and retry**
   - Address specific issue
   - Test thoroughly
   - Deploy again

---

## SUCCESS CRITERIA

✅ **Fixes are successful when:**
1. No `runBlocking()` calls in main thread
2. App startup < 2 seconds
3. Quiz loading < 1 second
4. No ANR crashes
5. All tests passing
6. Smooth animations
7. Responsive UI

---

**Implementation Guide**: May 10, 2026  
**Status**: Ready for Development  
**Estimated Time**: 5-7 hours for all fixes

