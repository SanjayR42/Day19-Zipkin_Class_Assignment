package com.example.orderservicezipkin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private RestTemplate restTemplate;

    @PostMapping
    public String placeOrder(@RequestBody Map<String, Object> order) {
        System.out.println("Order Service: Received order request");

        // Call Payment Service
        String paymentResponse = restTemplate.postForObject(
            "http://localhost:8082/payments",
            Map.of("amount", order.get("amount")),
            String.class
        );

        return "Order placed. Payment status: " + paymentResponse;
    }
}