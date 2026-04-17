# HomeScreen - Complete Layout Sequence (Top to Bottom)

## Full Screen Layout

```
┌─────────────────────────────────────────────────────────┐
│                    STATUS BAR (System)                  │
│              Time | Signal | Battery | etc              │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  TOP BAR (App Navigation)                              │
│  ┌───────────────────────────────────────────────────┐ │
│  │ [🏅 Lvl 5]    [🔥 3 days]         [⚙️ Settings] │ │
│  │ Level Badge    Streak Chip        Settings Button  │
│  └───────────────────────────────────────────────────┘ │
│                                                         │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  HERO SECTION (Mascot & Title)                         │
│  ┌───────────────────────────────────────────────────┐ │
│  │                                                   │ │
│  │              ┌─────────────────┐                 │ │
│  │              │       🦉        │                 │ │
│  │              │   (Mascot)      │                 │ │
│  │              └─────────────────┘                 │ │
│  │                                                   │ │
│  │         English Quest                            │ │
│  │      (App Title - Large)                         │ │
│  │                                                   │ │
│  │      Learn English, Have Fun!                    │ │
│  │      (Tagline)                                   │ │
│  │                                                   │ │
│  │    ┌──────────────────────────────┐             │ │
│  │    │ Hi, Explorer! Ready to play? │             │ │
│  │    │ (Greeting Box)               │             │ │
│  │    └──────────────────────────────┘             │ │
│  │                                                   │ │
│  └───────────────────────────────────────────────────┘ │
│                                                         │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  PLAY BUTTON (Pulsing)                                 │
│  ┌───────────────────────────────────────────────────┐ │
│  │                                                   │ │
│  │         ▶️  PLAY  (Large Yellow Button)          │ │
│  │                                                   │ │
│  └───────────────────────────────────────────────────┘ │
│                                                         │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  STAT CARDS (3 columns)                                │
│  ┌───────────────────────────────────────────────────┐ │
│  │                                                   │ │
│  │  ┌──────────┐  ┌──────────┐  ┌──────────┐       │ │
│  │  │    ⭐    │  │    🪙    │  │    🌍    │       │ │
│  │  │  Stars   │  │  Coins   │  │  Worlds  │       │ │
│  │  │   150    │  │   500    │  │   5/22   │       │ │
│  │  └──────────┘  └──────────┘  └──────────┘       │ │
│  │                                                   │ │
│  └───────────────────────────────────────────────────┘ │
│                                                         │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  BOTTOM ACTION BUTTONS (2 columns)                     │
│  ┌───────────────────────────────────────────────────┐ │
│  │                                                   │ │
│  │  ┌──────────────────┐  ┌──────────────────┐     │ │
│  │  │      🏆          │  │       ⚙️         │     │ │
│  │  │    Rewards       │  │    Settings      │     │ │
│  │  │   9/28 earned    │  │ Sound, Haptics   │     │ │
│  │  └──────────────────┘  └──────────────────┘     │ │
│  │                                                   │ │
│  └───────────────────────────────────────────────────┘ │
│                                                         │
│  (Spacer for safe area)                               │
│                                                         │
└─────────────────────────────────────────────────────────┘
```

---

## Detailed Breakdown

### 1. **TOP BAR** (Fixed at top)
```
Height: ~60dp
Content: [Level Badge] [Streak Chip] [Settings Button]
Alignment: Space-between (left, center, right)
Background: Transparent (shows gradient behind)
```

**Left:** 🏅 Level Badge
- Shows current player level
- Example: "Lvl 5"

**Center:** 🔥 Streak Chip
- Shows daily play streak
- Example: "3 days"

**Right:** ⚙️ Settings Button
- Circular button (44dp)
- Tap → SettingsScreen

---

### 2. **HERO SECTION** (Scrollable content)
```
Height: ~280dp
Content: Mascot, Title, Tagline, Greeting
Alignment: Center
Background: Gradient (OceanDeep → SkyBlue)
```

**Mascot Badge:**
- Circular badge (156dp)
- Contains owl emoji (🦉)
- Decorative elements (stars, clouds)

**App Title:**
- "English Quest"
- Font: 40sp, ExtraBold, White
- Letter spacing: -0.5sp

