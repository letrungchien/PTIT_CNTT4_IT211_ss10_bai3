package org.example.bai3.repository;


import org.example.bai3.entity.WarehouseKeeper;
import org.springframework.data.jpa.repository.JpaRepository;



public interface WarehouseKeeperRepository
        extends JpaRepository<WarehouseKeeper, Long> {
}
