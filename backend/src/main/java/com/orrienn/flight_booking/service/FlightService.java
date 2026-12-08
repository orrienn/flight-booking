package com.orrienn.flight_booking.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.orrienn.flight_booking.dto.FlightRequest;
import com.orrienn.flight_booking.dto.FlightResponse;
import com.orrienn.flight_booking.exception.CannotReduceSeatCountException;
import com.orrienn.flight_booking.exception.FlightAlreadyExistsException;
import com.orrienn.flight_booking.exception.FlightHasBookingsException;
import com.orrienn.flight_booking.exception.FlightNotFoundException;
import com.orrienn.flight_booking.model.Flight;
import com.orrienn.flight_booking.repository.BookingRepository;
import com.orrienn.flight_booking.repository.FlightRepository;

@Service
public class FlightService {
    
    private final FlightRepository flightRepository;
    private final BookingRepository bookingRepository;

    public FlightService(FlightRepository flightRepository, BookingRepository bookingRepository) {
        this.flightRepository = flightRepository;
        this.bookingRepository = bookingRepository;
    }

    public List<FlightResponse> getAll() {
        return flightRepository.findAll()
                .stream()
                .map(flight -> FlightResponse.from(flight))
                .toList();
    }

    Flight getFlightEntity(Long flightId) {
        return flightRepository.findById(flightId)
                .orElseThrow(() -> new FlightNotFoundException(flightId));
    }

    public FlightResponse getById(Long flightId) {
        return FlightResponse.from(getFlightEntity(flightId));
    }

    public FlightResponse create(FlightRequest request) {
        if(flightRepository.existsByFlightNumber(request.flightNumber())) {
            throw new FlightAlreadyExistsException(request.flightNumber());
        }
        Flight flight = new Flight(
            request.flightNumber(), 
            request.departureLocation(), 
            request.arrivalLocation(), 
            request.departureTime(),
            request.durationMinutes(),
            request.seatCount(),
            request.flightType()
        );
        Flight saved = flightRepository.save(flight);
        return FlightResponse.from(saved);
    }

    @Transactional
    public FlightResponse update(Long flightId, FlightRequest request) {
        Flight flight = getFlightEntity(flightId);
        if(!flight.getFlightNumber().equals(request.flightNumber()) && flightRepository.existsByFlightNumber(request.flightNumber())) {
            throw new FlightAlreadyExistsException(request.flightNumber());
        }
        if(bookingRepository.existsByFlightAndChosenSeatGreaterThan(flight, request.seatCount())) {
            throw new CannotReduceSeatCountException(flight.getFlightId(), request.seatCount());
        }
        flight.setFlightNumber(request.flightNumber());
        flight.setDepartureLocation(request.departureLocation());
        flight.setArrivalLocation(request.arrivalLocation());
        flight.setDepartureTime(request.departureTime());
        flight.setDurationMinutes(request.durationMinutes());
        flight.setSeatCount(request.seatCount());
        flight.setFlightType(request.flightType());
        return FlightResponse.from(flight);
    }

    @Transactional
    public void delete(Long flightId) {
        Flight flight = getFlightEntity(flightId);
        if(bookingRepository.existsByFlight(flight)) {
            throw new FlightHasBookingsException(flightId);
        }
        flightRepository.delete(flight);
    }

}
