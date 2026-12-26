import os
import sqlite3
import secrets
from contextlib import contextmanager
from datetime import date
from typing import Optional

from fastapi import FastAPI, HTTPException, Header
from pydantic import BaseModel, Field

DB_PATH = os.getenv("GOSALA_DB_PATH", "gosala.db")

app = FastAPI(
    title="Shri Laddu Gopal Gosala API",
    version="1.0.0",
    description="Local-first API for cows, reservations, subscriptions and delivery notifications.",
)


@contextmanager
def db():
    connection = sqlite3.connect(DB_PATH)
    connection.row_factory = sqlite3.Row
    connection.execute("PRAGMA foreign_keys = ON")
    try:
        yield connection
    finally:
        connection.close()


def init_db():
    with db() as con:
        con.executescript(
            """
            CREATE TABLE IF NOT EXISTS cows (
                id TEXT PRIMARY KEY,
                name TEXT NOT NULL,
                breed TEXT NOT NULL,
                capacity_liters INTEGER NOT NULL CHECK (capacity_liters >= 0),
                price_per_liter INTEGER NOT NULL CHECK (price_per_liter >= 0),
                available INTEGER NOT NULL DEFAULT 1
            );
            CREATE TABLE IF NOT EXISTS users (
                id TEXT PRIMARY KEY,
                phone TEXT UNIQUE NOT NULL,
                name TEXT,
                role TEXT NOT NULL,
                fcm_token TEXT
            );
            CREATE TABLE IF NOT EXISTS reservations (
                id TEXT PRIMARY KEY,
                customer_id TEXT NOT NULL,
                cow_id TEXT NOT NULL,
                delivery_date TEXT NOT NULL,
                session TEXT NOT NULL,
                liters REAL NOT NULL CHECK (liters > 0),
                status TEXT NOT NULL DEFAULT 'CONFIRMED',
                hold_expires_at TEXT,
                UNIQUE(customer_id, cow_id, delivery_date, session),
                FOREIGN KEY(customer_id) REFERENCES users(id),
                FOREIGN KEY(cow_id) REFERENCES cows(id)
            );
            CREATE TABLE IF NOT EXISTS subscriptions (
                id TEXT PRIMARY KEY,
                customer_id TEXT NOT NULL,
                cow_id TEXT NOT NULL,
                liters REAL NOT NULL CHECK (liters > 0),
                session TEXT NOT NULL,
                schedule TEXT NOT NULL,
                start_date TEXT NOT NULL,
                active INTEGER NOT NULL DEFAULT 1,
                FOREIGN KEY(customer_id) REFERENCES users(id),
                FOREIGN KEY(cow_id) REFERENCES cows(id)
            );
            CREATE TABLE IF NOT EXISTS deliveries (
                id TEXT PRIMARY KEY,
                reservation_id TEXT NOT NULL,
                status TEXT NOT NULL,
                address TEXT NOT NULL,
                failed_reason TEXT,
                delivered_at TEXT,
                FOREIGN KEY(reservation_id) REFERENCES reservations(id)
            );
            CREATE TABLE IF NOT EXISTS notifications (
                id TEXT PRIMARY KEY,
                recipient_id TEXT NOT NULL,
                title TEXT NOT NULL,
                body TEXT NOT NULL,
                type TEXT NOT NULL,
                read INTEGER NOT NULL DEFAULT 0,
                created_at TEXT NOT NULL
            );
            """
        )
        count = con.execute("SELECT COUNT(*) FROM cows").fetchone()[0]
        if count == 0:
            names = [
                "Ganga", "Kamdhenu", "Gauri", "Lakshmi", "Radha", "Tulsi", "Anandi",
                "Meera", "Saraswati", "Kaveri", "Yamuna", "Durga", "Bhavya", "Mukti",
                "Lalita", "Savita", "Asha", "Chandrika", "Kaushalya", "Padma", "Sita",
                "Mohana", "Vaidehi", "Krishnaa", "Rukmini", "Janki", "Gangotri",
                "Shakti", "Vrinda", "Kanchan", "Hiranya", "Bhoomi", "Dhanalakshmi",
                "Parvati", "Amba", "Shyama", "Rani", "Madhavi"
            ]
            for index, name in enumerate(names, start=1):
                breed = ("Gir", "Sahiwal", "Tharparkar")[index % 3]
                capacity = 7 + index % 6
                price = 85 + (index % 4) * 5
                con.execute(
                    "INSERT INTO cows VALUES (?, ?, ?, ?, ?, 1)",
                    (f"cow-{index}", name, breed, capacity, price),
                )
        con.commit()


init_db()


class OtpRequest(BaseModel):
    phone: str = Field(min_length=10, max_length=15)


class OtpVerify(BaseModel):
    phone: str
    otp: str
    fcm_token: Optional[str] = None


class ReservationRequest(BaseModel):
    cow_id: str
    delivery_date: str
    session: str = Field(pattern="^(MORNING|EVENING)$")
    liters: float = Field(gt=0, le=20)
    address: str = Field(min_length=10)


class SubscriptionRequest(BaseModel):
    cow_id: str
    liters: float = Field(gt=0, le=20)
    session: str = Field(pattern="^(MORNING|EVENING)$")
    schedule: str = Field(pattern="^(DAILY|ALTERNATE|WEEKLY)$")
    start_date: str


class DeviceToken(BaseModel):
    fcm_token: str


@app.get("/health")
def health():
    return {"status": "ok"}


