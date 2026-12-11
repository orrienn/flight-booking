package com.orrienn.flight_booking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BookingRequest (
    
    @NotNull(message = "is required")
    Long flightId,

    @NotNull(message = "is required")
    Long passengerId,

    @NotNull(message = "is required")
    @Positive(message = "must be greater than 0")
    Integer chosenSeat

) {

}
