# Bugfix Requirements Document

## Introduction

After the user answers the last question in the Daily Challenge Quiz and taps "See Results", the app hangs indefinitely on the last question screen and never navigates back to the Daily Challenge screen. No crash or error is shown — the UI simply freezes. This is caused by a deadlock in `DailyChallengeManager`: `completeDailyChallenge()` acquires `challengeGenerationMutex` and then internally calls `getTodayChallenge()`, which also attempts to acquire the same non-reentrant mutex. The coroutine suspends forever waiting for a lock it already holds, so the completion callback is never invoked and navigation never fires.

## Bug Analysis

### Current Behavior (Defect)

1.1 WHEN the user answers the last question in the Daily Challenge Quiz and taps "See Results" THEN the system hangs indefinitely on the last question screen without navigating away

1.2 WHEN `completeDailyChallenge()` is called THEN the system deadlocks because it acquires `challengeGenerationMutex` and then calls `getTodayChallenge()`, which attempts to re-acquire the same non-reentrant mutex

1.3 WHEN the deadlock occurs THEN the system never invokes the `onComplete(score, correct, total)` callback, so the `onFinish` lambda in `DailyChallengeQuizScreen` is never called and `navController.popBackStack()` is never executed

### Expected Behavior (Correct)

2.1 WHEN the user answers the last question and taps "See Results" THEN the system SHALL complete the challenge, save the results, and navigate back to the Daily Challenge screen without hanging

2.2 WHEN `completeDailyChallenge()` is called THEN the system SHALL save the challenge completion without causing a mutex deadlock (by reading the current challenge directly without re-acquiring the held mutex)

2.3 WHEN the challenge is successfully completed THEN the system SHALL invoke the `onComplete(score, correct, total)` callback so that `navController.popBackStack()` executes and the user is returned to the Daily Challenge screen

### Unchanged Behavior (Regression Prevention)

3.1 WHEN the user navigates to the Daily Challenge Quiz screen and the challenge loads successfully THEN the system SHALL CONTINUE TO display questions and accept answers as before

3.2 WHEN the user taps "Next Question" on any question that is not the last THEN the system SHALL CONTINUE TO advance to the next question without any change in behavior

3.3 WHEN the user taps the exit button or back button during an in-progress quiz THEN the system SHALL CONTINUE TO show the exit confirmation dialog and navigate back on confirmation

3.4 WHEN `getTodayChallenge()` is called independently (e.g., on screen load or refresh) THEN the system SHALL CONTINUE TO return today's challenge, generating a new one if needed, with mutex protection intact

3.5 WHEN a daily challenge is completed THEN the system SHALL CONTINUE TO save the score, correct answer count, user answers, streak progress, and subject statistics to DataStore correctly
