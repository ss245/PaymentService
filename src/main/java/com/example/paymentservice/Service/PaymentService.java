package com.example.paymentservice.Service;

import org.springframework.stereotype.Service;

@Service
public interface PaymentService {

    void doPayment(String email, String phoneNumber, Long orderID, Double amount);
}
