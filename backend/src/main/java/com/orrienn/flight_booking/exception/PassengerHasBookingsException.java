package com.orrienn.flight_booking.exception;

public class PassengerHasBookingsException extends RuntimeException {
    public PassengerHasBookingsException(Long id) {
        super("Passenger with id " + id + " still has bookings");
    }
}
