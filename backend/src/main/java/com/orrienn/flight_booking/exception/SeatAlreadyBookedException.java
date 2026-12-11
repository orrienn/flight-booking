package com.orrienn.flight_booking.exception;

public class SeatAlreadyBookedException extends ConflictException {
    public SeatAlreadyBookedException(Long flightId, int chosenSeat) {
        super("Seat number " + chosenSeat + " is already booked for flight with id " + flightId);
    }
}
