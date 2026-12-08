package com.orrienn.flight_booking.exception;

public class CannotReduceSeatCountException extends ConflictException {
    
    public CannotReduceSeatCountException(Long flightId, int newSeatCount) {
        super("Cannot reduce seat count of flight with id " 
                + flightId + " to " + newSeatCount 
                + ", some booked seats are above this number.");
    }

}
