package com.isaac.mr_carwash.backend.vehicle;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class VehicleServiceImpl implements VehicleService {
    final private VehicleRepository repository;

    public VehicleServiceImpl(VehicleRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Vehicle> findAll() {
        return (List<Vehicle>) repository.findAll();
    }

    @Override
    public Optional<Vehicle> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public Vehicle save(Vehicle vehicle) {
        return repository.save(vehicle);
    }

    @Override
    public Optional<Vehicle> deleteById(UUID id) {
        Optional<Vehicle> vehicleDeleted = repository.findById(id);
        repository.deleteById(id);
        return vehicleDeleted;
    }
}
