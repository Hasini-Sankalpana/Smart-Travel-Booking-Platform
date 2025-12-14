package com.smarttravel.booking.service;

import com.smarttravel.booking.dto.*;
import com.smarttravel.booking.entity.Booking;
import com.smarttravel.booking.exception.BookingException;
import com.smarttravel.booking.feign.FlightServiceClient;
import com.smarttravel.booking.feign.HotelServiceClient;
import com.smarttravel.booking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.Map;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final FlightServiceClient flightServiceClient;
    private final HotelServiceClient hotelServiceClient;
    private final WebClient userWebClient;
    private final WebClient notificationWebClient;
    private final WebClient paymentWebClient;

    @Autowired
    public BookingService(BookingRepository bookingRepository,
                         FlightServiceClient flightServiceClient,
                         HotelServiceClient hotelServiceClient,
                         WebClient.Builder webClientBuilder,
                         @Value("${user.service.url}") String userServiceUrl,
                         @Value("${notification.service.url}") String notificationServiceUrl,
                         @Value("${payment.service.url}") String paymentServiceUrl) {
        this.bookingRepository = bookingRepository;
        this.flightServiceClient = flightServiceClient;
        this.hotelServiceClient = hotelServiceClient;
        this.userWebClient = webClientBuilder.baseUrl(userServiceUrl).build();
        this.notificationWebClient = webClientBuilder.baseUrl(notificationServiceUrl).build();
        this.paymentWebClient = webClientBuilder.baseUrl(paymentServiceUrl).build();
    }

    @Transactional
    public BookingResponse createBooking(BookingRequest request) {
        UserResponse user;
        try {
            user = userWebClient.get()
                    .uri("/api/users/{id}", request.getUserId())
                    .retrieve()
                    .bodyToMono(UserResponse.class)
                    .block();
            
            if (user == null) {
                throw new BookingException("User not found with id: " + request.getUserId());
            }
        } catch (Exception e) {
            throw new BookingException("Failed to validate user: " + e.getMessage());
        }

        FlightAvailabilityResponse flightAvailability = flightServiceClient.checkAvailability(request.getFlightId());
        if (!flightAvailability.isAvailable()) {
            throw new BookingException("Flight is not available");
        }

        HotelAvailabilityResponse hotelAvailability = hotelServiceClient.checkAvailability(request.getHotelId());
        if (!hotelAvailability.isAvailable()) {
            throw new BookingException("Hotel is not available");
        }

        BigDecimal totalCost = flightAvailability.getPrice().add(hotelAvailability.getPricePerNight());

        Booking booking = new Booking(
                request.getUserId(),
                request.getFlightId(),
                request.getHotelId(),
                request.getTravelDate(),
                totalCost,
                "PENDING"
        );
        booking = bookingRepository.save(booking);

        PaymentRequest paymentRequest = new PaymentRequest(booking.getId(), totalCost, "CREDIT_CARD");
        try {
            paymentWebClient.post()
                    .uri("/api/payments/process")
                    .header("Content-Type", "application/json")
                    .bodyValue(paymentRequest)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();
        } catch (Exception e) {
            throw new BookingException("Payment processing failed: " + e.getMessage());
        }

        NotificationRequest notificationRequest = new NotificationRequest(
                request.getUserId(),
                "Your booking has been confirmed. Booking ID: " + booking.getId(),
                "BOOKING_CONFIRMATION"
        );
        try {
            notificationWebClient.post()
                    .uri("/api/notifications/send")
                    .header("Content-Type", "application/json")
                    .bodyValue(notificationRequest)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();
        } catch (Exception e) {
            throw new BookingException("Failed to send notification: " + e.getMessage());
        }

        booking.setStatus("CONFIRMED");
        booking = bookingRepository.save(booking);

        return convertToResponse(booking);
    }

    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingException("Booking not found with id: " + id));
        return convertToResponse(booking);
    }

    public StatusUpdateResponse updateBookingStatus(Long id, BookingStatusUpdateRequest request) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingException("Booking not found with id: " + id));
        booking.setStatus(request.getStatus());
        bookingRepository.save(booking);
        return new StatusUpdateResponse("Booking status updated successfully", id, request.getStatus());
    }

    private BookingResponse convertToResponse(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getUserId(),
                booking.getFlightId(),
                booking.getHotelId(),
                booking.getTravelDate(),
                booking.getTotalCost(),
                booking.getStatus(),
                booking.getCreatedAt(),
                booking.getUpdatedAt()
        );
    }
}

