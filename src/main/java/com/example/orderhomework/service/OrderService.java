package com.example.orderhomework.service;

import com.example.orderhomework.model.Order;
import com.example.orderhomework.model.Product;
import com.example.orderhomework.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Optional<Order> getById(Long id) {
        return orderRepository.findById(id);
    }

    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    public Order add(Order order) {
        order.setId(null);
        order.setCreatedAt(LocalDateTime.now());
        prepareProductsForSaving(order);
        order.setTotalCost(calculateTotalCost(order.getProducts()));
        return orderRepository.save(order);
    }

    public boolean delete(Long id) {
        if (!orderRepository.existsById(id)) {
            return false;
        }
        orderRepository.deleteById(id);
        return true;
    }

    public Optional<Order> update(Long id, Order updatedOrder) {
        return orderRepository.findById(id).map(existingOrder -> {
            existingOrder.getProducts().clear();
            if (updatedOrder.getProducts() != null) {
                existingOrder.getProducts().addAll(updatedOrder.getProducts());
            }
            prepareProductsForSaving(existingOrder);
            existingOrder.setTotalCost(calculateTotalCost(existingOrder.getProducts()));
            return orderRepository.save(existingOrder);
        });
    }

    private void prepareProductsForSaving(Order order) {
        if (order.getProducts() == null) {
            order.setProducts(new ArrayList<>());
            return;
        }

        for (Product product : order.getProducts()) {
            product.setId(null);
        }
    }

    private BigDecimal calculateTotalCost(List<Product> products) {
        if (products == null || products.isEmpty()) {
            return BigDecimal.ZERO;
        }

        return products.stream()
                .map(Product::getPrice)
                .filter(price -> price != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
