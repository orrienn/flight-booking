package com.orrienn.flight_booking.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.orrienn.flight_booking.dto.BookingRequest;
import com.orrienn.flight_booking.dto.BookingResponse;
import com.orrienn.flight_booking.exception.BookingNotFoundException;
import com.orrienn.flight_booking.exception.ChosenSeatExceedsCapacityException;
import com.orrienn.flight_booking.exception.FlightHasAlreadyDepartedException;
import com.orrienn.flight_booking.exception.SeatAlreadyBookedException;
import com.orrienn.flight_booking.model.Booking;
import com.orrienn.flight_booking.model.Flight;
import com.orrienn.flight_booking.model.Passenger;
import com.orrienn.flight_booking.repository.BookingRepository;

@Service
public class BookingService {
    
    private final BookingRepository bookingRepository;
    private final PassengerService passengerService;
    private final FlightService flightService;
    private final EmailService emailService;
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public BookingService(
        BookingRepository bookingRepository, 
        PassengerService passengerService,
        FlightService flightService,
        EmailService emailService
    ) {
        this.bookingRepository = bookingRepository;
        this.passengerService = passengerService;
        this.flightService = flightService;
        this.emailService = emailService;
    }

    private String generateBookingNumber() {
        
        StringBuilder sb;
        do {
            sb = new StringBuilder(6);
            for(int i = 0; i < 6; i++) {
                sb.append(ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length())));
            }
        }
        while(bookingRepository.existsByBookingNumber(sb.toString()));
        
        return sb.toString();
    }

    public List<BookingResponse> getAll() {
        return bookingRepository.findAll()
                .stream()
                .map(booking -> BookingResponse.from(booking))
                .toList();
    }

    Booking getBookingEntity(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException(bookingId)); 
    }

    public BookingResponse getById(Long bookingId) {
        return BookingResponse.from(getBookingEntity(bookingId));
    }

    private void validateBooking(Flight flight, BookingRequest request) {
        if(flight.getDepartureTime().isBefore(LocalDateTime.now())) {
            throw new FlightHasAlreadyDepartedException(flight.getFlightId());
        }
        if(request.chosenSeat() > flight.getSeatCount()) {
            throw new ChosenSeatExceedsCapacityException(request.chosenSeat(), flight.getSeatCount());
        }
    }

    public BookingResponse create(BookingRequest request) {
        Flight flight = flightService.getFlightEntity(request.flightId());
        Passenger passenger = passengerService.getPassengerEntity(request.passengerId());

        validateBooking(flight, request);
        if(bookingRepository.existsByFlightAndChosenSeat(flight, request.chosenSeat())) {
            throw new SeatAlreadyBookedException(request.flightId(), request.chosenSeat());
        }
        
        Booking booking = new Booking(generateBookingNumber(), flight, passenger, request.chosenSeat());
        Booking saved = bookingRepository.save(booking);

        emailService.sendBookingConfirmation(saved);

        return BookingResponse.from(saved);
    }

    @Transactional
    public BookingResponse update(Long bookingId, BookingRequest request) {
        Booking booking = getBookingEntity(bookingId);
        Flight flight = flightService.getFlightEntity(request.flightId());
        Passenger passenger = passengerService.getPassengerEntity(request.passengerId());
        
        if(booking.getFlight().hasDeparted()) {
            throw new FlightHasAlreadyDepartedException(booking.getFlight().getFlightId());
        }

        validateBooking(flight, request);

        if(bookingRepository.existsByFlightAndChosenSeatAndBookingIdNot(flight, request.chosenSeat(), booking.getBookingId())) {
            throw new SeatAlreadyBookedException(request.flightId(), request.chosenSeat());
        }
        

        booking.setPassenger(passenger);
        booking.setFlight(flight);
        booking.setChosenSeat(request.chosenSeat());

        return BookingResponse.from(booking);
    }

    @Transactional
    public void delete(Long bookingId) {
        Booking booking = getBookingEntity(bookingId);

        if(booking.getFlight().hasDeparted()) {
            throw new FlightHasAlreadyDepartedException(booking.getFlight().getFlightId());
        }

        bookingRepository.delete(booking);
    }

}
