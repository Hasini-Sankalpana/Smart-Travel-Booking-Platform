package com.smarttravel.booking.dto;

public class StatusUpdateResponse {
    private String message;
    private Long bookingId;
    private String status;

    public StatusUpdateResponse() {
    }

    public StatusUpdateResponse(String message, Long bookingId, String status) {
        this.message = message;
        this.bookingId = bookingId;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

