# Rewards System - UI Placement Guide

## Current App Navigation Structure

```
HomeScreen (Main Hub)
├── Play Button → WorldScreen
├── Top Bar: [Level Badge] [Streak Chip] [Coins] [Settings]
│
├── Hero Section (Mascot, Title, Greeting)
│
├── Play Button (Pulsing)
│
└── Bottom Stats Section (Currently showing 3 stat cards)
    ├── ⭐ Stars
    ├── 🪙 Coins
    └── 🌍 Worlds

WorldScreen
├── Back Button
├── World Cards (list of worlds)
└── Coin Display

LevelScreen
├── Back Button
├── Level Nodes (zigzag path)
└── Level Selection

ResultScreen
└── Reward Summary (after level completion)
```

---

## Proposed Changes: Rewards & Settings in Bottom Section

### 1. **Remove Coins from Top Bar**

**Current HomeScreen Top Bar:**
```
┌─────────────────────────────────────────────────────┐
│  [Level Badge]    [Streak Chip]    [Coins] [⚙️]    │
│     🏅 Lvl 5        🔥 3 days       🪙 150  Settings│
└─────────────────────────────────────────────────────┘
```

**New HomeScreen Top Bar (Simplified):**
```
┌─────────────────────────────────────────────────────┐
│  [Level Badge]    [Streak Chip]              [⚙️]   │
│     🏅 Lvl 5        🔥 3 days              Settings  │
└─────────────────────────────────────────────────────┘
```

**Changes:**
- ✅ Remove 🪙 Coins chip from top bar
- ✅ Keep Level Badge, Streak Chip, Settings button
- ✅ Coins already shown in bottom stat cards (no duplication)

---

### 2. **Rewards & Settings in Bottom Section (Replacing Word Card)**

**Current HomeScreen Bottom Section:**
```
┌─────────────────────────────────────────────────────┐
│                                                     │
│  ⭐ Stars    🪙 Coins    🌍 Worlds                 │
│  ████████░░  ████████░░  ████████░░                │
│   150        500         5/22                       │
│                                                     │
└─────────────────────────────────────────────────────┘
```

**New HomeScreen Bottom Section (with Rewards & Settings):**
```
┌─────────────────────────────────────────────────────┐
│                                                     │
│  ⭐ Stars    🪙 Coins    🌍 Worlds                 │
│  ████████░░  ████████░░  ████████░░                │
│   150        500         5/22                       │
│                                                     │
├─────────────────────────────────────────────────────┤
│                                                     │
│  [🏆 Rewards]  [⚙️ Settings]                       │
│   9/28 earned   Sound, Haptics, About              │
│                                                     │
└─────────────────────────────────────────────────────┘
```

**New Layout Details:**
- **Row 1:** Existing stat cards (Stars, Coins, Worlds)
- **Row 2:** Two new buttons side-by-side
  - **Left Button:** 🏆 Rewards (shows "9/28 earned")
  - **Right Button:** ⚙️ Settings (shows "Sound, Haptics, About")
- **Button Size:** Equal width, ~160dp each
- **Spacing:** 10dp gap between buttons
- **Tap Actions:**
  - Rewards → RewardsScreen
  - Settings → SettingsScreen

---

### 3. **Rewards Screen (Full Screen)**

**Navigation Path:**
```
HomeScreen → [Tap 🏆 Rewards Button] → RewardsScreen
```

**RewardsScreen Structure:**
```
┌─────────────────────────────────────────────────────┐
│  [←]  🏆 Rewards                                    │
├─────────────────────────────────────────────────────┤
│                                                     │
│  📊 Progress: 9 / 28 Rewards Earned                │
│  ████████░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░  │
│                                                     │
├─────────────────────────────────────────────────────┤
│  ⭐ LEVEL MILESTONES (6/6 earned)                  │
├─────────────────────────────────────────────────────┤
│  ✅ ⭐ Rising Star          Lvl 5   ✓ Unlocked    │
│  ✅ 📚 Bright Scholar       Lvl 10  ✓ Unlocked    │
│  ✅ 🎓 Word Master          Lvl 15  ✓ Unlocked    │
│  ✅ 🧠 Grammar Guru         Lvl 20  ✓ Unlocked    │
│  ✅ 👑 Language Legend      Lvl 25  ✓ Unlocked    │
│  ⭕ 🏆 English Expert       Lvl 30  ⏳ Lvl 28/30  │
│                                                     │
├─────────────────────────────────────────────────────┤
│  🌍 WORLD MASTERY (3/22 earned)                    │
├─────────────────────────────────────────────────────┤
│  ✅ 🏝️✨ Name Island Master      ✓ Unlocked       │
│  ✅ 👑✨ Royal City Master        ✓ Unlocked       │
│  ✅ ⚡✨ Action Arena Master      ✓ Unlocked       │
│  ⭕ 🎨✨ Color Kingdom Master     ⏳ 4/5 stars    │
│  ⭕ 🧭✨ Position Planet Master   ⏳ 2/5 stars    │
│  ⭕ 🔗✨ Bridge Builder Bay Master ⏳ 0/5 stars    │
│  ... (more worlds)                                 │
│                                                     │
└─────────────────────────────────────────────────────┘
```

