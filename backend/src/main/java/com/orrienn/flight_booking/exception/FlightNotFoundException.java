package com.orrienn.flight_booking.exception;

public class FlightNotFoundException extends NotFoundException {
    
    public FlightNotFoundException(Long flightId) {
        super("Flight with id " + flightId + " not found.");
    }
    
}
