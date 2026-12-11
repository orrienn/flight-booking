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

## Requirements

- Java 17 or newer
- Docker (optional, only needed to see confirmation emails)

Maven does not need to be installed, the project includes the Maven Wrapper.

## How to run

### 1. (Optional) Start a local mail server

The application sends confirmation emails via SMTP. For local development it uses Mailpit, a fake SMTP server that catches all emails and shows them in a web UI:

```bash
docker run -d --name mailpit -p 1025:1025 -p 8025:8025 axllent/mailpit
```

Emails can then be viewed at http://localhost:8025.

The application also works without Mailpit. Bookings are still created, and the failed email is only logged.

### 2. Start the application

```bash
cd backend
./mvnw spring-boot:run
```

The API is available at http://localhost:8080.

### Database

The application uses an in-memory H2 database, so **all data is lost on restart**.
The database can be inspected in the H2 console at http://localhost:8080/h2-console:

- JDBC URL: `jdbc:h2:mem:flightdb`
- User: `sa`, password: empty

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/passengers` | List all passengers |
| GET | `/api/passengers/{id}` | Get passenger by id |
| POST | `/api/passengers` | Create passenger |
| PUT | `/api/passengers/{id}` | Update passenger |
| DELETE | `/api/passengers/{id}` | Delete passenger |
| GET | `/api/flights` | List all flights |
| GET | `/api/flights/{id}` | Get flight by id |
| POST | `/api/flights` | Create flight |
| PUT | `/api/flights/{id}` | Update flight |
| DELETE | `/api/flights/{id}` | Delete flight |
| GET | `/api/bookings` | List all bookings |
| GET | `/api/bookings/{id}` | Get booking by id |
| POST | `/api/bookings` | Create booking (sends confirmation email) |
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
  "firstName": "Jan",
  "lastName": "Kowalski",
  "email": "jan@example.com",
  "phoneNumber": "123456789"
}'
```

Book seat 12 on flight 1 for passenger 1:
```bash
curl -X POST localhost:8080/api/bookings -H "Content-Type: application/json" -d '{
  "flightId": 1,
  "passengerId": 1,
  "chosenSeat": 12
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

## Running tests

```bash
cd backend
./mvnw test
```

Unit tests (JUnit 5, Mockito) cover the booking creation logic in `BookingService`:
successful booking with confirmation email, departed flight, seat outside capacity and
seat already booked.