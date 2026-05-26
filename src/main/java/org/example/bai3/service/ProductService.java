package org.example.bai3.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bai3.dto.CreateProductRequest;
import org.example.bai3.entity.Product;
import org.example.bai3.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;

    public Product create(CreateProductRequest request) {

        Product product = new Product();

        product.setName(request.getName());
        product.setQuantity(request.getQuantity());
        product.setSku(request.getSku());

        Product saved = productRepository.save(product);

        log.info(
                "Tạo sản phẩm thành công sku={}",
                saved.getSku()
        );

        return saved;
    }
}