package com.nishaantech.mathwiz.ui.theme

// ═══════════════════════════════════════════════════════════════════════════════
// CENTRALIZED STRING CONSTANTS — single source of truth for all user-facing text
// ═══════════════════════════════════════════════════════════════════════════════

object AppStrings {

    // ── HOME SCREEN ───────────────────────────────────────────────────────────
    const val HOME_WELCOME_BACK    = "Welcome back, sweetie!"   // greeting subtitle
    const val HOME_HI_NAME         = "Hi %s! 👋"               // use String.format()
    const val HOME_SUBJECTS        = "SUBJECTS"
    const val HOME_NOT_STARTED     = "Not started"
    const val HOME_PROGRESS_LABEL  = "%d / %d sets done  •  %d chapters started"
    const val HOME_CHAPTERS_SETS   = "%d chapters  •  %d sets"
    const val HOME_WEAK_LABEL      = "⚠️ %d weak"              // e.g. "⚠️ 2 weak"
    const val HOME_SCOREBOARD      = "My Scoreboard"
    const val HOME_RESET           = "Reset"
    const val HOME_RESET_TITLE     = "Reset Progress"
    const val HOME_RESET_CONFIRM   = "Reset ALL progress? This cannot be undone."
    const val HOME_RESET_YES       = "Yes, Reset"
    const val HOME_RESET_CANCEL    = "Cancel"
    const val HOME_NEEDS_PRACTICE  = "NEEDS PRACTICE"
    const val HOME_MY_BADGES       = "My Badges"
    const val HOME_UNLOCKED        = "unlocked"
    // Stat chip labels
    const val HOME_CHIP_XP         = "%d XP"                   // use String.format()
    const val HOME_CHIP_LEVEL      = "Lv %d"                   // use String.format()
    const val HOME_CHIP_BEST       = "%dd best"                 // use String.format()

    // ── SCOREBOARD TILE LABELS ────────────────────────────────────────────────
    const val SCOREBOARD_SETS_DONE  = "sets done"
    const val SCOREBOARD_CORRECT    = "correct"
    const val SCOREBOARD_QUESTIONS  = "questions"
    const val SCOREBOARD_OVERALL    = "overall %"
    const val SCOREBOARD_TITLE      = "MY SCOREBOARD"

    // ── STREAK ────────────────────────────────────────────────────────────────
    const val STREAK_DAY            = "day streak"
    const val STREAK_PLAY_TODAY     = "Play today to start your streak!"
    const val STREAK_GREAT_START    = "Great start! Come back tomorrow!"
    const val STREAK_ON_FIRE        = "On fire! %d days running!"
    const val STREAK_AMAZING        = "Amazing! %d days in a row! ⭐"
    const val STREAK_KEEP_GOING     = "%d days in a row! Keep going!"
    const val STREAK_NOT_STARTED    = "Not started"
    const val STREAK_SETS_DONE      = "%d / %d sets done  •  %d chapters started"

    // ── DAILY CHALLENGE ───────────────────────────────────────────────────────
    const val DAILY_CHALLENGE            = "Daily Challenge"
    const val DAILY_CHALLENGE_TITLE      = "🎯 Daily Challenge"
    const val DAILY_CHALLENGE_DESC       = "Complete today's challenge to earn bonus XP"
    const val DAILY_CHALLENGE_BEST_STREAK = "Best Streak"
    const val DAILY_CHALLENGE_MIXED      = "MIXED SUBJECTS"
    const val DAILY_CHALLENGE_QUESTIONS  = "Questions"
    const val DAILY_CHALLENGE_REWARD     = "Reward"
    const val DAILY_CHALLENGE_STATISTICS = "📊 Statistics"
    const val DAILY_CHALLENGE_START      = "Start Challenge 🚀"
    const val DAILY_CHALLENGE_COMPLETED  = "✅ Challenge Completed!"
    const val DAILY_CHALLENGE_COME_BACK  = "Come back tomorrow for a new challenge! 🌟"
    const val DAILY_CHALLENGE_LOADING    = "Loading today's challenge..."
    const val DAILY_CHALLENGE_SCORE      = "Score: %d%%"        // use String.format()
    const val DAILY_CHALLENGE_CORRECT    = "Correct: %d/%d"     // use String.format()
    const val DAILY_CHALLENGE_EXIT_TITLE = "Exit Challenge?"
    const val DAILY_CHALLENGE_EXIT_BODY  = "Your progress will be lost. Are you sure?"
    const val DAILY_CHALLENGE_LOADING_QUIZ = "Loading challenge..."
    const val DAILY_CHALLENGE_SCORE_PILL = "⭐ %d/%d"           // use String.format()

