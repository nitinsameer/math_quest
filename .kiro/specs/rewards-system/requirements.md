# Rewards System - Requirements

## Overview
Implement a comprehensive rewards system that recognizes player achievements through badges, rewards, and milestone celebrations. Players earn rewards for reaching level milestones and completing worlds with perfect scores.

## UI Layout Changes
- **Top Bar:** [🏅 Level] [⭐ Stars] [🔥 Streak] (Settings removed)
- **Remove:** Stat cards section (Stars, Coins, Worlds)
- **Add:** Bottom Action Buttons: [🏆 Rewards] [⚙️ Settings]
- **Coins:** Shown only in bottom section or game screens

## User Stories

### US1: Level Milestone Rewards
**As a** player  
**I want to** receive a reward badge when I reach certain player levels (e.g., Level 5, 10, 15, 20)  
**So that** I feel recognized for my progress and stay motivated to continue playing

**Acceptance Criteria:**
- Reward badges are triggered at predefined player levels (5, 10, 15, 20, 25, 30, etc.)
- Badge includes: name, description, icon/emoji, and unlock date
- Badge is displayed in a dedicated "Rewards" or "Achievements" section
- Notification/popup appears when a badge is unlocked
- Badge persists across app sessions

### US2: Perfect World Completion Rewards
**As a** player  
**I want to** receive a special reward when I complete all levels in a world with 3 stars each  
**So that** I'm incentivized to master each world completely

**Acceptance Criteria:**
- Reward is triggered when all levels in a world have 3 stars
- Reward includes: name, description, icon/emoji, and unlock date
- Different reward for each world (e.g., "Name Island Master", "Royal City Master")
- Reward is displayed alongside level milestone badges
- Notification/popup appears when world mastery is achieved
- Reward persists across app sessions

### US3: Rewards Display Screen
**As a** player  
**I want to** view all my earned rewards and badges in one place  
**So that** I can see my achievements and feel proud of my progress

**Acceptance Criteria:**
- Dedicated "Rewards" or "Achievements" screen accessible from home screen
- Displays all earned badges and world mastery rewards
- Shows reward name, description, icon, and unlock date
- Locked/unavailable rewards are shown as "coming soon" or grayed out
- Rewards are organized by type (level milestones, world mastery)
- Screen shows progress toward next reward (e.g., "Level 8/10")

### US4: Reward Unlock Notification
**As a** player  
**I want to** see a celebration popup when I unlock a new reward  
**So that** I immediately know I've achieved something special

**Acceptance Criteria:**
- Popup appears immediately after reward is unlocked
- Popup shows reward name, description, and icon
- Popup includes celebratory animation/effects
- Popup has a "Claim" or "OK" button to dismiss
- Sound effect plays (if sound is enabled)
- Haptic feedback triggers (if haptics are enabled)

### US5: Reward Persistence
**As a** player  
**I want to** keep my rewards even if I close and reopen the app  
**So that** my achievements are permanently recorded

**Acceptance Criteria:**
- Rewards are saved to persistent storage (SharedPreferences/database)
- Rewards are loaded on app startup
- Reward unlock dates are recorded
- Rewards survive app updates

## Reward Definitions

### Level Milestone Badges
| Player Level | Badge Name | Description | Icon |
|---|---|---|---|
| 5 | Rising Star | Reached Level 5 | ⭐ |
| 10 | Bright Scholar | Reached Level 10 | 📚 |
| 15 | Word Master | Reached Level 15 | 🎓 |
| 20 | Grammar Guru | Reached Level 20 | 🧠 |
| 25 | Language Legend | Reached Level 25 | 👑 |
| 30 | English Expert | Reached Level 30 | 🏆 |

### World Mastery Rewards
| World | Reward Name | Description | Icon |
|---|---|---|---|
| Name Island | Name Island Master | Mastered all naming words | 🏝️✨ |
| Royal City | Royal City Master | Mastered all special names | 👑✨ |
| Action Arena | Action Arena Master | Mastered all action words | ⚡✨ |
| Color Kingdom | Color Kingdom Master | Mastered all describing words | 🎨✨ |
| Position Planet | Position Planet Master | Mastered all place words | 🧭✨ |
| Bridge Builder Bay | Bridge Builder Bay Master | Mastered all joining words | 🔗✨ |
| Opposite World | Opposite World Master | Mastered all opposites | ⚔️✨ |
| Twin Town | Twin Town Master | Mastered all synonyms | 🔁✨ |
| Number Forest | Number Forest Master | Mastered all number words | 🧮✨ |
| Identity Castle | Identity Castle Master | Mastered all pronouns | 👑✨ |
| Mystery Mask Land | Mystery Mask Land Master | Mastered all articles | 🕵️✨ |
| Target Town | Target Town Master | Mastered all adverbs | 🎯✨ |
| Time Travel Zone | Time Travel Zone Master | Mastered all past tense | ⏳✨ |
| Sentence Factory | Sentence Factory Master | Mastered all ordering words | 🧱✨ |
| Expression Theater | Expression Theater Master | Mastered all expressions | 🎭✨ |
| Stop Go City | Stop Go City Master | Mastered all commands | 🛑✨ |
| Big Letter Hills | Big Letter Hills Master | Mastered all capitals | 🔠✨ |
| Detective City | Detective City Master | Mastered all questions | ❓✨ |
| Robot Assist Lab | Robot Assist Lab Master | Mastered all helper words | 🤖✨ |
| Speed Galaxy | Speed Galaxy Master | Mastered all comparisons | 🚀✨ |
| Emotion Park | Emotion Park Master | Mastered all feelings | 🎉✨ |
| Balance World | Balance World Master | Mastered all verb forms | ⚖️✨ |

## Non-Functional Requirements

### Performance
- Reward checks should not block level completion flow
- Reward unlock should be instant (< 100ms)
- Rewards screen should load in < 500ms

### Data Storage
- Rewards data should be stored efficiently (minimal storage footprint)
- Rewards should be queryable by type and unlock status

### User Experience
- Reward notifications should not interrupt gameplay
- Rewards should be celebratory but not annoying
- Progression toward next reward should be visible

## Out of Scope (Future Enhancements)
- Reward trading or gifting
- Leaderboards based on rewards
- Reward-based unlocks (e.g., unlock new worlds with rewards)
- Social sharing of rewards
- Reward animations beyond basic popup
