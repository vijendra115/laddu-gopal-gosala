# Gosala Python API

The FastAPI service is an initial local API for:

- 30-50 seeded cows
- Cow and breed browsing
- Morning/evening availability
- Atomic capacity-checked reservations
- Daily, alternate-day and weekly subscriptions
- In-app notification records
- Delivery confirmation notifications
- Demo OTP roles

Run:

```powershell
python -m venv .venv
.\\.venv\\Scripts\\python.exe -m pip install -r requirements.txt
.\\.venv\\Scripts\\python.exe -m uvicorn main:app --host 0.0.0.0 --port 8000
```

API documentation: `http://localhost:8000/docs`
