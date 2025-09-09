package com.example.onlineshop.controller;

import com.example.onlineshop.dto.request.CartRequest;
import com.example.onlineshop.dto.response.CartResponse;
import com.example.onlineshop.service.CartService;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static lombok.AccessLevel.PRIVATE;

@RestController
@RequestMapping("/api/v1/cart")
@FieldDefaults(level = PRIVATE, makeFinal = true)
@AllArgsConstructor
public class CartController {
    CartService cartService;

    @PostMapping("/{userId}/add")
    public CartResponse addToCart(@PathVariable Long userId, @RequestBody List<CartRequest> requests) {
        return cartService.addProductsToCart(userId, requests);
    }
}