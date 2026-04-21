# 🚀 Quick Start Guide - AI Features

## ⚡ Get Started in 3 Steps (20 minutes)

### Step 1: Add Practice Mode Button (5 minutes)

Open `ChapterDetailScreen.kt` and add this button after your existing quiz set buttons:

```kotlin
// Add this import at the top
import android.net.Uri

// Add this button in your UI
Spacer(Modifier.height(16.dp))

Button(
    onClick = {
        navController.navigate("practice/${chapterId}/${Uri.encode(chapterName)}")
    },
    modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp),
    colors = ButtonDefaults.buttonColors(
        containerColor = Color(0xFFF59E0B)
    )
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("🤖", fontSize = 20.sp)
        Text(
            "Practice Mode (Unlimited)",
            fontFamily = NunitoFontFamily,
            fontWeight = FontWeight.Bold
        )
    }
}
```

### Step 2: Add Navigation Route (10 minutes)

#### 2a. Update `Screen.kt`

Add this to your `Screen` sealed class:

```kotlin
object Practice : Screen("practice/{chapterId}/{chapterName}") {
    fun createRoute(chapterId: String, chapterName: String) = 
        "practice/$chapterId/${Uri.encode(chapterName)}"
}
```

#### 2b. Update `NavGraph.kt`

Add this composable to your `NavHost`:

```kotlin
composable(
    route = "practice/{chapterId}/{chapterName}",
    arguments = listOf(
        navArgument("chapterId") { type = NavType.StringType },
        navArgument("chapterName") { type = NavType.StringType }
    )
) { backStackEntry ->
    val chapterId = backStackEntry.arguments?.getString("chapterId") ?: ""
    val chapterName = backStackEntry.arguments?.getString("chapterName") ?: ""
    
    PracticeModeScreen(
        chapterId = chapterId,
        chapterName = chapterName,
        onBack = { navController.popBackStack() }
    )
}
```

### Step 3: Test It! (5 minutes)

1. Run your app
2. Navigate to any chapter (e.g., Addition)
3. Click "🤖 Practice Mode (Unlimited)"
4. Try different difficulty levels
5. Answer some questions
6. See unlimited AI-generated questions!

---

## 🎯 That's It!

You now have **unlimited AI-generated practice questions** in your app!

### What You Just Added:
✅ Infinite practice questions for all 11 chapters
✅ Three difficulty levels (Easy, Medium, Hard)
✅ Instant feedback on answers
✅ Score tracking
✅ Beautiful UI matching your app design
✅ Works completely offline

---

## 💡 Want to Add Hints Too? (Optional - 10 more minutes)

### Add Hint Button to Quiz Screen

Open `QuizScreen.kt` and add this after your answer options:

```kotlin
// Add these imports
import com.nishaantech.mathwiz.ui.quiz.HintButton
import com.nishaantech.mathwiz.ui.quiz.HintDialog

// Add this code after answer options
if (state.isAnswered && state.selectedAnswer != state.correctAnswer) {
    Spacer(Modifier.height(16.dp))
    
    HintButton(
        onClick = { viewModel.showHint() },
        hintLevel = state.currentHintLevel,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    )
}

// Add this at the end of QuizScreen composable
if (state.showHintDialog) {
    val currentQuestion = viewModel.getCurrentQuestion()
    if (currentQuestion != null) {
        HintDialog(
            question = currentQuestion,
            hintLevel = state.currentHintLevel,
            onDismiss = { viewModel.dismissHint() },
            onNextHint = { viewModel.showHint() }
        )
    }
}
```

### Test Hints

1. Run your app
2. Start any quiz
3. Answer a question **incorrectly**
4. See "💡 Get Hint" button appear
5. Click it to see progressive hints!

---

## 🎉 Done!

You now have:
- ✅ Unlimited AI-generated questions
- ✅ Intelligent hint system
- ✅ Complete practice mode
- ✅ Zero API costs
- ✅ Works offline

---

## 📚 Learn More

- **AI_FEATURES_SUMMARY.md** - Overview of all features
- **INTEGRATION_CHECKLIST.md** - Detailed checklist
- **AI_FEATURES_IMPLEMENTATION_GUIDE.md** - Complete guide
- **AI_FEATURES_PROPOSAL.md** - 10 more AI features you can add

---

## 🧪 Test the AI Engine

Want to see how it works? Add this to any Activity or ViewModel:

```kotlin
import com.nishaantech.mathwiz.ai.QuestionGenerator
import com.nishaantech.mathwiz.ai.HintGenerator

fun testAI() {
    // Generate 5 addition questions
    val questions = QuestionGenerator.generateQuestionSet(
        chapterId = "add",
        difficulty = QuestionGenerator.Difficulty.EASY,
        count = 5
    )
    
    questions.forEach { q ->
        println("Q: ${q.question}")
        println("A: ${q.correctAnswer}")
        println("Options: ${q.options}")
        
        // Get hints
        val hints = HintGenerator.generateHints(q)
        hints.forEach { hint ->
            println("Hint ${hint.level}: ${hint.text}")
        }
        println()
    }
}
```

---

## 🎯 Next Steps

### Immediate
- ✅ Test with students
- ✅ Collect feedback
- ✅ Share with team

### This Week
- Add Practice Mode to home screen
- Customize difficulty ranges
- Add more question types

### This Month
- Implement adaptive difficulty
- Add visual aids for geometry
- Track student progress

---

## 💪 You're All Set!

Your MathWiz app now has **AI-powered unlimited practice** and **intelligent hints**!

Students will love the unlimited practice opportunities, and the hints will help them learn without frustration.

**Happy coding! 🚀**

---

## 🆘 Troubleshooting

### Issue: "Cannot resolve symbol QuestionGenerator"
**Solution:** Make sure the file is in the correct package: `com.nishaantech.mathwiz.ai`

### Issue: "Navigation not working"
**Solution:** Check that the route in NavGraph matches exactly: `"practice/{chapterId}/{chapterName}"`

### Issue: "Hints not showing"
**Solution:** Verify QuizViewModel has been updated with the new hint methods

### Issue: "Build error"
**Solution:** Clean and rebuild: `Build > Clean Project` then `Build > Rebuild Project`

---

**Need more help?** Check the detailed guides in the documentation files!
