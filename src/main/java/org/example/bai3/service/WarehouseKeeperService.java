package org.example.bai3.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bai3.dto.CreateKeeperRequest;
import org.example.bai3.entity.WarehouseKeeper;
import org.example.bai3.repository.WarehouseKeeperRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class WarehouseKeeperService {

    private final WarehouseKeeperRepository repository;

    public WarehouseKeeper create(
            CreateKeeperRequest request) {

        WarehouseKeeper keeper =
                new WarehouseKeeper();

        keeper.setFullName(request.getFullName());
        keeper.setStaffCode(request.getStaffCode());

        WarehouseKeeper saved =
                repository.save(keeper);

        log.info(
                "Khởi tạo nhân viên kho thành công id={}",
                saved.getId()
        );

        return saved;
    }
}
