package com.techlab.backend.repository;

import com.techlab.backend.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // Ya incluye todos los métodos necesarios como save() y findAll()
}