    // ── QUIZ ──────────────────────────────────────────────────────────────────
    const val QUIZ_EXIT              = "Exit Quiz?"
    const val QUIZ_EXIT_BODY         = "Your progress will be lost."
    const val QUIZ_EXIT_CONFIRM      = "Exit"
    const val QUIZ_CONTINUE          = "Continue"
    const val QUIZ_SET               = "Set %d"                 // use String.format()
    const val QUIZ_QUESTION          = "Question %d of %d"      // use String.format()
    const val QUIZ_TIMES_UP          = "Time's up! The answer was: %s"
    const val QUIZ_HINT              = "Hint %d/3"              // use String.format()
    const val QUIZ_SEE_RESULTS       = "See Results 🎉"
    const val QUIZ_NEXT_QUESTION     = "Next Question →"
    const val QUIZ_SCORE_PILL        = "⭐ %d/%d"               // use String.format()
    const val QUIZ_QUIT_TITLE        = "Quit Quiz?"

    // ── RESULT SCREEN ─────────────────────────────────────────────────────────
    const val RESULT_OUTSTANDING     = "Outstanding!"
    const val RESULT_GREAT_JOB       = "Great job!"
    const val RESULT_GOOD_EFFORT     = "Good effort!"
    const val RESULT_KEEP_PRACTISING = "Keep practising!"
    const val RESULT_PLAY_AGAIN      = "🔄  Play Again"
    const val RESULT_BACK_TO_CHAPTER = "📚  Back to Chapter"
    const val RESULT_BADGE_UNLOCKED  = "BADGE UNLOCKED"
    const val RESULT_MY_SCOREBOARD   = "My scoreboard"

    // ── PROFILE ───────────────────────────────────────────────────────────────
    const val PROFILE_MY_PROFILE     = "My Profile"
    const val PROFILE_GRADE_TAGLINE  = "Kids 5-8 Years · Bright Minds 🧙"
    const val PROFILE_GRADE_2        = "Kids 5-8 Years · Math Wizard 🧙"  // legacy alias
    const val PROFILE_SCOREBOARD     = "MY SCOREBOARD"
    const val PROFILE_MY_BADGES      = "My Badges"
    const val PROFILE_BADGE_COUNT    = "%d / %d"                // use String.format()
    const val PROFILE_RESET_ALL      = "Reset All Progress"
    const val PROFILE_RESET_TITLE    = "Reset Progress?"
    const val PROFILE_RESET_BODY     = "This will erase all your quiz scores, XP, and badges. This cannot be undone."
    const val PROFILE_RESET_CONFIRM  = "Reset"
    const val PROFILE_RESET_CANCEL   = "Cancel"
    const val PROFILE_PRIVACY_POLICY = "Privacy Policy"
    const val PROFILE_CHOOSE_THEME   = "CHOOSE YOUR THEME"

    // ── SUBJECT SCREEN ────────────────────────────────────────────────────────
    const val SUBJECT_AI_PRACTICE      = "AI Practice Mode"
    const val SUBJECT_AI_PRACTICE_DESC = "Unlimited questions • 3 difficulty levels"
    const val SUBJECT_CHAPTERS_COUNT   = "%d chapters"          // use String.format()

    // ── PROGRESS SCREEN ───────────────────────────────────────────────────────
    const val PROGRESS_TITLE           = "📊 My Progress"
    const val PROGRESS_TRACK_CHAPTERS  = "Track all %d chapters" // use String.format()
    const val PROGRESS_NOT_STARTED     = "Not started"
    const val PROGRESS_SETS_AVG        = "%d/4 sets · avg %d%%"  // use String.format()

