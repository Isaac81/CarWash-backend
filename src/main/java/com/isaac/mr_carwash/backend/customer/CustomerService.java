package com.isaac.mr_carwash.backend.customer;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CustomerService {
    List<Customer> findAll();

    Optional<Customer> findById(UUID id);

    List<Customer> findByName(String name);

    Customer save(Customer customer);

    Optional<Customer> deleteById(UUID id);
}
