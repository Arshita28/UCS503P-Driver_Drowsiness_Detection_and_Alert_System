# DriveAware Android

This is the supplied native Android app with an interface adapted from the DriveAware website.

## Open and run

1. Extract the ZIP completely.
2. In Android Studio choose Open and select this folder (containing settings.gradle.kts).
3. Allow Gradle sync. Install Android SDK 36 if prompted and let Android Studio set your local SDK path.
4. Run the app on an Android 8.0+ device and grant camera permission.
5. Open Dashboard, then Start monitoring. Stop & save opens the existing session summary.

The original camera, MediaPipe model, detection, alarms, session storage, timelines and history remain in place. This is a native Compose interface, not a WebView or a link to the hosted website.

## Interface changes

- Charcoal backgrounds, lime primary actions and muted green text matching the website.
- DriveAware branding, quick actions, Detection lab and framed camera panel.
- EAR and MAR signal cards with progress indicators.
- Consistent dark styling for summaries, session history, event rows and graphs.
- Fixed project colours rather than Android wallpaper-dependent colours.
- DashboardPreview is available in DashboardScreen.kt for Android Studio Preview.

Detection settings are the supplied Android settings: EAR < 0.22 for 1.5 seconds and MAR > 0.35 for 1 second. They have not been changed to the website's thresholds. The app does not currently expose threshold sliders, so the design displays these settings rather than offering controls that do not change the analyzer.

## Verification

Source and XML checks were performed. The Android SDK and Gradle distribution are not installed in the editing environment, so compilation, emulator screenshots and a device camera test could not be completed here. Build and test in Android Studio before distributing an APK.

Machine-specific local.properties, IDE metadata, Gradle caches and stale build output from the original ZIP are excluded. Android Studio regenerates these as needed.
