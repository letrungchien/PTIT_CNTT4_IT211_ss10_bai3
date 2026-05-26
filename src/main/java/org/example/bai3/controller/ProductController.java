package org.example.bai3.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai3.dto.CreateProductRequest;
import org.example.bai3.entity.Product;
import org.example.bai3.service.ProductService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping
    public Product create(
            @RequestBody CreateProductRequest request) {

        return service.create(request);
    }
}
