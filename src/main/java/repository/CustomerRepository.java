package com.example.ordermanagementapi_day13.repository;

import com.example.ordermanagementapi_day13.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {
}