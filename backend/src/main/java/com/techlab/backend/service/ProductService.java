package com.techlab.backend.service;

import com.techlab.backend.model.Product;
import com.techlab.backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Inyección de dependencias por constructor
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Listar todos los productos
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Buscar un producto por ID
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Guardar o actualizar un producto
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Eliminar un producto
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}