@app.get("/cows")
def cows(date_from: str = date.today().isoformat(), session: str = "MORNING"):
    if session not in ("MORNING", "EVENING"):
        raise HTTPException(400, "session must be MORNING or EVENING")
    with db() as con:
        rows = con.execute(
            """
            SELECT c.*,
                   c.capacity_liters - COALESCE((
                     SELECT SUM(r.liters) FROM reservations r
                     WHERE r.cow_id=c.id AND r.delivery_date=? AND r.session=? AND r.status!='CANCELLED'
                   ), 0) AS available_liters
            FROM cows c
            WHERE c.available=1
            ORDER BY c.breed, c.name
            """,
            (date_from, session),
        ).fetchall()
        return [dict(row) | {"available_liters": max(0, row["available_liters"]) } for row in rows]


@app.post("/auth/otp")
def send_otp(request: OtpRequest):
    # Demo only. In production use an SMS provider and signed/expiring OTP records.
    return {"sent": True, "demo_otp": "1234"}


@app.post("/auth/verify")
def verify_otp(request: OtpVerify):
    if request.otp not in ("1234", "54321", "67890"):
        raise HTTPException(401, "Invalid OTP")
    role = "customer" if request.otp == "1234" else "admin" if request.otp == "54321" else "delivery"
    customer_id = "customer-" + secrets.token_hex(6)
    with db() as con:
        existing = con.execute("SELECT id FROM users WHERE phone=?", (request.phone,)).fetchone()
        if existing:
            customer_id = existing["id"]
        else:
            con.execute(
                "INSERT INTO users(id, phone, role, fcm_token) VALUES (?, ?, ?, ?)",
                (customer_id, request.phone, role, request.fcm_token),
            )
        con.commit()
    return {"token": secrets.token_urlsafe(32), "role": role, "customer_id": customer_id}


@app.post("/reservations")
def reserve(request: ReservationRequest, x_customer_id: str = Header(...)):
    with db() as con:
        con.execute("BEGIN IMMEDIATE")
        cow = con.execute(
            "SELECT * FROM cows WHERE id=? AND available=1", (request.cow_id,)
        ).fetchone()
        if not cow:
            con.rollback()
            raise HTTPException(404, "Cow is unavailable")
        booked = con.execute(
            """
            SELECT COALESCE(SUM(liters),0) FROM reservations
            WHERE cow_id=? AND delivery_date=? AND session=? AND status!='CANCELLED'
            """,
            (request.cow_id, request.delivery_date, request.session),
        ).fetchone()[0]
        available = cow["capacity_liters"] - booked
        if request.liters > available:
            con.rollback()
            raise HTTPException(409, f"Only {available:g} litres are available")
        reservation_id = "res-" + secrets.token_hex(8)
        con.execute(
            """
            INSERT INTO reservations(id, customer_id, cow_id, delivery_date, session, liters, status)
            VALUES (?, ?, ?, ?, ?, ?, 'CONFIRMED')
            """,
            (reservation_id, x_customer_id, request.cow_id, request.delivery_date, request.session, request.liters),
        )
        notification_id = "not-" + secrets.token_hex(8)
        con.execute(
            "INSERT INTO notifications VALUES (?, ?, ?, ?, ?, 0, ?)",
            (notification_id, x_customer_id, "Booking confirmed",
             f"{request.liters:g} litre {request.session.lower()} milk reserved from {cow['name']}.",
             "BOOKING_CONFIRMED", date.today().isoformat()),
        )
        con.commit()
    return {"id": reservation_id, "status": "CONFIRMED", "cow": cow["name"]}


@app.post("/subscriptions")
def subscribe(request: SubscriptionRequest, x_customer_id: str = Header(...)):
    subscription_id = "sub-" + secrets.token_hex(8)
    with db() as con:
        cow = con.execute("SELECT name FROM cows WHERE id=? AND available=1", (request.cow_id,)).fetchone()
        if not cow:
            raise HTTPException(404, "Cow is unavailable")
        con.execute(
            """
            INSERT INTO subscriptions(id, customer_id, cow_id, liters, session, schedule, start_date)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """,
            (subscription_id, x_customer_id, request.cow_id, request.liters, request.session,
             request.schedule, request.start_date),
        )
        con.commit()
    return {"id": subscription_id, "status": "ACTIVE", "cow": cow["name"]}


@app.get("/notifications/{customer_id}")
def notifications(customer_id: str):
    with db() as con:
        rows = con.execute(
            "SELECT * FROM notifications WHERE recipient_id=? ORDER BY created_at DESC, id DESC",
            (customer_id,),
        ).fetchall()
        return [dict(row) for row in rows]


@app.post("/deliveries/{delivery_id}/confirm")
def confirm_delivery(delivery_id: str, x_customer_id: str = Header(...)):
    with db() as con:
        delivery = con.execute(
            "SELECT * FROM deliveries WHERE id=?", (delivery_id,)
        ).fetchone()
        if not delivery:
            raise HTTPException(404, "Delivery not found")
        con.execute(
            "UPDATE deliveries SET status='DELIVERED', delivered_at=? WHERE id=?",
            (date.today().isoformat(), delivery_id),
        )
        reservation = con.execute(
            "SELECT customer_id FROM reservations WHERE id=?", (delivery["reservation_id"],)
        ).fetchone()
        if reservation:
            con.execute(
                "INSERT INTO notifications VALUES (?, ?, ?, ?, ?, 0, ?)",
                ("not-" + secrets.token_hex(8), reservation["customer_id"],
                 "Milk delivered", "Your fresh milk delivery has been completed.",
                 "DELIVERY_COMPLETED", date.today().isoformat()),
            )
        con.commit()
    return {"status": "DELIVERED"}
