# Flight Booking

A simple REST API for managing flights, passengers and bookings, built with Java Spring Boot.
Supports full CRUD for all three resources, validates seat availability when booking and sends a confirmation email after a booking is created.

## Tech stack

- Java 17, Spring Boot 4
- Spring Web MVC, Spring Data JPA, Bean Validation
- H2 (in-memory database)
- Spring Mail + Mailpit (local SMTP server)
- springdoc-openapi (Swagger UI)
- JUnit 5, Mockito, AssertJ
- Docker, Docker Compose

## How to run

### Option A: Docker Compose (recommended)

Requires only Docker. Starts the application together with Mailpit, a local mail server that catches confirmation emails:

```bash
docker compose up --build
```

The first build takes a few minutes, because Maven downloads all dependencies inside the container.

### Option B: Locally with Maven

Requires Java 17 or newer. Maven does not need to be installed, the project includes the Maven Wrapper.

```bash
cd backend
./mvnw spring-boot:run
```

To see confirmation emails, start Mailpit separately:

```bash
docker run -d --name mailpit -p 1025:1025 -p 8025:8025 axllent/mailpit
```

The application also works without Mailpit. Bookings are still created, and the failed email is only logged.

### Useful URLs

| What | URL |
|---|---|
| REST API | http://localhost:8080/api |
| Swagger UI (interactive API docs) | http://localhost:8080/swagger-ui.html |
| Mailpit (received emails) | http://localhost:8025 |
| H2 console | http://localhost:8080/h2-console |

H2 console login: JDBC URL `jdbc:h2:mem:flightdb`, user `sa`, empty password.

### Database and demo data

The application uses an in-memory H2 database, so **all data is reset on every restart**.
On startup it is filled with demo data:

| Flights | Passengers | Bookings |
|---|---|---|
| 1 – L1234 Warszawa → Londyn | 1 – Jan Kowalski | DEMO01 – flight 1, seat 12, Jan Kowalski |
| 2 – L4004 Warszawa → Barcelona | 2 – Anna Nowak | DEMO02 – flight 1, seat 13, Anna Nowak |
| 3 – L7777 Oslo → Warszawa | 3 – Piotr Wiśniewski | DEMO03 – flight 2, seat 7, Piotr Wiśniewski |

Flight departure times are set relative to the application start, so they are always in the future.

## API endpoints

### Flights

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/flights` | List all flights |
| GET | `/api/flights/{id}` | Get flight by id |
| POST | `/api/flights` | Create flight |
| PUT | `/api/flights/{id}` | Update flight |
| DELETE | `/api/flights/{id}` | Delete flight (only without bookings) |

### Passengers

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/passengers` | List all passengers |
| GET | `/api/passengers/{id}` | Get passenger by id |
| POST | `/api/passengers` | Create passenger |
| PUT | `/api/passengers/{id}` | Update passenger |
| DELETE | `/api/passengers/{id}` | Delete passenger (only without bookings) |

### Bookings

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/bookings` | List all bookings |
| GET | `/api/bookings/{id}` | Get booking by id |
| POST | `/api/bookings` | Create booking and send confirmation email |
| PUT | `/api/bookings/{id}` | Update booking |
| DELETE | `/api/bookings/{id}` | Cancel booking |

### Error responses

| Status | When |
|---|---|
| 400 Bad Request | Invalid input data or malformed JSON |
| 404 Not Found | Resource with given id does not exist |
| 409 Conflict | Operation conflicts with existing data (e.g. seat already booked) |

Validation errors include details for each invalid field:

```json
{
  "status": 400,
  "title": "Bad Request",
  "detail": "Validation failed.",
  "errors": {
    "email": "must be a well-formed email address",
    "seatCount": "must be greater than 0"
  }
}
```

## Example requests

All endpoints can also be tried directly in Swagger UI.

Book seat 5 on flight 3 for passenger 1 (a confirmation email appears in Mailpit):
```bash
curl -X POST localhost:8080/api/bookings -H "Content-Type: application/json" -d '{
  "flightId": 3,
  "passengerId": 1,
  "chosenSeat": 5
}'
```

Try to book an already taken seat (returns 409):
```bash
curl -X POST localhost:8080/api/bookings -H "Content-Type: application/json" -d '{
  "flightId": 1,
  "passengerId": 3,
  "chosenSeat": 12
}'
```

Create a flight:
```bash
curl -X POST localhost:8080/api/flights -H "Content-Type: application/json" -d '{
  "flightNumber": "LO281",
  "departureLocation": "Warsaw",
  "arrivalLocation": "London",
  "departureTime": "2027-03-15T10:30:00",
  "durationMinutes": 150,
  "seatCount": 180,
  "flightType": "ONE_WAY"
}'
```

Create a passenger:
```bash
curl -X POST localhost:8080/api/passengers -H "Content-Type: application/json" -d '{
  "firstName": "Maria",
  "lastName": "Zielińska",
  "email": "maria.zielinska@example.com",
  "phoneNumber": "123456789"
}'
```

Field formats:
- `departureTime`: `yyyy-MM-ddTHH:mm:ss`, must be in the future
- `flightType`: `ONE_WAY` or `ROUND_TRIP`
- `phoneNumber`: exactly 9 digits

## Design decisions

- **Seats are numbered 1..seatCount.** The task does not specify cabin layouts, so a flight only stores its number of seats.
- **"Has the flight departed" is calculated, not stored.** It is derived from the flight's departure time, so it can never get out of date.
- **Bookings reference flights and passengers** instead of copying their data. Booking responses still include the passenger's details and the flight number, as required.
- **Seat availability is checked in the service and enforced by the database** (unique constraint on flight + seat), which also covers two simultaneous requests.
- **Booking numbers** are random 6-character codes (uppercase letters and digits), regenerated on collision.
- **Deleting a flight or passenger that has bookings is blocked** (409). Bookings have to be cancelled first, so nothing is deleted silently.
- **A flight's seat count cannot be reduced below an already booked seat.**
- **Bookings for departed flights cannot be created, modified or cancelled.**
- **Updating a booking may change the flight, passenger and seat**, since the task does not restrict what can be modified.
- **Passenger email and flight number must be unique.**
- **A failed confirmation email does not cancel the booking.** The booking is the main value for the customer; the email error is logged instead.
- **Seat number above the flight's capacity returns 409**, the same as other booking rule violations.
- **The H2 console accepts remote connections** (`spring.h2.console.settings.web-allow-others=true`), so it can be opened from the browser when the app runs in Docker. This is meant for local development only. In production the console should be disabled, as it gives full access to the database.

## Running tests

```bash
cd backend
./mvnw test
```

Unit tests (JUnit 5, Mockito) cover the booking creation logic in `BookingService`:
successful booking with confirmation email, departed flight, seat outside capacity and
seat already booked.