# DICK SAM — Knox Guard status

A minimal native Android Kotlin + Jetpack Compose app with one screen: Knox Guard status.

## Current behavior
- Shows **NOT VERIFIED** until a supported Samsung-authorized KG status source is integrated.
- Does not display invented LOCKED or ACTIVE results.
- Does not perform or claim a KG release.
- The **START EXECUTION** button currently reports that no authorized KG service is configured; it does not change device state.
- No device dashboard, USB tools, sample records, or unrelated functionality.

## Build from Android Studio
1. Open this repository in Android Studio.
2. Check out the `dick-sam` branch.
3. Allow Gradle sync to finish. Use JDK 17.
4. Select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. Android Studio creates the debug APK under `app/build/outputs/apk/debug/`.

Project settings:
- Application ID: `com.dicksam`
- Minimum Android version: Android 8.0 (API 26)
- Compile / target SDK: 35
- Java / Kotlin target: 17
- Android Gradle Plugin: 8.7.3
- Kotlin: 2.0.21

## Build from GitHub Actions
1. Open the repository's **Actions** tab.
2. Select the **DICK SAM Android Build** workflow.
3. Open the run for the `dick-sam` branch.
4. Wait for the `android-debug` job to finish successfully.
5. Under **Artifacts**, download `dick-sam-debug-apk` and extract the APK.

### Latest verified build
- Branch: `dick-sam`
- Commit: `ad6f9eb4dbd7a91a6f17624b67f53cc5d2712cca`
- Workflow run: [DICK SAM Android Build — run #7](https://github.com/basanisilinda-crypto/Bacy/actions/runs/47126662819)
- Result: **Success** — JDK setup, Gradle setup, debug APK build, and artifact upload all completed.
- Artifact: `dick-sam-debug-apk` (about 9.05 MB)
- Artifact availability reported by GitHub until 3 March 2027.

## Status and release integration
A real LOCKED or ACTIVE result, and any release request, must come from a supported Samsung-authorized service and be verified from its response. The app does not contain a Knox Guard bypass or restriction-circumvention routine.
