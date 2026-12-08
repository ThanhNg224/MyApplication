# MyApplication

A Kotlin Android sandbox that turns a small city lookup into a readable example of dependency injection, cache-first data access, and UI state. The app displays the city returned by a IP-based location service, along with loading and error states.

## Follow the request

1. [Activity](app/src/main/java/com/example/myapplication/MainActivity.kt) and [ViewModel](app/src/main/java/com/example/myapplication/presentation/MainViewModel.kt) expose the lookup state to an XML screen via View Binding and LiveData.
2. The [domain layer](app/src/main/java/com/example/myapplication/domain/) defines the city lookup use case and repository contract.
3. The [data layer](app/src/main/java/com/example/myapplication/data/) checks its local data source first; on a miss it calls the Retrofit/Moshi service and maps the response.
4. The [Hilt modules](app/src/main/java/com/example/myapplication/di/) wire together the repository, data sources, network client, and I/O dispatcher.

The app is a single Gradle module. Compose is enabled in the build; the city screen itself uses XML.

## Build and test

Use **JDK 17**, **Android SDK Platform 36**, and the included checksum-pinned **Gradle 8.13** wrapper. The app requires **Android 11 (API 30)** or newer.

```sh
bash ./gradlew :app:testDebugUnitTest :app:lintDebug :app:assembleDebug
```

The APK is generated under `app/build/outputs/apk/debug/`. For the instrumentation smoke test, connect an API 30+ emulator or device and run:

```sh
bash ./gradlew :app:connectedDebugAndroidTest
```

The [JVM](app/src/test/) and [instrumentation](app/src/androidTest/) suites are example-level coverage. They do not verify the availability or accuracy of the live location service. The configured service uses plain HTTP: keep this as a sandbox and do not send sensitive data to the endpoint.
