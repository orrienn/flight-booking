INSERT INTO flights (flight_number, departure_location, arrival_location, departure_time, duration_minutes, seat_count, flight_type)
VALUES ('L1234', 'Warszawa', 'Londyn', DATEADD('DAY', 30, CURRENT_TIMESTAMP), 150, 180, 'ONE_WAY');

INSERT INTO flights (flight_number, departure_location, arrival_location, departure_time, duration_minutes, seat_count, flight_type)
VALUES ('L4004', 'Warszawa', 'Barcelona', DATEADD('DAY', 15, CURRENT_TIMESTAMP), 200, 100, 'ROUND_TRIP');

INSERT INTO flights (flight_number, departure_location, arrival_location, departure_time, duration_minutes, seat_count, flight_type)
VALUES ('L7777', 'Oslo', 'Warszawa', DATEADD('DAY', 10, CURRENT_TIMESTAMP), 110, 150, 'ONE_WAY');

INSERT INTO passengers (first_name, last_name, email, phone_number)
VALUES ('Jan', 'Kowalski', 'jan.kowalski@example.com', '501234567');

INSERT INTO passengers (first_name, last_name, email, phone_number)
VALUES ('Anna', 'Nowak', 'anna.nowak@example.com', '602345678');

INSERT INTO passengers (first_name, last_name, email, phone_number)
VALUES ('Piotr', 'Wiśniewski', 'piotr.wisniewski@example.com', '703456789');

INSERT INTO bookings (booking_number, flight_id, passenger_id, chosen_seat)
VALUES ('DEMO01', 1, 1, 12);

INSERT INTO bookings (booking_number, flight_id, passenger_id, chosen_seat)
VALUES ('DEMO02', 1, 2, 13);

INSERT INTO bookings (booking_number, flight_id, passenger_id, chosen_seat)
VALUES ('DEMO03', 2, 3, 7);