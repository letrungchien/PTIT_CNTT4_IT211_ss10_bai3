package org.example.bai3.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai3.dto.CreateKeeperRequest;
import org.example.bai3.entity.WarehouseKeeper;
import org.example.bai3.service.WarehouseKeeperService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class WarehouseKeeperController {

    private final WarehouseKeeperService service;

    @PostMapping
    public WarehouseKeeper create(
            @RequestBody CreateKeeperRequest request) {

        return service.create(request);
    }
}
