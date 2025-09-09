package com.example.onlineshop.service;

import com.example.onlineshop.dto.request.CartRequest;
import com.example.onlineshop.dto.response.CartResponse;
import com.example.onlineshop.dto.response.ReceiptItemResponse;
import com.example.onlineshop.entity.ProductEntity;
import com.example.onlineshop.entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static lombok.AccessLevel.PRIVATE;

@Service
@FieldDefaults(level = PRIVATE, makeFinal = true)
@AllArgsConstructor
public class CartService {
    ProductService productService;
    UserService userService;

    public CartResponse addProductsToCart(Long userId, List<CartRequest> cartRequests) {
        UserEntity user = userService.getUserById(userId);

        if (user == null)
            throw new RuntimeException("User not found!");

        for (CartRequest request : cartRequests) {
            ProductEntity product = productService.getProductById(request.getProductId());
            List<ReceiptItemResponse> receiptItem = new ArrayList<>();


            if (product == null)
                throw new RuntimeException("Product with id " + request.getProductId() + " not found!");

            if (product.getQuantity() < request.getQuantity())
                throw new RuntimeException("Not enough stock for product: " + product.getName());

            user.getCart().put(request.getProductId(),
                    user.getCart().getOrDefault(request.getProductId(), 0) + request.getQuantity());
        }

        return new CartResponse(new HashMap<>(user.getCart()));
    }
}