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

## Python API

The optional API is in `backend/` and provides real cow availability, atomic
reservations, subscriptions, notification records, OTP demo authentication,
and overbooking protection.

```powershell
cd backend
python -m venv .venv
.\\.venv\\Scripts\\python.exe -m pip install -r requirements.txt
.\\.venv\\Scripts\\python.exe -m uvicorn main:app --host 127.0.0.1 --port 8000
```

Open `http://127.0.0.1:8000/docs` for the API contract.

### Customer selection model

With 30-50 cows, customers browse real remaining litres for each cow and
morning/evening session. A reservation is rejected when the cow has insufficient
capacity. Multiple cows can be assigned to one customer.

### Notifications

The API stores in-app notifications for booking, subscription, packing,
delivery and payment events. Store the Android FCM device token during login.
FCM delivery can be enabled with a Firebase Admin credential; no provider
credential belongs in the Android APK.
