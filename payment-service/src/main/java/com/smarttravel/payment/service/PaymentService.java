package com.smarttravel.payment.service;

import com.smarttravel.payment.dto.PaymentRequest;
import com.smarttravel.payment.dto.PaymentResponse;
import com.smarttravel.payment.entity.Payment;
import com.smarttravel.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;

    @Autowired
    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public PaymentResponse processPayment(PaymentRequest request) {
        String paymentId = UUID.randomUUID().toString();
        String status = "SUCCESS";
        LocalDateTime paymentDate = LocalDateTime.now();

        Payment payment = new Payment(
                paymentId,
                request.getBookingId(),
                request.getAmount(),
                request.getPaymentMethod(),
                status,
                paymentDate
        );
        payment = paymentRepository.save(payment);

        PaymentResponse paymentResponse = new PaymentResponse(
                payment.getPaymentId(),
                payment.getBookingId(),
                payment.getAmount(),
                payment.getStatus(),
                payment.getPaymentDate()
        );

        return paymentResponse;
    }
}