    // ── PRACTICE MODE ─────────────────────────────────────────────────────────
    const val PRACTICE_AI_PRACTICE = "AI Practice"
    const val PRACTICE_QUESTION    = "Question %d of %d"        // use String.format()

    // ── CHAPTER DETAIL ────────────────────────────────────────────────────────
    const val CHAPTER_ADAPTIVE_DIFFICULTY = "Adaptive Difficulty"
    const val CHAPTER_TIMED_MODE          = "Timed Mode"
    const val CHAPTER_SETS                = "Sets"
    const val CHAPTER_YOUR_PERFORMANCE    = "Your Performance"

    // ── WEAK TOPICS ───────────────────────────────────────────────────────────
    const val WEAK_TOPICS_LESS_THAN_60      = "< 60% accuracy"
    const val WEAK_TOPICS_MORE              = "+%d more weak topics"
    const val WEAK_TOPICS_PRACTICE_IMPROVE  = "Practice these to improve (< 60% accuracy)"
    const val WEAK_TOPICS_AREAS_DETECTED    = "Weak Areas Detected"

    // ── BONUS XP ──────────────────────────────────────────────────────────────
    const val BONUS_SPEED_BONUS = "Speed Bonus"
    const val BONUS_XP_FORMAT   = "+%d XP"                      // use String.format()

    // ── ONBOARDING ────────────────────────────────────────────────────────────
    const val ONBOARDING_BRIGHTMINDS         = "BrightMinds"
    const val ONBOARDING_SKIP                = "Skip"
    const val ONBOARDING_NEXT                = "Next →"
    const val ONBOARDING_LETS_GO             = "Let's Start! 🚀"
    
    // Streamlined Feature Slides (2 slides only)
    const val ONBOARDING_SLIDE1_TITLE        = "Learn & Practice"
    const val ONBOARDING_SLIDE1_SUBTITLE     = "Master Subjects the fun way"
    //const val ONBOARDING_SLIDE1_BULLET1      = "11 chapters with 440+ questions"
    const val ONBOARDING_SLIDE1_BULLET1      = "Hindi, English, Math, Gk , EVS, Comvpute & Reasoning"
    const val ONBOARDING_SLIDE1_BULLET2      = "AI-powered hints when you're stuck"
    const val ONBOARDING_SLIDE1_BULLET3      = "Unlimited practice with AI questions"
    const val ONBOARDING_SLIDE1_BULLET4      = "Works 100% offline — no internet needed"
    
    const val ONBOARDING_SLIDE2_TITLE        = "Track Progress & Earn Rewards"
    const val ONBOARDING_SLIDE2_SUBTITLE     = "Stay motivated every day"
    const val ONBOARDING_SLIDE2_BULLET1      = "Daily streaks & many badges to unlock"
    const val ONBOARDING_SLIDE2_BULLET2      = "5 beautiful themes to choose from"
    const val ONBOARDING_SLIDE2_BULLET3      = "Scoreboard tracks your progress"
    const val ONBOARDING_SLIDE2_BULLET4      = "Confetti celebrations when you ace it"
    
    // Slide 3 & 4 (for compatibility - can be removed if onboarding is streamlined to 2 slides)
    const val ONBOARDING_SLIDE3_TITLE        = "Daily Challenges"
    const val ONBOARDING_SLIDE3_SUBTITLE     = "Test your skills every day"
    const val ONBOARDING_SLIDE3_BULLET1      = "New challenge every day"
    const val ONBOARDING_SLIDE3_BULLET2      = "Earn bonus XP and badges"
    const val ONBOARDING_SLIDE3_BULLET3      = "Track your streak"
    const val ONBOARDING_SLIDE3_BULLET4      = "Compete with yourself"
    
