# Booking Management - Spring Boot Application
## Package: com.klef.fsad.exam | DB: fsadexam

---

## Project Structure

```
src/main/java/com/klef/fsad/exam/
├── BookingApplication.java        ← Main entry point
├── model/
│   └── Booking.java               ← Entity class
├── repository/
│   └── BookingRepository.java     ← JPA Repository
├── service/
│   └── BookingService.java        ← Business logic
└── controller/
    └── BookingController.java     ← REST endpoints

src/main/resources/
└── application.properties         ← DB config (fsadexam)
```

---

## Booking Entity Fields

| Field         | Type      | Notes                          |
|---------------|-----------|--------------------------------|
| bookingId     | int       | Manual, NOT NULL, Primary Key  |
| name          | String    | Customer / Booking name        |
| date          | LocalDate | Booking date                   |
| status        | String    | e.g. Confirmed / Cancelled     |
| customerEmail | String    | Email address                  |
| customerPhone | String    | Phone number                   |
| roomType      | String    | e.g. Single / Double / Suite   |
| totalAmount   | double    | Booking amount                 |

---

## API Endpoints

| Method | URL                                | Description          |
|--------|------------------------------------|----------------------|
| POST   | /api/bookings/add                  | Add a new booking    |
| DELETE | /api/bookings/delete/{bookingId}   | Delete a booking     |
| GET    | /api/bookings/all                  | Get all bookings     |
| GET    | /api/bookings/{bookingId}          | Get booking by ID    |

---

## Postman Testing Guide

### 1. POST - Add Booking
- **URL:** `http://localhost:8080/api/bookings/add`
- **Method:** POST
- **Headers:** `Content-Type: application/json`
- **Body (raw JSON):**
```json
{
  "bookingId": 201,
  "name": "Ravi Kumar",
  "date": "2024-03-15",
  "status": "Confirmed",
  "customerEmail": "ravi@example.com",
  "customerPhone": "9876543210",
  "roomType": "Double",
  "totalAmount": 4500.00
}
```
- **Expected Response:** `201 Created` with saved booking object

---

### 2. DELETE - Delete Booking
- **URL:** `http://localhost:8080/api/bookings/delete/201`
- **Method:** DELETE
- **Expected Response:** `200 OK`
```
Booking with ID 201 deleted successfully.
```

---

## Setup Instructions

1. Create MySQL database:
   ```sql
   CREATE DATABASE fsadexam;
   ```

2. Update `application.properties` with your MySQL username/password.

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

4. Test using Postman with the endpoints above.

---

## Important Notes
- `bookingId` MUST be provided manually in the POST request body.
- `bookingId` must NOT be zero or null.
- Duplicate `bookingId` values will be rejected with a 400 error.
- DELETE returns 404 if the booking ID does not exist.