**Tagline:**
- "Learn English, Have Fun!"
- Font: 16sp, SemiBold, White (88% opacity)

**Greeting Box:**
- "Hi, Explorer! Ready to play?"
- Background: White (18% opacity)
- Border: White (35% opacity)
- Rounded corners: 24dp

---

### 3. **PLAY BUTTON** (Centered)
```
Height: 72dp
Width: Full width - 44dp padding
Content: ▶️ PLAY
Alignment: Center
Background: SunshineYellow gradient
Animation: Pulsing scale effect
```

---

### 4. **STAT CARDS** (3 columns)
```
Height: ~120dp
Width: Full width - 20dp padding
Layout: Row with 3 equal-width cards
Spacing: 10dp between cards
Background: White (18% opacity)
Border: White (25% opacity)
Rounded corners: 18dp
```

**Each Card Contains:**
- Icon (26sp emoji)
- Label (12sp, muted color)
- Value (20sp, bold, white)

**Cards:**
1. ⭐ Stars (e.g., "150")
2. 🪙 Coins (e.g., "500")
3. 🌍 Worlds (e.g., "5/22")

---

### 5. **BOTTOM ACTION BUTTONS** (2 columns)
```
Height: ~100dp
Width: Full width - 20dp padding
Layout: Row with 2 equal-width buttons
Spacing: 10dp between buttons
Background: White (8% opacity)
Border: White (12% opacity)
Rounded corners: 18dp
```

**Left Button - Rewards:**
- Icon: 🏆 (44sp)
- Title: "Rewards" (16sp, bold, white)
- Subtitle: "9/28 earned" (13sp, medium, white 65%)
- Tap → RewardsScreen

**Right Button - Settings:**
- Icon: ⚙️ (44sp)
- Title: "Settings" (16sp, bold, white)
- Subtitle: "Sound, Haptics" (13sp, medium, white 65%)
- Tap → SettingsScreen

---

## Spacing & Dimensions

```
┌─────────────────────────────────────────┐
│ Status Bar (System)                     │ ~24dp
├─────────────────────────────────────────┤
│ TOP BAR                                 │ ~60dp
├─────────────────────────────────────────┤
│ Spacer                                  │ ~20dp
├─────────────────────────────────────────┤
│ HERO SECTION                            │ ~280dp
│ ├─ Mascot Badge                         │ ~156dp
│ ├─ Spacer                               │ ~16dp
│ ├─ Title                                │ ~48dp
│ ├─ Spacer                               │ ~6dp
│ ├─ Tagline                              │ ~20dp
│ ├─ Spacer                               │ ~14dp
│ └─ Greeting Box                         │ ~40dp
├─────────────────────────────────────────┤
│ Spacer                                  │ ~24dp
├─────────────────────────────────────────┤
│ PLAY BUTTON                             │ ~72dp
├─────────────────────────────────────────┤
│ Spacer                                  │ ~24dp
├─────────────────────────────────────────┤
│ STAT CARDS                              │ ~120dp
├─────────────────────────────────────────┤
│ Spacer                                  │ ~20dp
├─────────────────────────────────────────┤
│ BOTTOM ACTION BUTTONS                   │ ~100dp
├─────────────────────────────────────────┤
│ Safe Area Spacer                        │ ~20dp
└─────────────────────────────────────────┘
```

---

## Key Points

✅ **Top Bar (Fixed):**
- Always visible
- Contains: Level Badge | Streak | Settings
- No coins (removed to avoid duplication)

✅ **Hero Section (Scrollable):**
- Mascot, title, greeting
- Decorative and motivational

✅ **Play Button (Center):**
- Primary action
- Pulsing animation to draw attention

✅ **Stat Cards (Info):**
- Shows player progress
- 3 key metrics: Stars, Coins, Worlds

✅ **Bottom Buttons (Actions):**
- Rewards: View all achievements
- Settings: Sound, haptics, about

---

## Navigation from Bottom Buttons

```
HomeScreen
    ├─ [🏆 Rewards] → RewardsScreen
    │   ├─ Level Milestones (6 badges)
    │   ├─ World Mastery (22 rewards)
    │   └─ [Back] → HomeScreen
    │
    └─ [⚙️ Settings] → SettingsScreen
        ├─ Sound & Haptics
        ├─ About
        └─ [Back] → HomeScreen
```
