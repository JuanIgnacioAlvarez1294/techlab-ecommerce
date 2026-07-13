package com.techlab.backend.service;

import com.techlab.backend.model.Product;
import com.techlab.backend.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {

            productRepository.save(new Product(
                    "Teclado Mecánico RGB",
                    "Teclado con switches red, ideal para desarrollo y gaming.",
                    new BigDecimal("45000.00"),
                    "Periféricos",
                    "https://example.com/teclado.jpg",
                    15
            ));

            productRepository.save(new Product(
                    "Mouse Ergonómico Inalámbrico",
                    "Mouse óptico con batería recargable y diseño cómodo.",
                    new BigDecimal("25000.50"),
                    "Periféricos",
                    "https://example.com/mouse.jpg",
                    20
            ));

            productRepository.save(new Product(
                    "Monitor 24'' Full HD",
                    "Monitor IPS con tasa de refresco de 75Hz y bordes ultra delgados.",
                    new BigDecimal("180000.00"),
                    "Monitores",
                    "https://example.com/monitor.jpg",
                    8
            ));

            System.out.println("====== ¡PRODUCTOS DE PRUEBA ACTUALIZADOS CARGADOS EN MYSQL! ======");
        }
    }
}