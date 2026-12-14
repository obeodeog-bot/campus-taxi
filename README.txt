CampusTaxi / 5946204 Jung HyoIm

Tested Environment
- Device / Emulator: Android Emulator (Pixel API 37)
- Android SDK / Target API:** Android SDK 35
- Build Tools: Gradle 8.9, Android Gradle Plugin 8.7.2, Kotlin 1.9.24

Firebase Setup Notes
1. Create a Firebase project and enable Authentication (Email/Password) and Realtime Database.
2. Copy `firebase.properties.example` to `firebase.properties` at the project root and fill in your Firebase project values
3. Place your project's `google-services.json` under `app/`.
4. Publish the provided `database.rules.json` to Firebase Realtime Database so that trip and cancellation records are scoped by authenticated user UID.
5. Sync Gradle and rebuild the debug APK (`.\gradlew.bat assembleDebug`).

Remaining Issues
- X. All unit tests (`DomainTest`) and end-to-end booking, dispatch simulation, payment simulation, cancellation, offline reconciliation, and account switching checks passed.

Video Link
https://drive.google.com/file/d/1fyciKDF3js7kIbj2amhghF8UU7DJ08UQ/view?usp=sharing