    const val ONBOARDING_SLIDE4_TITLE        = "Personalize Your Experience"
    const val ONBOARDING_SLIDE4_SUBTITLE     = "Make it yours"
    const val ONBOARDING_SLIDE4_BULLET1      = "Choose your avatar"
    const val ONBOARDING_SLIDE4_BULLET2      = "Pick your favorite theme"
    const val ONBOARDING_SLIDE4_BULLET3      = "Set your learning goals"
    const val ONBOARDING_SLIDE4_BULLET4      = "Track your achievements"
    
    // Login Screen (Combined with Consent)
    const val ONBOARDING_ONE_LAST_STEP       = "One Last Step!"
    const val ONBOARDING_WHATS_YOUR_NAME     = "What's your name?"
    const val ONBOARDING_NAME_SUBTITLE       = "Choose an avatar and tell us your name"
    const val ONBOARDING_YOUR_NAME_PLACEHOLDER = "Your name"
    const val ONBOARDING_START_LEARNING      = "Start Learning! 🚀"
    const val ONBOARDING_BACK                = "← Back"
    
    // Login Screen (Combined with Consent)
    const val LOGIN_TITLE                    = "Welcome to BrightMinds!"
    const val LOGIN_SUBTITLE                 = "Let's get started"
    const val LOGIN_NAME_LABEL               = "What's your name?"
    const val LOGIN_NAME_PLACEHOLDER         = "Your name here..."
    const val LOGIN_EMOJI_LABEL              = "Choose your avatar"
    const val LOGIN_START_BUTTON             = "Start Learning! 🚀"
    const val LOGIN_CONSENT_TEXT             = "I confirm I am the parent/guardian and agree to the Privacy Policy"
    const val LOGIN_CONSENT_REQUIRED         = "* Parent/guardian consent required"

    // ── PARENTAL CONSENT ──────────────────────────────────────────────────────
    const val CONSENT_PARENT_GUARDIAN        = "Parent / Guardian"
    const val CONSENT_REQUIRED_TITLE         = "Consent Required"
    const val CONSENT_I_AGREE                = "I Agree — Continue 🚀"
    const val CONSENT_AGREE_DISCLAIMER       = "By tapping \"I Agree\" you confirm you are the parent or guardian of the child who will use this app."
    const val CONSENT_PARENT_CHECK           = "I confirm I am the parent or guardian of the child who will use this app."
    const val CONSENT_PRIVACY_CHECK          = "I have read and agree to the Privacy Policy and Terms of Use."
    const val CONSENT_ANALYTICS_CHECK        = "Allow anonymous usage analytics to help improve the app. No personal data collected. (Optional)"
    const val CONSENT_REQUIRED_NOTE          = "* Required to continue"
    const val CONSENT_INFO_AGE               = "BrightMinds is designed for children aged 6–10 years."
    const val CONSENT_INFO_DATA              = "We do not collect personal data. All progress is stored only on this device."
    const val CONSENT_INFO_ADS               = "No ads, no in-app purchases, no social features."
    const val CONSENT_INFO_OFFLINE           = "AI hint features work fully offline — no internet required."

    // ── THEME SWITCHER ────────────────────────────────────────────────────────
    const val THEME_CHOOSE = "CHOOSE YOUR THEME"

    // ── NAVIGATION LABELS ─────────────────────────────────────────────────────
    const val NAV_HOME      = "HOME"
    const val NAV_DAILY     = "DAILY"
    const val NAV_PROGRESS  = "PROGRESS"
    const val NAV_PROFILE   = "PROFILE"
}

// ── ERROR MESSAGES ────────────────────────────────────────────────────────────
object ErrorMessages {
    const val FAILED_TO_COMPLETE_DAILY_CHALLENGE = "Failed to complete daily challenge"
    const val FAILED_TO_LOAD_CHAPTERS            = "Failed to load quiz chapters"
    const val SOMETHING_WENT_WRONG               = "Something went wrong"
    const val FAILED_TO_LOAD_CHALLENGE           = "Failed to load daily challenge. Please try again."
    const val FAILED_TO_SAVE_CHALLENGE           = "Failed to save challenge completion. Please try again."
    const val RETRY                              = "Try Again"
}
