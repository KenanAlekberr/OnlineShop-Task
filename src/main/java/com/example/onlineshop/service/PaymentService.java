package com.example.onlineshop.service;

import com.example.onlineshop.dto.response.PaymentResponse;
import com.example.onlineshop.dto.response.ReceiptItemResponse;
import com.example.onlineshop.entity.ProductEntity;
import com.example.onlineshop.entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static lombok.AccessLevel.PRIVATE;

@Service
@FieldDefaults(level = PRIVATE, makeFinal = true)
@AllArgsConstructor
public class PaymentService {
    UserService userService;
    ProductService productService;

    public PaymentResponse payment(Long userId) {
        UserEntity user = userService.getUserById(userId);

        if (user == null)
            throw new RuntimeException("User not found!");

        Double totalPrice = 0.0;
        List<ReceiptItemResponse> receipt = new ArrayList<>();

        for (var entry : user.getCart().entrySet()) {
            ProductEntity product = productService.getProductById(entry.getKey());

            Integer quantity = entry.getValue();
            Double itemTotal = product.getPrice() * quantity;
            totalPrice += itemTotal;

            receipt.add(new ReceiptItemResponse(product.getName(), product.getPrice(), quantity, itemTotal));
        }

        if (user.getBalance() < totalPrice)
            throw new RuntimeException("Not enough balance!");

        user.setBalance(user.getBalance() - totalPrice);

        for (var entry : user.getCart().entrySet()) {
            ProductEntity product = productService.getProductById(entry.getKey());
            product.setQuantity(product.getQuantity() - entry.getValue());
        }

        user.getCart().clear();

        return new PaymentResponse(totalPrice, user.getBalance(), receipt);
    }
}