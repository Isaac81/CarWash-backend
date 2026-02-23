package com.isaac.mr_carwash.backend.order_item;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrderItemServiceImpl implements OrderItemService {
    final private OrderItemRepository repository;

    public OrderItemServiceImpl(OrderItemRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<OrderItem> findAll() {
        return (List<OrderItem>) repository.findAll();
    }

    @Override
    public Optional<OrderItem> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public OrderItem save(OrderItem orderItem) {
        return repository.save(orderItem);
    }

    @Override
    public Optional<OrderItem> deleteById(UUID id) {
        Optional<OrderItem> orderItemDeleted = repository.findById(id);
        repository.deleteById(id);
        return orderItemDeleted;
    }
}
