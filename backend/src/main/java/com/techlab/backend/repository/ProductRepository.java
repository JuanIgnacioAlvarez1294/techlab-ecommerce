package com.techlab.backend.repository;

import com.techlab.backend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Al heredar de JpaRepository, ya tenemos gratis todos los métodos CRUD:
    // save(), findById(), findAll(), deleteById(), etc.
}