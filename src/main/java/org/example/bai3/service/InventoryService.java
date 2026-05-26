package org.example.bai3.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bai3.dto.InventoryRequest;
import org.example.bai3.entity.Product;
import org.example.bai3.entity.WarehouseKeeper;
import org.example.bai3.repository.ProductRepository;
import org.example.bai3.repository.WarehouseKeeperRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    public String importProduct(
            InventoryRequest request) {

        WarehouseKeeper keeper =
                keeperRepository.findById(
                                request.getKeeperId())
                        .orElse(null);

        if (keeper == null) {

            log.warn(
                    "Không tìm thấy keeperId={}",
                    request.getKeeperId());

            return "Nhân viên kho không tồn tại";
        }

        Product product =
                productRepository.findBySku(
                                request.getSku())
                        .orElse(null);

        if (product == null) {

            log.warn(
                    "Không tìm thấy SKU={}",
                    request.getSku());

            return "SKU không tồn tại";
        }

        productRepository.importProduct(
                request.getSku(),
                request.getQuantity());

        log.info(
                "Nhập kho thành công sku={}, quantity={}",
                request.getSku(),
                request.getQuantity());

        return "Import thành công";
    }
    public List<Product> getLowStockProducts() {

        List<Product> products =
                productRepository
                        .findByQuantityLessThan(5L);

        log.info(
                "Kiểm kê tồn kho, phát hiện {} sản phẩm nguy hiểm",
                products.size());

        return products;
    }




}
