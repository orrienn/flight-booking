package com.orrienn.flight_booking.dto;

import java.time.LocalDateTime;
import com.orrienn.flight_booking.model.FlightType;
import jakarta.validation.constraints.*;

public record FlightRequest (

    @NotBlank
    @Size(max = 100)
    String flightNumber,

    @NotBlank
    @Size(max = 100)
    String departureLocation,

    @NotBlank
    @Size(max = 100)
    String arrivalLocation,

    @NotNull
    @Future
    LocalDateTime departureTime,

    @Positive
    int durationMinutes,

    @Positive
    int seatCount,

    @NotNull
    FlightType flightType
) {

}
