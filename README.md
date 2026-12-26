# Shri Laddu Gopal Gosala Android App

Kotlin + Jetpack Compose application for Bilaspur. Exact application ID: `com.laddugopal.gosala`.

## Demo data

The first release is intentionally local and uses Room seed data. OTP codes are demo-only:

- Customer: `1234`
- Admin: `54321`
- Delivery: `67890`

No real payment or certification is claimed.

## Run

Open this repository in Android Studio, sync Gradle, and run the `app` module. Compile/target SDK is 36.

## Stack

- Jetpack Compose and Navigation
- Hilt dependency injection
- Room local database
- StateFlow/MVVM
- DataStore session
- Retrofit/Moshi API placeholders
- Clean repository interfaces and domain booking validation

## Release

Configure signing through `keystore.properties` or environment variables. Run `scripts\build-release.bat` on Windows or `scripts/build-release.sh` from a Unix shell.

The optional Node Twilio webhook remains in `server/twilio_delivery_webhook.js`; credentials must stay on the server and are never shipped in the app.
