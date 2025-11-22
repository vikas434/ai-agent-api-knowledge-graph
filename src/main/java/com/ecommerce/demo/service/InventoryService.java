package com.ecommerce.demo.service;

import com.ecommerce.demo.model.Inventory;
import com.ecommerce.demo.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {
    @Autowired
    private InventoryRepository inventoryRepository;

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public Optional<Inventory> getInventoryByProductId(Long productId) {
        return inventoryRepository.findByProductId(productId);
    }

    public List<Inventory> getInventoryByStatus(Inventory.InventoryStatus status) {
        return inventoryRepository.findByStatus(status);
    }

    public Inventory updateInventory(Long productId, Integer quantity) {
        Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException("Inventory not found for product: " + productId));

        inventory.setQuantity(quantity);
        if (quantity > 10) {
            inventory.setStatus(Inventory.InventoryStatus.IN_STOCK);
        } else if (quantity > 0) {
            inventory.setStatus(Inventory.InventoryStatus.LOW_STOCK);
        } else {
            inventory.setStatus(Inventory.InventoryStatus.OUT_OF_STOCK);
        }

        return inventoryRepository.save(inventory);
    }
}

