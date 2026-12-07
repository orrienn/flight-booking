package com.orrienn.flight_booking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    @Column(unique = true, nullable = false)
    private Long bookingNumber;

    @ManyToOne(optional = false)
    @JoinColumn(name = "flight_id")
    private Flight flight;

    @ManyToOne(optional = false)
    @JoinColumn(name = "passenger_id")
    private Passenger passenger;

    @Column(nullable = false)
    private int chosenSeat;

    protected Booking() {
    }

    public Long getBookingId() {
        return this.bookingId;
    }

    public Long getBookingNumber() {
        return this.bookingNumber;
    }

    public void setBookingNumber(Long bookingNumber) {
        this.bookingNumber = bookingNumber;
    }

    public Flight getFlight() {
        return this.flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public Passenger getPassenger() {
        return this.passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public int getChosenSeat() {
        return this.chosenSeat;
    }

    public void setChosenSeat(int chosenSeat) {
        this.chosenSeat = chosenSeat;
    }

    public boolean isDeparted() {
        return flight.getDepartureTime().isBefore(LocalDateTime.now());
    }

}