# CineAI — beginner Android starter project

This is a native Android (Kotlin + Jetpack Compose) starter app.

## What works now
- CineAI dark-themed Android interface
- Prompt entry
- Cinematic / Photorealistic / Anime style selection
- 30 / 45 / 60 second duration selection
- Vertical / Square / Wide format selection
- Local project brief preview

## What is not connected yet
This starter does **not** generate real AI footage or export an MP4. Real generation requires a video-generation provider and a secure backend. Do not put a private API key directly inside the Android app; APK files can be inspected and keys extracted.

## Build an APK using GitHub Actions (phone-friendly route)
1. Create a GitHub account and a new empty repository named `CineAI`.
2. Upload the contents of this project ZIP to the repository (keep the folder structure).
3. Open the repository's **Actions** tab.
4. Select **Build CineAI APK** and press **Run workflow**.
5. When it finishes, open the run and download the `CineAI-debug-apk` artifact.
6. Extract the downloaded ZIP and install `app-debug.apk` on your Android phone. Android may ask you to allow installs from your browser/files app.

## Build locally
Open this folder in Android Studio, allow Gradle sync, then choose Build > Build Bundle(s) / APK(s) > Build APK(s).

## Next development step
Add a backend endpoint such as `POST /generate` that accepts:
- prompt
- style
- duration_seconds
- aspect_ratio

The backend should call a video-generation provider, wait for completion, assemble scenes if needed, and return a secure downloadable MP4 URL. Keep provider API keys on the backend, never in the Android app.
