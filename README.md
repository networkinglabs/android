# Simple Android Login Demo

This repository contains a small Android Java app demonstrating a simple
Register -> Login -> Home flow using:

- Java
- XML layouts (LinearLayout)
- EditText, TextView, Button
- Toast, Intent, SharedPreferences

IMPORTANT: This is an exam/learning app. Passwords are stored in plain text
in SharedPreferences for demonstration only. Do NOT use this pattern in
production.

## Project structure

- `app/src/main/java/com/example/preparation/` — Activities (`MainActivity`, `LoginActivity`, `HomeActivity`)
- `app/src/main/res/layout/` — Layout XML files (`activity_main.xml`, `activity_login.xml`, `activity_home.xml`)

## Build

Requires Android SDK and a proper development environment (Android Studio or command-line SDK tools).

Build the debug APK from the project root:

```bash
./gradlew :app:assembleDebug
```

Install to a connected device or emulator:

```bash
./gradlew :app:installDebug
```

Or open the project in Android Studio and click Run.

## Quick usage
1. Launch app — the Register screen appears.
2. Enter Name, Email, Password and tap REGISTER.
3. On the Login screen, enter the same Email and Password and tap LOGIN.
4. On success, Home screen shows "Welcome <Name>!".

## CI
A GitHub Actions workflow is provided to build the project on push or PR.

## Notes & improvements
- Move strings to `strings.xml` for localization.
- Use `EncryptedSharedPreferences` or proper authentication for real apps.
- Add input validation and error handling.

