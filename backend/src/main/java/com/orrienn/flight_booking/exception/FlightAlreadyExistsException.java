package com.orrienn.flight_booking.exception;

public class FlightAlreadyExistsException extends ConflictException {
    
    public FlightAlreadyExistsException(String flightNumber) {
        super("Flight with number " + flightNumber + " already exists.");
    }
    
}
