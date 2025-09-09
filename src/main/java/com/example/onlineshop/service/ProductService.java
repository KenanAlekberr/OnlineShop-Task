package com.example.onlineshop.service;

import com.example.onlineshop.dto.request.ProductRequest;
import com.example.onlineshop.dto.response.ProductResponse;
import com.example.onlineshop.entity.ProductEntity;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static lombok.AccessLevel.PRIVATE;

@Service
@FieldDefaults(level = PRIVATE)
public class ProductService {
    final Map<Long, ProductEntity> products = new HashMap<>();
    Long productIdCounter = 1L;

    public List<ProductResponse> saveProductsToStore(List<ProductRequest> productRequests) {
        List<ProductResponse> responses = new ArrayList<>();

        for (ProductRequest request : productRequests) {
            ProductEntity product = new ProductEntity(productIdCounter, request.getName(), request.getPrice(), request.getQuantity());
            products.put(productIdCounter, product);
            responses.add(new ProductResponse(product.getId(), product.getName(), product.getPrice(), product.getQuantity()));
            productIdCounter++;
        }

        return responses;
    }

    public List<ProductResponse> showProducts() {
        List<ProductResponse> productResponses = new ArrayList<>();

        for (ProductEntity product : products.values()) {
            productResponses.add(new ProductResponse(product.getId(), product.getName(), product.getPrice(), product.getQuantity()));
        }

        return productResponses;
    }

    public ProductEntity getProductById(Long id) {
        return products.get(id);
    }
}