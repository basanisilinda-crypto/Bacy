# DICK SAM — Knox Guard status

A minimal native Android Kotlin + Jetpack Compose app with one screen: Knox Guard status.

## Current behavior
- Shows **NOT VERIFIED** until a supported Samsung-authorized KG status source is integrated.
- Does not display invented LOCKED or ACTIVE results.
- Does not perform or claim a KG release.
- No device dashboard, USB tools, sample records, or unrelated functionality.

## Build
Open the Android project in Android Studio, allow Gradle sync, and build the `app` debug variant.

Package: `com.dicksam`

## Status and release integration
A real LOCKED or ACTIVE result, and any release request, must come from a supported Samsung-authorized service and be verified from its response. The app does not contain a Knox Guard bypass or restriction-circumvention routine.
