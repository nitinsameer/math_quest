# Plan

Prioritized, living roadmap. Update this as items complete — don't let it go

stale the way the docs/ and documents/ folders did.

## P0 — Branch integrity (in progress / just completed)

- [x] Discovered `develop`/`master` were frozen on a stale April 2026 commit

      while real production work (builds 7–20) continued unmerged on

      `feature/phase1_makeit_prod_ready`.

- [x] Fast-forwarded `develop` and `master` to match the real production branch.

      Backup tags exist if rollback is ever needed:

      `backup/develop-pre-phase1-promotion`, `backup/master-pre-phase1-promotion`.

- [ ] Reconcile `feature/3d_UI_transformation` — it forked from the old stale

      `develop` and needs its UI changes (new `PremiumHomeScreen.kt`, badge

      redesign, 3D-style drawables) rebased onto current `develop`, not merged

      directly. Expect conflicts in `HomeScreen.kt`/`BadgesScreen.kt`/

      `BadgeDefinitions.kt` since both lines touched these independently.

- [ ] Decide fate of `feature/phase1_makeit_prod_ready` (now redundant content) —

      delete once confident, or keep briefly as a reference point.

- [ ] A stash exists on the cleanup branch ("stale cleanup work done against

      pre-phase1 develop") — review once for anything worth salvaging (e.g. the

      `PLAY_STORE_RELEASE.md` package-name fix), then discard.

## P1 — CI/CD (biggest functional gap)

- [ ] Add `.github/workflows/ci.yml`: build + unit tests + instrumented tests

      (or at least unit tests to start) + lint on every PR to `develop`.

- [ ] CI needs a `google-services.json` supplied via GitHub Actions secrets —

      this is a prerequisite step, not optional, given the build-blocking

      requirement noted in intent.md/spec.md.

- [ ] Add branch protection on `develop`/`master` requiring the CI check to pass

      (GitHub repo setting — can't be done via a file, needs to be flipped in

      GitHub's UI).

## P2 — Static analysis

- [ ] Introduce detekt and/or ktlint with a baseline (don't fail the whole build

      on day one — baseline first, tighten gradually).

- [ ] Optionally set a Kover coverage threshold once CI exists to measure it.

## P3 — Onboarding templates

- [ ] Add `keystore.properties.example` and `google-services.json.example` so a

      new developer or agent knows the exact expected format without having to

      reverse-engineer it from `app/build.gradle.kts`.

## P4 — Documentation cleanup (~530 files)

Deliberately sequenced **after** P0–P2, since it's low-risk janitorial work with

no functional impact — doing it first would mean re-touching it again once

branch/CI work inevitably adds more docs. Recommended approach when tackled:

- Consolidate `docs/` (~74 files) and `documents/` (~458 files) by topic

  (Firebase, badges, color system, testing, phase/week logs) into a handful of

  canonical docs, archiving the rest under `docs/archive/`.

- Explicitly fix or retire `docs/GOOGLE_PLAY_COMPLIANCE.md` (stale targetSdk

  claim) and reconcile `docs/PLAYSTORE_DATA_SAFETY_DECLARATION.md` against the

  real current Play Console declaration.

- This is a big enough job to warrant its own dedicated session rather than

  folding it into other work.

## P5 — Store listing accuracy

- [x] "Reasoning & Logic" in the Play Store description is confirmed accurate —

      the feature exists (resolved; earlier assumption that this was a listing

      overclaim was based on the stale branch).

- [ ] Spot-check the rest of the live description against current functionality

      now that we know not to trust the default branch blindly.
