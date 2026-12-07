package com.orrienn.flight_booking.repository;

import org.springframework.data.jpa.repository;
import com.orrienn.flight_booking.model.Flight.java;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    
}
