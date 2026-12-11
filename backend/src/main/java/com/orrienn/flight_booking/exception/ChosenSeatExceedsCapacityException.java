package com.orrienn.flight_booking.exception;

public class ChosenSeatExceedsCapacityException extends ConflictException {
    public ChosenSeatExceedsCapacityException(int chosenSeat, int seatCount) {
        super("Seat number " + chosenSeat + " exceeds the flight's capacity of " + seatCount + " seats.");
    }
}
