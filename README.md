# Android Calculator App

A simple and clean calculator app for Android devices.

## Features

- Basic arithmetic operations (addition, subtraction, multiplication, division)
- Clear and delete functions
- Decimal number support
- Clean, modern UI

## Requirements

- Android Studio (latest version recommended)
- Android SDK 24 or higher
- Gradle 8.1.0 or higher

## Building the App

### Using Android Studio

1. Open Android Studio
2. Select "Open an Existing Project"
3. Navigate to this directory and open it
4. Wait for Gradle sync to complete
5. Connect your Android device via USB (with USB debugging enabled) or start an emulator
6. Click the "Run" button (green play icon) or press `Shift + F10`

### Using Command Line

1. Make sure you have Android SDK installed and `ANDROID_HOME` environment variable set
2. Navigate to the project directory
3. Run:
   ```bash
   ./gradlew assembleDebug
   ```
4. Install on your device:
   ```bash
   ./gradlew installDebug
   ```
   Or manually install the APK from `app/build/outputs/apk/debug/app-debug.apk`

## Installing on Your Phone

### Method 1: Direct USB Installation
1. Enable Developer Options on your Android phone:
   - Go to Settings > About Phone
   - Tap "Build Number" 7 times
2. Enable USB Debugging:
   - Go to Settings > Developer Options
   - Enable "USB Debugging"
3. Connect your phone to your PC via USB
4. Run the app from Android Studio or use `adb install app-debug.apk`

### Method 2: Build APK and Transfer
1. Build the APK using Android Studio (Build > Build Bundle(s) / APK(s) > Build APK(s))
2. Transfer the APK file (`app/build/outputs/apk/debug/app-debug.apk`) to your phone
3. On your phone, enable "Install from Unknown Sources" in Settings
4. Open the APK file on your phone and install it

## Git Repository

This project is ready to be committed to your git repository:

```bash
git init
git add .
git commit -m "Initial commit: Android Calculator App"
git remote add origin <your-repository-url>
git push -u origin main
```

## Project Structure

```
.
├── app/
│   ├── build.gradle          # App-level build configuration
│   ├── src/
│   │   └── main/
│   │       ├── AndroidManifest.xml
│   │       ├── java/com/example/calculator/
│   │       │   └── MainActivity.kt    # Main calculator logic
│   │       └── res/
│   │           ├── layout/
│   │           │   └── activity_main.xml  # UI layout
│   │           └── values/
│   │               ├── strings.xml
│   │               ├── colors.xml
│   │               └── themes.xml
├── build.gradle              # Project-level build configuration
├── settings.gradle
└── gradle.properties
```

## License

This is a simple calculator app for personal use.

