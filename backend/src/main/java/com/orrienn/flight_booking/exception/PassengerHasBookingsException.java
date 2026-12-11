package com.orrienn.flight_booking.exception;

public class PassengerHasBookingsException extends ConflictException {
    public PassengerHasBookingsException(Long id) {
        super("Passenger with id " + id + " still has bookings.");
    }
}
