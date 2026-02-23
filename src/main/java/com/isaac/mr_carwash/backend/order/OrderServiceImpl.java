package com.isaac.mr_carwash.backend.order;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {
    final private OrderRepository repository;

    public OrderServiceImpl(OrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Orders> findAll() {
        return (List<Orders>) repository.findAll();
    }

    @Override
    public Optional<Orders> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public Orders save(Orders order) {
        return repository.save(order);
    }

    @Override
    public Optional<Orders> deleteById(UUID id) {
        Optional<Orders> orderDeleted = repository.findById(id);
        repository.deleteById(id);
        return orderDeleted;
    }
}
