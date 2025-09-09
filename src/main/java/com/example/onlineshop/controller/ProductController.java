package com.example.onlineshop.controller;

import com.example.onlineshop.dto.request.ProductRequest;
import com.example.onlineshop.dto.response.ProductResponse;
import com.example.onlineshop.service.ProductService;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static lombok.AccessLevel.PRIVATE;

@RestController
@RequestMapping("/api/v1/product")
@FieldDefaults(level = PRIVATE, makeFinal = true)
@AllArgsConstructor
public class ProductController {
    ProductService productService;

    @PostMapping("/post")
    public List<ProductResponse> saveProducts(@RequestBody List<ProductRequest> requests) {
        return productService.saveProductsToStore(requests);
    }

    @GetMapping("/getAllProducts")
    public List<ProductResponse> getAllProducts() {
        return productService.showProducts();
    }
}