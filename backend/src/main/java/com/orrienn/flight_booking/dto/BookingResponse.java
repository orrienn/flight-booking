package com.orrienn.flight_booking.dto;

import java.time.LocalDateTime;

import com.orrienn.flight_booking.model.Booking;

public record BookingResponse(
    Long bookingId,
    String bookingNumber,
    Long flightId,
    String flightNumber,
    int chosenSeat,
    PassengerResponse passenger,
    LocalDateTime departureTime,
    boolean isDeparted
) {
    public static BookingResponse from(Booking booking) {
        return new BookingResponse(
            booking.getBookingId(), 
            booking.getBookingNumber(),
            booking.getFlight().getFlightId(),
            booking.getFlight().getFlightNumber(),
            booking.getChosenSeat(), 
            PassengerResponse.from(booking.getPassenger()),
            booking.getFlight().getDepartureTime(),
            booking.isDeparted()
        );
    }
}
