package com.isaac.mr_carwash.backend.order;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/order")
public class OrderController {
    final private OrderServiceImpl service;

    public OrderController(OrderServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Orders>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Orders> findById(@PathVariable UUID id) {
        Optional<Orders> orderOptional = service.findById(id);
        if (orderOptional.isPresent()) {
            return ResponseEntity.ok(orderOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<Orders> create(@RequestBody Orders order) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(order));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Orders> update(@PathVariable UUID id, @RequestBody Orders order) {
        Optional<Orders> orderOptional = service.findById(id);
        if (orderOptional.isPresent()) {
            Orders orderToUpdate = orderOptional.orElseThrow();
            orderToUpdate.setStatus(order.getStatus());
            orderToUpdate.setCustomer(order.getCustomer());
            orderToUpdate.setDatetime(order.getDatetime());
            orderToUpdate.setVehicle(order.getVehicle());
            orderToUpdate.setTotal(order.getTotal());
            orderToUpdate.setEmployee(order.getEmployee());

            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(orderToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Orders> deleteById(@PathVariable UUID id) {
        Optional<Orders> orderOptional = service.findById(id);
        if (orderOptional.isPresent()) {
            Orders orderDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(orderDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
