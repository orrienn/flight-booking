package com.orrienn.flight_booking.exception;

public class PassengerNotFoundException extends RuntimeException {
    public PassengerNotFoundException(Long passengerId) {
        super("Passenger with id " + passengerId + " not found");
    }
}
