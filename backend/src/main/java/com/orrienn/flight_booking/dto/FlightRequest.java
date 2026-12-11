package com.orrienn.flight_booking.dto;

import java.time.LocalDateTime;
import com.orrienn.flight_booking.model.FlightType;
import jakarta.validation.constraints.*;

public record FlightRequest (

    @NotBlank(message = "must not be blank")
    @Size(max = 100, message = "must be at most {max} characters")
    String flightNumber,

    @NotBlank(message = "must not be blank")
    @Size(max = 100, message = "must be at most {max} characters")
    String departureLocation,

    @NotBlank(message = "must not be blank")
    @Size(max = 100, message = "must be at most {max} characters")
    String arrivalLocation,

    @NotNull(message = "is required")
    @Future(message = "must be in the future")
    LocalDateTime departureTime,

    @NotNull(message = "is required")
    @Positive(message = "must be greater than 0")
    Integer durationMinutes,

    @NotNull(message = "is required")
    @Positive(message = "must be greater than 0")
    Integer seatCount,

    @NotNull(message = "is required")
    FlightType flightType
) {

}
