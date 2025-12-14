package com.smarttravel.payment.dto;

public class BookingUpdateRequest {
    private String status;

    public BookingUpdateRequest() {
    }

    public BookingUpdateRequest(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

