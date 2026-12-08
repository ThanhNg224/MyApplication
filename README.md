# MyApplication

Kotlin Android sandbox demonstrating Hilt, Retrofit/Moshi and coroutines in a single app module. It is a developer demo, not a production application.

## Build and test

Use JDK 17 for Gradle and install Android SDK Platform 36. The app supports devices on API 30 or later. Use the included Gradle 8.13 wrapper, which verifies the distribution checksum.

```sh
bash ./gradlew :app:testDebugUnitTest :app:lintDebug :app:assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/`. Run `bash ./gradlew :app:connectedDebugAndroidTest` with an emulator or device on API 30+ for instrumentation tests. Building or running JVM unit tests does not verify network integrations or device behavior.
