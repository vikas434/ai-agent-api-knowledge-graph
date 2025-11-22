package com.ecommerce.demo.config;

import com.ecommerce.demo.model.*;
import com.ecommerce.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize Products
        Product product1 = new Product(null, "Laptop", "High-performance laptop with 16GB RAM", 1299.99, "LAP-001");
        Product product2 = new Product(null, "Smartphone", "Latest smartphone with 128GB storage", 799.99, "PHN-002");
        Product product3 = new Product(null, "Headphones", "Wireless noise-cancelling headphones", 299.99, "HP-003");
        Product product4 = new Product(null, "Tablet", "10-inch tablet with stylus", 499.99, "TAB-004");
        Product product5 = new Product(null, "Smartwatch", "Fitness tracking smartwatch", 249.99, "SW-005");
        Product product6 = new Product(null, "Keyboard", "Mechanical gaming keyboard", 149.99, "KB-006");
        Product product7 = new Product(null, "Mouse", "Wireless ergonomic mouse", 79.99, "MS-007");
        Product product8 = new Product(null, "Monitor", "27-inch 4K monitor", 399.99, "MON-008");

        productRepository.saveAll(Arrays.asList(product1, product2, product3, product4, product5, product6, product7, product8));

        // Initialize Inventory
        Inventory inv1 = new Inventory(null, product1.getId(), 50, "Warehouse A", Inventory.InventoryStatus.IN_STOCK);
        Inventory inv2 = new Inventory(null, product2.getId(), 100, "Warehouse B", Inventory.InventoryStatus.IN_STOCK);
        Inventory inv3 = new Inventory(null, product3.getId(), 75, "Warehouse A", Inventory.InventoryStatus.IN_STOCK);
        Inventory inv4 = new Inventory(null, product4.getId(), 30, "Warehouse C", Inventory.InventoryStatus.IN_STOCK);
        Inventory inv5 = new Inventory(null, product5.getId(), 200, "Warehouse B", Inventory.InventoryStatus.IN_STOCK);
        Inventory inv6 = new Inventory(null, product6.getId(), 5, "Warehouse A", Inventory.InventoryStatus.LOW_STOCK);
        Inventory inv7 = new Inventory(null, product7.getId(), 150, "Warehouse C", Inventory.InventoryStatus.IN_STOCK);
        Inventory inv8 = new Inventory(null, product8.getId(), 25, "Warehouse B", Inventory.InventoryStatus.IN_STOCK);

        inventoryRepository.saveAll(Arrays.asList(inv1, inv2, inv3, inv4, inv5, inv6, inv7, inv8));

        System.out.println("Dummy data initialized successfully!");
    }
}

