package com.isaac.mr_carwash.backend.order;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrderService {
    List<Orders> findAll();
    Optional<Orders> findById(UUID id);
    Orders save(Orders order);
    Optional<Orders> deleteById(UUID id);
}
