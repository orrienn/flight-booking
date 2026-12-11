package com.orrienn.flight_booking.dto;

import jakarta.validation.constraints.*;

public record PassengerRequest(

    @NotBlank(message = "must not be blank")
    @Size(max = 40, message = "must be at most {max} characters")
    String firstName,

    @NotBlank(message = "must not be blank")
    @Size(max = 40, message = "must be at most {max} characters")
    String lastName,

    @NotBlank(message = "must not be blank")
    @Email(message = "must be a well-formed email address")
    @Size(max = 100, message = "must be at most {max} characters")
    String email,

    @NotBlank(message = "must not be blank")
    @Pattern(regexp = "\\d{9}", message = "must consist of exactly 9 digits")
    String phoneNumber
) {

}