package com.isaac.mr_carwash.backend.order_item;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/order_item")
public class OrderItemController {
    final private OrderItemServiceImpl service;

    public OrderItemController(OrderItemServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<OrderItem>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItem> findById(@PathVariable UUID id) {
        Optional<OrderItem> orderItemOptional = service.findById(id);
        if (orderItemOptional.isPresent()) {
            return ResponseEntity.ok(orderItemOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<OrderItem> create(@RequestBody OrderItem orderItem) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(orderItem));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderItem> update(@PathVariable UUID id, @RequestBody OrderItem orderItem) {
        Optional<OrderItem> orderItemOptional = service.findById(id);
        if (orderItemOptional.isPresent()) {
            OrderItem orderItemToUpdate = orderItemOptional.orElseThrow();
            orderItemToUpdate.setOrders(orderItem.getOrders());
            orderItemToUpdate.setService(orderItem.getService());
            orderItemToUpdate.setSubtotal(orderItem.getSubtotal());

            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(orderItemToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<OrderItem> deleteById(@PathVariable UUID id) {
        Optional<OrderItem> orderItemOptional = service.findById(id);
        if (orderItemOptional.isPresent()) {
            OrderItem orderItemDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(orderItemDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
