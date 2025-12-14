package com.smarttravel.hotel.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class HotelAvailabilityResponse {
    private Long id;
    private String name;
    private String location;
    private LocalDate checkInDate;
    private BigDecimal pricePerNight;
    private boolean available;
    private Integer availableRooms;

    public HotelAvailabilityResponse() {
    }

    public HotelAvailabilityResponse(Long id, String name, String location, LocalDate checkInDate, 
                                    BigDecimal pricePerNight, boolean available, Integer availableRooms) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.checkInDate = checkInDate;
        this.pricePerNight = pricePerNight;
        this.available = available;
        this.availableRooms = availableRooms;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public BigDecimal getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(BigDecimal pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Integer getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(Integer availableRooms) {
        this.availableRooms = availableRooms;
    }
}

