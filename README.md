# KMP Build Environment

Demonstrate build Kotlin Multiplatform app using flavor/scheme in Android & iOS.

## How to Run

### Android (Android Studio)

1. Open the project in Android Studio
2. Select Build Variants:
   - `developmentDebug`
   - `stagingDebug`
   - `productionDebug`
3. Click **Run** ▶️

### Build Signed APK / App Bundle

> **Important:** You must select a **flavor-specific** variant, not just "release".
> If you select a generic release build, all APKs will use the **development** configuration.

1. Go to **Build → Generate Signed App Bundle or APK**
2. Select **Android App Bundle** or **APK**, then click **Next**
3. Fill in your keystore details, then click **Next**
4. In the **Build Variants** dropdown, select **one** of:
   - `developmentRelease`
   - `stagingRelease`
   - `productionRelease`
5. Click **Create**

Repeat steps 4–5 for each flavor you want to build.

#### Why?

BuildKonfig generates environment-specific values (BASE_URL, etc.) at compile time based on the detected flavor. The flavor is detected from the Gradle task name. When you select `developmentRelease`, the task becomes `assembleDevelopmentRelease`, and BuildKonfig correctly uses the development configuration.

If you select just `release`, Gradle runs `assembleRelease` which expands to all three variants, but BuildKonfig only sees the generic task name and falls back to `gradle.properties` for **all** APKs.

#### Fallback: `gradle.properties`

When the flavor cannot be detected from the task name, BuildKonfig uses the value from `gradle.properties`:

```properties
#BuildKonfig flavor (development | staging | production)
#Overridden by product flavors in androidApp; default for IDE/sync
buildkonfig.flavor=production
```

This fallback also applies during **Android Studio sync** (when Gradle syncs the project without a specific build task).

#### CLI Alternative

```bash
# Build each flavor explicitly
./gradlew assembleDevelopmentRelease
./gradlew assembleStagingRelease
./gradlew assembleProductionRelease

# Or build all three in one command
./gradlew assembleDevelopmentRelease assembleStagingRelease assembleProductionRelease
```

## Screenshot Android

| Flavor                               | Development                          | Staging                              | Production                           |
| ------------------------------------ | ------------------------------------ | ------------------------------------ | ------------------------------------ |
| ![](https://i.imgur.com/TCTbcYA.png) | ![](https://i.imgur.com/FhDkDap.png) | ![](https://i.imgur.com/omevy3S.png) | ![](https://i.imgur.com/3CCBmb5.png) |

## Screenshot iOS

| Flavor                               | Development                          | Staging                              | Production                           |
| ------------------------------------ | ------------------------------------ | ------------------------------------ | ------------------------------------ |
| ![](https://i.imgur.com/41TnAwD.png) | ![](https://i.imgur.com/EAWaRhZ.png) | ![](https://i.imgur.com/eeoXw2j.png) | ![](https://i.imgur.com/yQkbW6u.png) |

## List Library

- [BuildKonfig](https://github.com/yshrsmz/BuildKonfig)
