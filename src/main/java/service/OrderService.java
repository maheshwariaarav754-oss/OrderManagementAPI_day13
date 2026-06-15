package com.example.ordermanagementapi_day13.service;

import com.example.ordermanagementapi_day13.entity.Order;
import com.example.ordermanagementapi_day13.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order save(Order order) {
        return repository.save(order);
    }

    public List<Order> getAll() {
        return repository.findAll();
    }

    public Order getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new com.example.ordermanagementapi_day13.exception.ResourceNotFoundException("Order not found"));
    }

    public Order update(Long id, Order order) {

        Order existing = repository.findById(id)
                .orElseThrow(() ->
                        new com.example.ordermanagementapi_day13.exception.ResourceNotFoundException("Order not found"));

        existing.setProductName(order.getProductName());
        existing.setQuantity(order.getQuantity());
        existing.setPrice(order.getPrice());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}