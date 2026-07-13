package com.techlab.backend.service;

import com.techlab.backend.exception.StockInsuficienteException;
import com.techlab.backend.model.Order;
import com.techlab.backend.model.OrderLine;
import com.techlab.backend.model.Product;
import com.techlab.backend.repository.OrderRepository;
import com.techlab.backend.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    // Listar todos los pedidos (Historial)
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Crear un nuevo pedido con control transaccional
    @Transactional
    public Order createOrder(Order order) {

        // Recorremos cada renglón del pedido para validar y actualizar stock
        for (OrderLine line : order.getLines()) {
            // Buscamos el producto fresco en la base de datos
            Product product = productRepository.findById(line.getProduct().getId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + line.getProduct().getId()));

            // Validación crucial del requerimiento: ¿Alcanza el stock?
            if (product.getStock() < line.getQuantity()) {
                throw new StockInsuficienteException("Stock insuficiente para el producto: " + product.getName() +
                        " (Solicitado: " + line.getQuantity() + ", Disponible: " + product.getStock() + ")");
            }

            // Descontamos el stock
            product.setStock(product.getStock() - line.getQuantity());
            productRepository.save(product);

            // Vinculamos el producto mapeado correctamente y congelamos el precio actual de la línea
            line.setProduct(product);
            line.setPrice(product.getPrice());
        }

        // Calculamos el costo total del pedido sumando todas las líneas
        order.calculateTotal();

        // Guardamos el pedido en la base de datos
        return orderRepository.save(order);
    }
}