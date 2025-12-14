package com.smarttravel.hotel.controller;

import com.smarttravel.hotel.dto.HotelAvailabilityResponse;
import com.smarttravel.hotel.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hotels")
@Tag(name = "Hotel Service", description = "Hotel Management API")
public class HotelController {
    private final HotelService hotelService;

    @Autowired
    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping("/{id}/availability")
    @Operation(summary = "Check hotel availability", description = "Checks the availability of a hotel by hotel ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Hotel availability checked successfully"),
            @ApiResponse(responseCode = "404", description = "Hotel not found")
    })
    public ResponseEntity<HotelAvailabilityResponse> checkAvailability(
            @Parameter(description = "Hotel ID", required = true) @PathVariable Long id) {
        HotelAvailabilityResponse response = hotelService.checkAvailability(id);
        return ResponseEntity.ok(response);
    }
}

