# Critical Auto (prototype)

Android project for Galaxy S23 Ultra.

## Build on GitHub
GitHub Actions runs on push to main or manually via Actions → Build Android APK → Run workflow.
Download the `CriticalAuto-debug-apk` artifact after a successful run.

## Current status
This is only a buildable UI/accessibility-service scaffold. It shows a START/STOP floating panel and requests Android overlay/accessibility permissions. It does **not** yet recognize orbs, navigate toward them, or run the requested game macro. Those functions require on-device screen capture, coordinate calibration, and testing. No anti-cheat or detection-evasion features are included.

Use only where automation is permitted by the game and platform rules.
