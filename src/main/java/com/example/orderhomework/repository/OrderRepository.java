package com.example.orderhomework.repository;

import com.example.orderhomework.model.Order;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {

    private final JpaOrderRepository jpaOrderRepository;

    public OrderRepository(JpaOrderRepository jpaOrderRepository) {
        this.jpaOrderRepository = jpaOrderRepository;
    }

    public Optional<Order> findById(Long id) {
        return jpaOrderRepository.findById(id);
    }

    public List<Order> findAll() {
        return jpaOrderRepository.findAll();
    }

    public Order save(Order order) {
        return jpaOrderRepository.save(order);
    }

    public void deleteById(Long id) {
        jpaOrderRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return jpaOrderRepository.existsById(id);
    }
}
