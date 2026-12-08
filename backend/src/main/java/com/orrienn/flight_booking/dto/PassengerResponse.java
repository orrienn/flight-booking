package com.orrienn.flight_booking.dto;

import com.orrienn.flight_booking.model.Passenger;

public record PassengerResponse(Long passengerId, String firstName, String lastName, String email, String phoneNumber) {
    
    public static PassengerResponse from(Passenger passenger) {
        return new PassengerResponse(
            passenger.getPassengerId(), 
            passenger.getFirstName(), 
            passenger.getLastName(), 
            passenger.getEmail(), 
            passenger.getPhoneNumber());
    }

}
