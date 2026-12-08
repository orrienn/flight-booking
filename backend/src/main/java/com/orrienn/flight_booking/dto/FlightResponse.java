package com.orrienn.flight_booking.dto;

import java.time.LocalDateTime;

import com.orrienn.flight_booking.model.Flight;
import com.orrienn.flight_booking.model.FlightType;

public record FlightResponse(
    Long flightId,
    String flightNumber, 
    String departureLocation, 
    String arrivalLocation, 
    LocalDateTime departureTime,
    int durationMinutes, 
    int seatCount, 
    FlightType flightType
) {
    
    public static FlightResponse from(Flight flight) {
        return new FlightResponse(
            flight.getFlightId(),
            flight.getFlightNumber(), 
            flight.getDepartureLocation(), 
            flight.getArrivalLocation(), 
            flight.getDepartureTime(),
            flight.getDurationMinutes(), 
            flight.getSeatCount(), 
            flight.getFlightType());
    }

}
