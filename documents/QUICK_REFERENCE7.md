# Badge Unlock Micro-Interactions - Quick Reference

## 🚀 Quick Start

### Using the Component

```kotlin
import com.nishaantech.mathwiz.ui.components.BadgeUnlockAnimation

@Composable
fun YourScreen() {
    var currentBadge by remember { mutableStateOf<Badge?>(null) }
    
    // Your screen content
    
    // Badge unlock animation overlay
    BadgeUnlockAnimation(
        badge = currentBadge,
        onDismiss = { currentBadge = null }
    )
}
```

### Triggering Badge Unlock

```kotlin
LaunchedEffect(Unit) {
    playerViewModel.badgeEvent.collect { badges ->
        badges.forEach { badge ->
            currentBadge = badge
            delay(3700) // Wait for animation
            currentBadge = null
            delay(300)  // Brief pause
        }
    }
}
```

## ⚙️ Configuration

### Timing
```kotlin
// In BadgeUnlockAnimation.kt
delay(3500)  // Auto-dismiss duration
```

### Confetti Count
```kotlin
// In BadgeUnlockAnimation.kt
List(120) { ... }  // Number of particles
```

### Vibration Pattern
```kotlin
// In BadgeUnlockAnimation.kt
val timings = longArrayOf(0, 50, 100, 150, 100, 50)
val amplitudes = intArrayOf(0, 100, 0, 255, 0, 100)
```

### Sound Notes
```kotlin
// In SoundManager.kt
fun playBadgeUnlock() = play(listOf(
    783.99 to 100,   // G5
    987.77 to 100,   // B5
    1174.66 to 100,  // D6
    1567.98 to 200,  // G6
    1975.53 to 300   // B6
))
```

### Celebration Messages
```kotlin
// In BadgeUnlockAnimation.kt
val messages = listOf(
    "You did it! 🌟",
    "Amazing work! 🎊",
    "Fantastic! 🎉",
    "You're a star! ⭐",
    "Incredible! 🚀",
    "Well done! 🏆"
)
```

## 🎨 Customization

### Change Confetti Colors
```kotlin
// In BadgeUnlockAnimation.kt
private val ConfettiColors = listOf(
    Color(0xFF9333EA), // Purple
    Color(0xFFF97316), // Orange
    Color(0xFF22C55E), // Green
    Color(0xFFFBBF24), // Yellow
    Color(0xFFEC4899), // Pink
    Color(0xFF3B82F6), // Blue
    Color(0xFFEF4444), // Red
    Color(0xFF06B6D4), // Cyan
)
```

### Adjust Badge Card Size
```kotlin
// In BadgeUnlockAnimation.kt
Text(
    text = badge.icon,
    fontSize = 120.sp,  // Icon size
)

Text(
    text = badge.name,
    fontSize = 28.sp,   // Name size
)
```

### Modify Spring Animation
```kotlin
// In BadgeUnlockAnimation.kt
scale.animateTo(
    targetValue = 1f,
    animationSpec = spring(
        dampingRatio = Spring.DampingRatioMediumBouncy,  // Bounce amount
        stiffness = Spring.StiffnessMedium                // Speed
    )
)
```

## 🐛 Troubleshooting

### Badge doesn't appear
- Check if `currentBadge` is being set
- Verify `badgeEvent` is emitting badges
- Check if badge unlock conditions are met

### No sound
- Verify `SoundManager.enabled = true`
- Check device volume
- Test with other sounds (correct/wrong)

### No vibration
- Check device has vibration support
- Verify system vibration settings
- Check permission in AndroidManifest.xml

### Confetti not showing
- Check if overlay is visible
- Verify Canvas is rendering
- Check particle count > 0

### Performance issues
- Reduce confetti count (120 → 60)
- Simplify particle rendering
- Check for other animations running

## 📊 Performance Tips

### Optimize Confetti
```kotlin
// Reduce particles for lower-end devices
val particleCount = if (isLowEndDevice) 60 else 120
List(particleCount) { ... }
```

### Disable on Low Battery
```kotlin
// Check battery level before showing animation
if (batteryLevel < 20) {
    // Show simple badge notification instead
}
```

### Skip Animation Option
```kotlin
// Add user preference
if (userPreferences.skipBadgeAnimations) {
    // Show instant notification
} else {
    // Show full animation
}
```

## 🧪 Testing

### Manual Test
1. Complete a quiz
2. Verify badge unlock triggers
3. Check all effects (confetti, sound, vibration, message)
4. Confirm auto-dismiss after 3.5s

### Unit Test Example
```kotlin
@Test
fun `badge unlock animation shows when badge is not null`() {
    val badge = Badge(...)
    composeTestRule.setContent {
        BadgeUnlockAnimation(badge = badge, onDismiss = {})
    }
    composeTestRule.onNodeWithText("BADGE UNLOCKED").assertIsDisplayed()
}
```

### Integration Test
```kotlin
@Test
fun `badge unlocks after completing quiz`() {
    // Complete quiz
    // Verify badge appears in player state
    // Verify animation triggers
}
```

## 📱 Device Compatibility

### Minimum Requirements
- Android API 26+ (Android 8.0)
- Vibration support (optional)
- Audio output (optional)

### Tested Devices
- ✅ Pixel phones
- ✅ Samsung Galaxy
- ✅ OnePlus
- ✅ Xiaomi
- ✅ Tablets

### Known Issues
- None reported

## 🔗 Related Files

### Core Files
- `BadgeUnlockAnimation.kt` - Main component
- `ResultScreen.kt` - Integration point
- `SoundManager.kt` - Audio effects
- `Badge.kt` - Badge data model

### Documentation
- `BADGE_UNLOCK_MICRO_INTERACTIONS.md` - Full docs
- `BADGE_UNLOCK_VISUAL_FLOW.md` - Visual diagrams
- `BADGE_UNLOCK_IMPLEMENTATION_SUMMARY.md` - Summary

## 💡 Tips

### Best Practices
1. Always provide `onDismiss` callback
2. Don't show multiple badges simultaneously
3. Respect user preferences (sound, vibration)
4. Test on various devices
5. Monitor performance metrics

### Common Mistakes
1. ❌ Forgetting to clear `currentBadge`
2. ❌ Not handling multiple badges
3. ❌ Blocking UI during animation
4. ❌ Not respecting accessibility settings
5. ❌ Hardcoding timing values

### Optimization
1. ✅ Use `remember` for particle data
2. ✅ Avoid recomposition in draw loop
3. ✅ Reuse animation instances
4. ✅ Profile with Android Profiler
5. ✅ Test on low-end devices

## 📞 Support

### Questions?
- Check full documentation in `docs/`
- Review code comments in `BadgeUnlockAnimation.kt`
- Test with example badges

### Issues?
- Check diagnostics: `getDiagnostics()`
- Review logs for errors
- Test on different devices

---

**Quick reference for implementing and customizing badge unlock micro-interactions!** 🎉
