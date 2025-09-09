package com.example.onlineshop.controller;

import com.example.onlineshop.dto.response.PaymentResponse;
import com.example.onlineshop.service.PaymentService;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static lombok.AccessLevel.PRIVATE;

@RestController
@RequestMapping("/api/v1/payment")
@FieldDefaults(level = PRIVATE, makeFinal = true)
@AllArgsConstructor
public class PaymentController {
    PaymentService paymentService;

    @PostMapping("/{userId}")
    public PaymentResponse makePayment(@PathVariable Long userId) {
        return paymentService.payment(userId);
    }
}