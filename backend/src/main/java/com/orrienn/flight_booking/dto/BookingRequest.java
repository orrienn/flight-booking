package com.orrienn.flight_booking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BookingRequest (
    
    @NotNull
    Long flightId,

    @NotNull
    Long passengerId,

    @NotNull
    @Positive
    Integer chosenSeat

) {

}
