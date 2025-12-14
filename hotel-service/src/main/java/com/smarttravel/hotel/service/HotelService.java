package com.smarttravel.hotel.service;

import com.smarttravel.hotel.dto.HotelAvailabilityResponse;
import com.smarttravel.hotel.entity.Hotel;
import com.smarttravel.hotel.exception.HotelNotFoundException;
import com.smarttravel.hotel.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HotelService {
    private final HotelRepository hotelRepository;

    @Autowired
    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public HotelAvailabilityResponse checkAvailability(Long hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new HotelNotFoundException("Hotel not found with id: " + hotelId));
        
        boolean available = hotel.getAvailableRooms() > 0;
        
        return new HotelAvailabilityResponse(
                hotel.getId(),
                hotel.getName(),
                hotel.getLocation(),
                hotel.getCheckInDate(),
                hotel.getPricePerNight(),
                available,
                hotel.getAvailableRooms()
        );
    }
}

