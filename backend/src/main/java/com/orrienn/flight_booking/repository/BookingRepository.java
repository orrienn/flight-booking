package com.orrienn.flight_booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.orrienn.flight_booking.model.Booking;
import com.orrienn.flight_booking.model.Passenger;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    boolean existsByPassenger(Passenger passenger);

}