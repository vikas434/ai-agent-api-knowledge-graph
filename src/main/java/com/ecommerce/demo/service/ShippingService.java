package com.ecommerce.demo.service;

import com.ecommerce.demo.model.Shipping;
import com.ecommerce.demo.repository.ShippingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ShippingService {
    @Autowired
    private ShippingRepository shippingRepository;

    public List<Shipping> getAllShipping() {
        return shippingRepository.findAll();
    }

    public Optional<Shipping> getShippingByOrderId(Long orderId) {
        return shippingRepository.findByOrderId(orderId);
    }

    public List<Shipping> getShippingByStatus(Shipping.ShippingStatus status) {
        return shippingRepository.findByStatus(status);
    }

    public Shipping createShippingForOrder(Long orderId) {
        Shipping shipping = new Shipping();
        shipping.setOrderId(orderId);
        shipping.setCarrier("Standard Shipping");
        shipping.setTrackingNumber("TRK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        shipping.setStatus(Shipping.ShippingStatus.PENDING);
        shipping.setEstimatedDelivery(LocalDateTime.now().plusDays(5));
        shipping.setAddress("123 Main St, City, State, ZIP");

        return shippingRepository.save(shipping);
    }

    public Shipping updateShippingStatus(Long shippingId, Shipping.ShippingStatus status) {
        Shipping shipping = shippingRepository.findById(shippingId)
                .orElseThrow(() -> new RuntimeException("Shipping not found: " + shippingId));

        shipping.setStatus(status);
        if (status == Shipping.ShippingStatus.IN_TRANSIT) {
            shipping.setEstimatedDelivery(LocalDateTime.now().plusDays(3));
        } else if (status == Shipping.ShippingStatus.DELIVERED) {
            shipping.setEstimatedDelivery(LocalDateTime.now());
        }

        return shippingRepository.save(shipping);
    }
}

