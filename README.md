# Content Tracker Android App

A native Android starter app built with Kotlin and Jetpack Compose.

## Build without Android Studio

1. Create a GitHub repository.
2. Upload the contents of this project to the repository (keep the `.github/workflows` folder).
3. Open the repository's **Actions** tab.
4. Select **Build Android APK** and press **Run workflow** (or wait for the automatic build after pushing to `main`).
5. Open the completed workflow run, scroll to **Artifacts**, and download `ContentTracker-APK`.
6. Extract the ZIP and install `app-debug.apk` on your Android phone. If Android asks, allow installation from that browser/file manager.

## Included
- Dark dashboard and animated publishing progress
- Add content ideas with optional notes
- Status workflow: Idea → Planning → In Progress → Published
- Filter by status and delete items
- Local on-device persistence
