package com.smarttravel.booking.feign;

import com.smarttravel.booking.dto.HotelAvailabilityResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "hotel-service", url = "${hotel.service.url}")
public interface HotelServiceClient {
    @GetMapping("/api/hotels/{id}/availability")
    HotelAvailabilityResponse checkAvailability(@PathVariable Long id);
}

