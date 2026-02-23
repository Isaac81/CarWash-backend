package com.isaac.mr_carwash.backend.customer;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/customer")
public class CustomerController {
    final private CustomerServiceImpl service;

    public CustomerController(CustomerServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Customer>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> findById(@PathVariable UUID id) {
        Optional<Customer> customerOptional = service.findById(id);
        if (customerOptional.isPresent()) {
            return ResponseEntity.ok(customerOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<Customer>> findByName(@PathVariable String name) {
        return ResponseEntity.ok(service.findByName(name));
    }

    @PostMapping()
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(customer));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable UUID id, @RequestBody Customer customer) {
        Optional<Customer> customerOptional = service.findById(id);
        if (customerOptional.isPresent()) {
            Customer customerToUpdate = customerOptional.orElseThrow();
            customerToUpdate.setName(customer.getName());
            customerToUpdate.setMiddleName(customer.getMiddleName());
            customerToUpdate.setLastname(customer.getLastname());
            customerToUpdate.setPhone(customer.getPhone());

            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(customerToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Customer> deleteById(@PathVariable UUID id) {
        Optional<Customer> customerOptional = service.findById(id);
        if (customerOptional.isPresent()) {
            Customer customerDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(customerDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
