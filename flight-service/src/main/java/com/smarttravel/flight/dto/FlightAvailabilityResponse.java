package com.smarttravel.flight.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class FlightAvailabilityResponse {
    private Long id;
    private String flightNumber;
    private String origin;
    private String destination;
    private LocalDate travelDate;
    private BigDecimal price;
    private boolean available;
    private Integer availableSeats;

    public FlightAvailabilityResponse() {
    }

    public FlightAvailabilityResponse(Long id, String flightNumber, String origin, String destination, 
                                     LocalDate travelDate, BigDecimal price, boolean available, Integer availableSeats) {
        this.id = id;
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.travelDate = travelDate;
        this.price = price;
        this.available = available;
        this.availableSeats = availableSeats;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(Integer availableSeats) {
        this.availableSeats = availableSeats;
    }
}

