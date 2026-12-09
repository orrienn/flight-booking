package com.orrienn.flight_booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.orrienn.flight_booking.model.Booking;
import com.orrienn.flight_booking.model.Flight;
import com.orrienn.flight_booking.model.Passenger;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    boolean existsByPassenger(Passenger passenger);
    boolean existsByFlight(Flight flight);
    boolean existsByFlightAndChosenSeat(Flight flight, int chosenSeat);
    boolean existsByFlightAndChosenSeatAndBookingIdNot(Flight flight, int chosenSeat, Long bookingId);
    boolean existsByFlightAndChosenSeatGreaterThan(Flight flight, int newSeatCount);
    boolean existsByBookingNumber(String bookingNumber);

}