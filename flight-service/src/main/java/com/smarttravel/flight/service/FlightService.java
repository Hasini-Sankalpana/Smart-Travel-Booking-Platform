package com.smarttravel.flight.service;

import com.smarttravel.flight.dto.FlightAvailabilityResponse;
import com.smarttravel.flight.entity.Flight;
import com.smarttravel.flight.exception.FlightNotFoundException;
import com.smarttravel.flight.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FlightService {
    private final FlightRepository flightRepository;

    @Autowired
    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public FlightAvailabilityResponse checkAvailability(Long flightId) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new FlightNotFoundException("Flight not found with id: " + flightId));
        
        boolean available = flight.getAvailableSeats() > 0;
        
        return new FlightAvailabilityResponse(
                flight.getId(),
                flight.getFlightNumber(),
                flight.getOrigin(),
                flight.getDestination(),
                flight.getTravelDate(),
                flight.getPrice(),
                available,
                flight.getAvailableSeats()
        );
    }
}

