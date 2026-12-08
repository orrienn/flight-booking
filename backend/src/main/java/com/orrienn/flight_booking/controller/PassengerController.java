package com.orrienn.flight_booking.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.orrienn.flight_booking.dto.PassengerRequest;
import com.orrienn.flight_booking.dto.PassengerResponse;
import com.orrienn.flight_booking.service.PassengerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {
    
    private final PassengerService passengerService;

    public PassengerController(PassengerService passengerService) {
        this.passengerService = passengerService;
    }

    @GetMapping
    public List<PassengerResponse> getAll() {
        return passengerService.getAll();
    }

    @GetMapping("/{id}")
    public PassengerResponse getById(@PathVariable Long id) {
        return passengerService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PassengerResponse create(@Valid @RequestBody PassengerRequest request) {
        return passengerService.create(request);
    }

    @PutMapping("/{id}")
    public PassengerResponse update(@PathVariable Long id, @Valid @RequestBody PassengerRequest request) {
        return passengerService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        passengerService.delete(id);
    }

}
