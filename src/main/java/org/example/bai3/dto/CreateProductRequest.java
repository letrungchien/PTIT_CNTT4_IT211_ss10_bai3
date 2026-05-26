package org.example.bai3.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProductRequest {

    private String name;

    private Long quantity;

    private String sku;
}
