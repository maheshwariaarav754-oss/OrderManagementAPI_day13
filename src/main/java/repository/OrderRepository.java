package com.example.ordermanagementapi_day13.repository;

import com.example.ordermanagementapi_day13.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository
        extends JpaRepository<Order, Long> {
}