**Earned Reward Card:**
```
┌──────────────────────────────────┐
│ ✅ ⭐ Rising Star                │
│                                  │
│ Reached Player Level 5           │
│ Unlocked: Jan 15, 2025           │
│                                  │
│ [Tap to view details]            │
└──────────────────────────────────┘
```

**Locked Reward Card (with Progress):**
```
┌──────────────────────────────────┐
│ ⭕ 🏆 English Expert             │
│                                  │
│ Reach Player Level 30            │
│ Progress: Level 28/30            │
│ ████████████░░░░░░░░░░░░░░░░░░  │
│                                  │
│ [Tap to view details]            │
└──────────────────────────────────┘
```

---

### 4. **Reward Unlock Popup (Celebration)**

**Triggered when reward is unlocked:**
```
┌─────────────────────────────────────┐
│                                     │
│          🎉 REWARD UNLOCKED! 🎉    │
│                                     │
│              ⭐                     │
│                                     │
│          Rising Star                │
│                                     │
│      Reached Player Level 5!        │
│                                     │
│         [Claim] [Share]             │
│                                     │
└─────────────────────────────────────┘
```

---

### 5. **Navigation Flow**

```
HomeScreen (Updated Layout)
    ├─ Top Bar: [Level Badge] [Streak] [Settings]
    ├─ Hero Section: Mascot, Title, Greeting
    ├─ Play Button (Pulsing)
    ├─ Stat Cards: ⭐ Stars | 🪙 Coins | 🌍 Worlds
    └─ Action Buttons: [🏆 Rewards] [⚙️ Settings]
            ↓                    ↓
        RewardsScreen      SettingsScreen
```

**Full Navigation:**
```
HomeScreen
    ├─→ [Play Button] → WorldScreen → LevelScreen → ResultScreen
    │                                                      ↓
    │                                          [Reward Unlocked Popup]
    │                                                      ↓
    │                                          [Back to HomeScreen]
    │
    ├─→ [🏆 Rewards Button] → RewardsScreen
    │                              ↓
    │                         [View Reward Details]
    │                              ↓
    │                         [Back to HomeScreen]
    │
    └─→ [⚙️ Settings Button] → SettingsScreen
                                    ↓
                            [Sound, Haptics, About]
                                    ↓
                            [Back to HomeScreen]
```

---

### 6. **File Structure for New Screens**

```
app/src/main/java/com/nishaantech/englishquest/
├── ui/
│   ├── rewards/                          ← NEW FOLDER
│   │   ├── RewardsScreen.kt              ← NEW
│   │   ├── RewardsViewModel.kt           ← NEW
│   │   ├── RewardDetailScreen.kt         ← NEW (optional)
│   │   └── RewardUnlockPopup.kt          ← NEW
│   │
│   ├── home/
│   │   ├── HomeScreen.kt                 ← MODIFY (add Rewards button)
│   │   └── HomeViewModel.kt              ← MODIFY (if needed)
│   │
│   └── result/
│       ├── ResultScreen.kt               ← MODIFY (show popup on unlock)
│       └── ResultViewModel.kt            ← MODIFY (if needed)
│
├── data/
│   ├── RewardManager.kt                  ← NEW
│   ├── RewardStorage.kt                  ← NEW
│   └── GameRepository.kt                 ← MODIFY (add reward logic)
│
└── model/
    └── Reward.kt                         ← NEW
```

---

## Summary of Changes

| Component | Action | Details |
|-----------|--------|---------|
| **HomeScreen Top Bar** | Modify | Remove 🪙 Coins chip (already shown in stat cards) |
| **HomeScreen Bottom Section** | Modify | Replace "Word Card" with two buttons: [🏆 Rewards] [⚙️ Settings] |
| **RewardsScreen** | Create | New screen showing all rewards with progress |
| **RewardUnlockPopup** | Create | Celebration popup on unlock |
| **SettingsScreen** | Relocate | Move from top bar icon to bottom button |
| **RewardManager** | Create | Logic for checking/unlocking rewards |
| **RewardStorage** | Create | Persistence layer for rewards |
| **GameRepository** | Modify | Integrate reward checks |
| **Navigation** | Modify | Add route to RewardsScreen |

