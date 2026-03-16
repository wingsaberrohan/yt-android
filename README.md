# YT Downloader (Android)

Android version of the [YouTube Downloader](https://github.com/wingsaberrohan/Youtube-download) desktop app. Paste a video or playlist URL, choose Audio (MP3) or Video (MP4), and download.

## Requirements

- **Android Studio** (Ladybug or newer recommended) or **Android SDK** + **Gradle 8.2+**
- **JDK 17**
- **minSdk 24**, **targetSdk 34**

## Open and run

1. Clone or create the repo, then open the project in Android Studio:
   - **File → Open** → select the `Youtube-downloader-Android` folder.
2. If prompted, let Android Studio sync Gradle and install the SDK.
3. Connect a device or start an emulator, then click **Run** (green play).

## Build APK from command line

From the project root (where `gradle` or `gradlew` lives):

```bash
# Generate Gradle wrapper if missing (only needed once)
gradle wrapper

# Debug APK (installable on device)
./gradlew assembleDebug
# Output: app/build/outputs/apk/debug/app-debug.apk

# Release APK (for distribution; sign with your keystore)
./gradlew assembleRelease
# Output: app/build/outputs/apk/release/app-release-unsigned.apk
```

On Windows use `gradlew.bat` instead of `./gradlew`. If you don’t have Gradle installed, open the project in Android Studio once so it can create the wrapper, then use `gradlew` from the project root.

## Create a new GitHub repo for this app

1. **Create the repo on GitHub**
   - GitHub → **New repository** (e.g. `yt-downloader-android`).
   - Do **not** add a README, .gitignore, or license if you’re pushing this project (you already have them).

2. **Push this project**
   ```bash
   cd "c:\Users\Rohan\Documents\Youtube-downloader-Android"
   git init
   git add .
   git commit -m "Initial commit: Android YT Downloader"
   git branch -M main
   git remote add origin https://github.com/wingsaberrohan/yt-android.git
   git push -u origin main
   ```

## Current features

- Paste or type video/playlist URL.
- **Paste** button fills the URL from the clipboard.
- **Share** a link from another app into YT Downloader (handled via SEND intent).
- Choose **Audio (MP3)** or **Video (MP4)** from the spinner.
- **Download** button validates the URL; actual download logic is left for you to implement.

## Implementing downloads

The **Download** button currently only validates the URL and shows a placeholder. To add real downloads you can:

1. **Backend API**  
   Run the existing [desktop YouTube Downloader](https://github.com/wingsaberrohan/Youtube-download) (or a small server that uses yt-dlp) on a machine on your network, and have the Android app send the URL and format to that server and download the resulting file (e.g. via `DownloadManager` or OkHttp).

2. **Android-native library**  
   Use an Android-compatible library that can resolve and download from supported URLs (ensure it complies with the site’s terms and your local laws).

3. **Other**  
   Any approach that fits your architecture (e.g. Cloud Functions + storage, then download from the app).

## License

Same as the desktop YouTube Downloader project (see its repo for the license file).
