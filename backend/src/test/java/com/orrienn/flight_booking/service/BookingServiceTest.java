package com.orrienn.flight_booking.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.*;

import com.orrienn.flight_booking.dto.BookingRequest;
import com.orrienn.flight_booking.dto.BookingResponse;
import com.orrienn.flight_booking.exception.FlightHasAlreadyDepartedException;
import com.orrienn.flight_booking.model.Booking;
import com.orrienn.flight_booking.model.Flight;
import com.orrienn.flight_booking.model.FlightType;
import com.orrienn.flight_booking.model.Passenger;
import com.orrienn.flight_booking.repository.BookingRepository;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {
    
    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private PassengerService passengerService;

    @Mock
    private FlightService flightService;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void shouldCreateBookingAndSendEmail() {

        Flight flight = new Flight("L1234", "Warszawa", "Londyn",
                LocalDateTime.now().plusDays(10), 150, 180, FlightType.ONE_WAY);
        Passenger passenger = new Passenger("Jan", "Kowalski", "jan@example.com", "123456789");
        BookingRequest request = new BookingRequest(1L, 1L, 10);

        when(flightService.getFlightEntity(1L)).thenReturn(flight);
        when(passengerService.getPassengerEntity(1L)).thenReturn(passenger);
        when(bookingRepository.save(any(Booking.class))).thenAnswer(inv -> inv.getArgument(0));

        BookingResponse response = bookingService.create(request);

        assertThat(response.flightNumber()).isEqualTo("L1234");
        assertThat(response.chosenSeat()).isEqualTo(10);
        assertThat(response.bookingNumber()).hasSize(6);

        verify(bookingRepository).save(any(Booking.class));
        verify(emailService).sendBookingConfirmation(any(Booking.class));

    }

    @Test
    void shouldThrowWhenFlightHasAlreadyDeparted() {
        Flight flight = new Flight("L1234", "Warszawa", "Londyn",
                LocalDateTime.now().minusDays(10), 150, 180, FlightType.ONE_WAY);
        Passenger passenger = new Passenger("Jan", "Kowalski", "jan@example.com", "123456789");
        BookingRequest request = new BookingRequest(1L, 1L, 10);

        when(flightService.getFlightEntity(1L)).thenReturn(flight);
        when(passengerService.getPassengerEntity(1L)).thenReturn(passenger);

        assertThatThrownBy(() -> bookingService.create(request)).isInstanceOf(FlightHasAlreadyDepartedException.class);
        verify(bookingRepository, never()).save(any(Booking.class));
        verify(emailService, never()).sendBookingConfirmation(any(Booking.class));
    }

}
