package com.orrienn.flight_booking.dto;

import jakarta.validation.constraints.*;

public record PassengerRequest(

    @NotBlank
    @Size(max = 40)
    String firstName,

    @NotBlank
    @Size(max = 40)
    String lastName,

    @NotBlank
    @Email
    @Size(max = 100)
    String email,

    @NotBlank
    @Pattern(regexp = "\\d{9}")
    String phoneNumber
) {

}