# DICK SAM — Android foundation

Native Android Kotlin + Jetpack Compose starter. The interface uses graphite, warm silver and restrained typography.

## Scope of this first milestone
- Real local Android device information (manufacturer, model, Android release, security patch).
- USB host device enumeration exposed by Android.
- Honest, explicit KG status: **Not verified** until connected to a real supported status source.
- No mock devices, simulated operation results, admin dashboard or backend credentials.

## Build
Open the `dick-sam` directory in Android Studio, allow Gradle sync, and build the `app` debug variant.

Package: `com.dicksam`

## Important implementation boundary
This foundation does not contain a Knox Guard bypass or restriction-circumvention routine. A real KG status or release workflow must use a supported, authorized integration and be tested against supported Samsung devices. The app must never report success without a verified result.
