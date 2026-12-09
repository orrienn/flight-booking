package com.orrienn.flight_booking.exception;

public class ChosenSeatExceedsCapacityException extends ConflictException {
    public ChosenSeatExceedsCapacityException(int chosenSeat, int seatCount) {
        super("Chosen seat of number " + chosenSeat + " exceeds seating capacity of " + seatCount);
    }
}
