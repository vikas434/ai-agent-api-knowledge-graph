package com.ecommerce.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "inventory")
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private Integer quantity;

    private String location;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private InventoryStatus status;

    public enum InventoryStatus {
        IN_STOCK, LOW_STOCK, OUT_OF_STOCK, RESERVED
    }

    public Inventory() {
    }

    public Inventory(Long id, Long productId, Integer quantity, String location, InventoryStatus status) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.location = location;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public InventoryStatus getStatus() {
        return status;
    }

    public void setStatus(InventoryStatus status) {
        this.status = status;
    }
}
