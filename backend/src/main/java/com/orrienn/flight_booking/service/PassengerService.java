package com.orrienn.flight_booking.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.orrienn.flight_booking.dto.PassengerRequest;
import com.orrienn.flight_booking.dto.PassengerResponse;
import com.orrienn.flight_booking.exception.EmailAlreadyExistsException;
import com.orrienn.flight_booking.exception.PassengerNotFoundException;
import com.orrienn.flight_booking.model.Passenger;
import com.orrienn.flight_booking.repository.PassengerRepository;

@Service
public class PassengerService {

    private final PassengerRepository passengerRepository;

    public PassengerService(PassengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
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

}
