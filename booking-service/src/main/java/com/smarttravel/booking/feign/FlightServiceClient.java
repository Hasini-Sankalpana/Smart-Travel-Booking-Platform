package com.smarttravel.booking.feign;

import com.smarttravel.booking.dto.FlightAvailabilityResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "flight-service", url = "${flight.service.url}")
public interface FlightServiceClient {
    @GetMapping("/api/flights/{id}/availability")
    FlightAvailabilityResponse checkAvailability(@PathVariable Long id);
}

