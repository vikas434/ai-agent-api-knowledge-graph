package com.ecommerce.demo.controller;

import com.ecommerce.demo.model.Shipping;
import com.ecommerce.demo.service.ShippingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipping")
@Tag(name = "Shipping API", description = "API for managing shipping")
public class ShippingController {
    @Autowired
    private ShippingService shippingService;

    @GetMapping
    @Operation(summary = "Get all shipping records", description = "Retrieve all shipping information")
    public ResponseEntity<List<Shipping>> getAllShipping() {
        return ResponseEntity.ok(shippingService.getAllShipping());
    }

    @GetMapping("/order/{orderId}")
    @Operation(summary = "Get shipping by order ID", description = "Retrieve shipping information for a specific order")
    public ResponseEntity<Shipping> getShippingByOrderId(@PathVariable Long orderId) {
        return shippingService.getShippingByOrderId(orderId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

