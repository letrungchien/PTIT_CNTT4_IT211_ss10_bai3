package org.example.bai3.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InventoryRequest {

    private String sku;

    private Long quantity;

    private Long keeperId;
}
