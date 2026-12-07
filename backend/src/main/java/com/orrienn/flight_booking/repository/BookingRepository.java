package com.orrienn.flight_booking.repository;

import org.springframework.data.jpa.repository;
import com.orrienn.flight_booking.model.Booking.java;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    
}