package com.example.paymentservicezipkin.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @PostMapping
    public String processPayment(@RequestBody Map<String, Object> payment) {
        System.out.println("Payment Service: Processing payment of amount " + payment.get("amount"));

        try {
            Thread.sleep(500); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return "Payment successful";
    }
}

