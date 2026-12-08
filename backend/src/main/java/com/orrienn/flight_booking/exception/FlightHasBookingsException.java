package com.orrienn.flight_booking.exception;

public class FlightHasBookingsException extends ConflictException {
    
    public FlightHasBookingsException(Long flightId) {
        super("Flight with id " + flightId + " still has bookings.");
    }

}
