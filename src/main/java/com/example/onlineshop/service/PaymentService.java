package com.example.onlineshop.service;

import com.example.onlineshop.dto.response.PaymentResponse;
import com.example.onlineshop.entity.ProductEntity;
import com.example.onlineshop.entity.UserEntity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class PaymentService {
    UserService userService;
    ProductService productService;

    public PaymentResponse payment(Long userId) {
        UserEntity user = userService.getUserById(userId);

        if (user == null)
            throw new RuntimeException("User not found!");

        Double totalPrice = 0.0;

        for (var entry : user.getCart().entrySet()) {
            ProductEntity product = productService.getProductById(entry.getKey());
            Integer quantiy = entry.getValue();
            totalPrice += product.getPrice() * quantiy;
        }

        if (user.getBalance() < totalPrice)
            throw new RuntimeException("Not enough balance!");

        user.setBalance(user.getBalance() - totalPrice);

        for (var entry : user.getCart().entrySet()) {
            ProductEntity product = productService.getProductById(entry.getKey());
            product.setQuantity(product.getQuantity() - entry.getValue());
        }

        user.getCart().clear();

        return new PaymentResponse(totalPrice, user.getBalance());
    }
}