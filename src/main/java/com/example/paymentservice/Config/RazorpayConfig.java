package com.example.paymentservice.Config;

import com.example.paymentservice.Service.PaymentService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RazorpayConfig {

    @Value("razorpay.key.id")
    private String razorpayKeyId;
    @Value("razorpay.key.secret")
    private String razorpayKeySecret;

    @Bean
    public PaymentService createPaymentService(){
        return new PaymentService() {
            @Override
            public void doPayment(String email, String phoneNumber, Long orderID, Double amount) {
                return;
            }
        };
    }


}
