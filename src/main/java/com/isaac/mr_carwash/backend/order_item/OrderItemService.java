package com.isaac.mr_carwash.backend.order_item;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrderItemService {
    List<OrderItem> findAll();
    Optional<OrderItem> findById(UUID id);
    OrderItem save(OrderItem orderItem);
    Optional<OrderItem> deleteById(UUID id);
}
