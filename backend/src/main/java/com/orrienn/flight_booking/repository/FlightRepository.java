package com.orrienn.flight_booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.orrienn.flight_booking.model.Flight;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    
    boolean existsByFlightNumber(String flightNumber);

}
