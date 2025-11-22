package com.ecommerce.demo.repository;

import com.ecommerce.demo.model.Shipping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShippingRepository extends JpaRepository<Shipping, Long> {
    Optional<Shipping> findByOrderId(Long orderId);
    List<Shipping> findByStatus(Shipping.ShippingStatus status);
}

