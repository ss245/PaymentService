package com.example.paymentservice.Controller;

import com.example.paymentservice.Dtos.InitiatePaymentRequestDto;
import com.example.paymentservice.Service.PaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    PaymentService paymentService;
    PaymentController(PaymentService paymentService){
        this.paymentService=paymentService;
    }

    @PostMapping("/initiate")
    public String initiatePayment(@RequestBody InitiatePaymentRequestDto
                                          initiatePaymentRequestDto){
        paymentService.doPayment(initiatePaymentRequestDto.getEmail(),
                initiatePaymentRequestDto.getPhoneNumber(),
                initiatePaymentRequestDto.getOrderId(),
                initiatePaymentRequestDto.getAmount());
        return "Suucess";
    }


}
