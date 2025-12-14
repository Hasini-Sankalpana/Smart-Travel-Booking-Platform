package com.smarttravel.booking.controller;

import com.smarttravel.booking.dto.BookingRequest;
import com.smarttravel.booking.dto.BookingResponse;
import com.smarttravel.booking.dto.BookingStatusUpdateRequest;
import com.smarttravel.booking.dto.StatusUpdateResponse;
import com.smarttravel.booking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
@Tag(name = "Booking Service", description = "Booking Orchestration API")
public class BookingController {
    private final BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    @Operation(summary = "Create booking", description = "Creates a new booking for flight and hotel")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid booking request"),
            @ApiResponse(responseCode = "404", description = "Flight or hotel not found"),
            @ApiResponse(responseCode = "500", description = "Booking creation failed")
    })
    public ResponseEntity<BookingResponse> createBooking(@Valid @RequestBody BookingRequest request) {
        BookingResponse response = bookingService.createBooking(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get booking by ID", description = "Retrieves booking information by booking ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking found"),
            @ApiResponse(responseCode = "404", description = "Booking not found")
    })
    public ResponseEntity<BookingResponse> getBookingById(
            @Parameter(description = "Booking ID", required = true) @PathVariable Long id) {
        BookingResponse response = bookingService.getBookingById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update booking status", description = "Updates the status of a booking")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking status updated successfully"),
            @ApiResponse(responseCode = "404", description = "Booking not found"),
            @ApiResponse(responseCode = "400", description = "Invalid status update request")
    })
    public ResponseEntity<StatusUpdateResponse> updateBookingStatus(
            @Parameter(description = "Booking ID", required = true) @PathVariable Long id,
            @RequestBody BookingStatusUpdateRequest request) {
        StatusUpdateResponse response = bookingService.updateBookingStatus(id, request);
        return ResponseEntity.ok(response);
    }
}

