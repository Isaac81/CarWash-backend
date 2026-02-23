package com.isaac.mr_carwash.backend.vehicle;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VehicleService {
    List<Vehicle> findAll();
    Optional<Vehicle> findById(UUID id);
    Vehicle save(Vehicle vehicle);
    Optional<Vehicle> deleteById(UUID id);
}
