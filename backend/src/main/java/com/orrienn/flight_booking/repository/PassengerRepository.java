package com.orrienn.flight_booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.orrienn.flight_booking.model.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {
    
    boolean existsByEmail(String email);

}