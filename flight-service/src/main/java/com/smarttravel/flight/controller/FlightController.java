package com.smarttravel.flight.controller;

import com.smarttravel.flight.dto.FlightAvailabilityResponse;
import com.smarttravel.flight.service.FlightService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/flights")
@Tag(name = "Flight Service", description = "Flight Management API")
public class FlightController {
    private final FlightService flightService;

    @Autowired
    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @GetMapping("/{id}/availability")
    @Operation(summary = "Check flight availability", description = "Checks the availability of a flight by flight ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Flight availability checked successfully"),
            @ApiResponse(responseCode = "404", description = "Flight not found")
    })
    public ResponseEntity<FlightAvailabilityResponse> checkAvailability(
            @Parameter(description = "Flight ID", required = true) @PathVariable Long id) {
        FlightAvailabilityResponse response = flightService.checkAvailability(id);
        return ResponseEntity.ok(response);
    }
}

