package com.orrienn.flight_booking.repository;

import org.springframework.data.jpa.repository;
import com.orrienn.flight_booking.model.Passenger.java;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {
    
}