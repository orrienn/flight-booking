package com.orrienn.flight_booking.service;

import java.time.format.DateTimeFormatter;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.orrienn.flight_booking.model.Booking;
import com.orrienn.flight_booking.model.Flight;
import com.orrienn.flight_booking.model.Passenger;

@Service
public class EmailService {
    
    private static final Logger log = LoggerFactory.getLogger(EmailService.class);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendBookingConfirmation(Booking booking) {
        Flight flight = booking.getFlight();
        Passenger passenger = booking.getPassenger();
        SimpleMailMessage message = new SimpleMailMessage();

        String messageText = """
            Hello %s,

            Your booking has been confirmed.

            Booking number: %s
            Flight number: %s
            From: %s
            To: %s
            Departure time: %s
            Seat: %d

            Have a nice flight!
            """.formatted(
                passenger.getFirstName(),
                booking.getBookingNumber(),
                flight.getFlightNumber(),
                flight.getDepartureLocation(),
                flight.getArrivalLocation(),
                flight.getDepartureTime().format(DATE_FORMAT),
                booking.getChosenSeat()
            );

        message.setFrom("noreply@flight-booking.com");
        message.setTo(passenger.getEmail());
        message.setSubject("Booking confirmation " + booking.getBookingNumber());
        message.setText(messageText);

        try {
            mailSender.send(message);
        } catch (MailException e) {
            log.error("Failed to send booking confirmation for booking {}", booking.getBookingNumber(), e);
        }
    }

}
