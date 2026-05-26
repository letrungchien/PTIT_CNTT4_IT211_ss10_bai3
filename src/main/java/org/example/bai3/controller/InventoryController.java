package org.example.bai3.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai3.dto.InventoryRequest;
import org.example.bai3.entity.Product;
import org.example.bai3.service.InventoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/import")
    public String importProduct(
            @RequestBody InventoryRequest request) {

        return inventoryService.importProduct(request);
    }

    @PostMapping("/export")
    public String exportProduct(
            @RequestBody InventoryRequest request) {

        return inventoryService.exportProduct(request);
    }

    @GetMapping("/low-stock")
    public List<Product> lowStock() {

        return inventoryService.getLowStockProducts();
    }
}
