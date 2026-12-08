package com.orrienn.flight_booking.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.orrienn.flight_booking.dto.PassengerRequest;
import com.orrienn.flight_booking.dto.PassengerResponse;
import com.orrienn.flight_booking.exception.EmailAlreadyExistsException;
import com.orrienn.flight_booking.exception.PassengerHasBookingsException;
import com.orrienn.flight_booking.exception.PassengerNotFoundException;
import com.orrienn.flight_booking.model.Passenger;
import com.orrienn.flight_booking.repository.BookingRepository;
import com.orrienn.flight_booking.repository.PassengerRepository;

@Service
public class PassengerService {

    private final PassengerRepository passengerRepository;
    private final BookingRepository bookingRepository;

    public PassengerService(PassengerRepository passengerRepository, BookingRepository bookingRepository) {
        this.passengerRepository = passengerRepository;
        this.bookingRepository = bookingRepository;
    }

    public List<PassengerResponse> getAll() {
        return passengerRepository.findAll()
                .stream()
                .map(passenger -> PassengerResponse.from(passenger))
                .toList();
    }

    Passenger getPassengerEntity(Long passengerId) {
        return passengerRepository.findById(passengerId)
                .orElseThrow(() -> new PassengerNotFoundException(passengerId));
    }

    public PassengerResponse getById(Long passengerId) {
        return PassengerResponse.from(getPassengerEntity(passengerId));
    }

    public PassengerResponse create(PassengerRequest request) {
        if(passengerRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException(request.email());
        }
        Passenger passenger = new Passenger(
            request.firstName(), 
            request.lastName(), 
            request.email(), 
            request.phoneNumber()
        );
        Passenger saved = passengerRepository.save(passenger);
        return PassengerResponse.from(saved);
    }

    @Transactional
    public PassengerResponse update(Long passengerId, PassengerRequest request) {
        Passenger passenger = getPassengerEntity(passengerId);
        if(!passenger.getEmail().equals(request.email()) && passengerRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException(request.email());
        }
        passenger.setFirstName(request.firstName());
        passenger.setLastName(request.lastName());
        passenger.setEmail(request.email());
        passenger.setPhoneNumber(request.phoneNumber());
        return PassengerResponse.from(passenger);
    }

    @Transactional
    public void delete(Long passengerId) {
        Passenger passenger = getPassengerEntity(passengerId);
        if(bookingRepository.existsByPassenger(passenger)) {
            throw new PassengerHasBookingsException(passengerId);
        }
        passengerRepository.delete(passenger);
    }

}
