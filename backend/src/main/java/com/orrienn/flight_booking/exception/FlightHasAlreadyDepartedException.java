package com.orrienn.flight_booking.exception;

public class FlightHasAlreadyDepartedException extends ConflictException {
    public FlightHasAlreadyDepartedException(Long flightId) {
        super("Flight with id " + flightId + " has already departed.");
    }
}
