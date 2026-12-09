package com.orrienn.flight_booking.exception;

public class BookingNotFoundException extends NotFoundException {
    public BookingNotFoundException(Long bookingId) {
        super("Booking with id " + bookingId + " not found.");
    }
}
