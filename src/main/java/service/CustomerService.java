package com.example.ordermanagementapi_day13.service;

import com.example.ordermanagementapi_day13.entity.Customer;
import com.example.ordermanagementapi_day13.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public Customer save(Customer customer) {
        return repository.save(customer);
    }

    public List<Customer> getAll() {
        return repository.findAll();
    }

    public Customer getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new com.example.ordermanagementapi_day13.exception.ResourceNotFoundException("Customer not found"));
    }

    public Customer update(Long id, Customer customer) {

        Customer existing = repository.findById(id)
                .orElseThrow(() ->
                        new com.example.ordermanagementapi_day13.exception.ResourceNotFoundException("Customer not found"));

        existing.setName(customer.getName());
        existing.setEmail(customer.getEmail());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}