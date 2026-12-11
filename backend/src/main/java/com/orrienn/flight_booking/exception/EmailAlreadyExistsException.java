package com.orrienn.flight_booking.exception;

public class EmailAlreadyExistsException extends ConflictException {

    public EmailAlreadyExistsException(String email) {
        super("Passenger with email " + email + " already exists.");
    }

}
