package com.isaac.mr_carwash.backend.vehicle;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/vehicle")
public class VehicleController {
    final private VehicleServiceImpl service;

    public VehicleController(VehicleServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Vehicle>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> findById(@PathVariable UUID id) {
        Optional<Vehicle> vehicleOptional = service.findById(id);
        if (vehicleOptional.isPresent()) {
            return ResponseEntity.ok(vehicleOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<Vehicle> create(@RequestBody Vehicle vehicle) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(vehicle));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicle> update(@PathVariable UUID id, @RequestBody Vehicle vehicle) {
        Optional<Vehicle> vehicleOptional = service.findById(id);
        if (vehicleOptional.isPresent()) {
            Vehicle vehicleToUpdate = vehicleOptional.orElseThrow();
            vehicleToUpdate.setColor(vehicle.getColor());
            vehicleToUpdate.setCustomer(vehicle.getCustomer());
            vehicleToUpdate.setLicensePlate(vehicle.getLicensePlate());
            vehicleToUpdate.setModel(vehicle.getModel());

            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(vehicleToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Vehicle> deleteById(@PathVariable UUID id) {
        Optional<Vehicle> vehicleOptional = service.findById(id);
        if (vehicleOptional.isPresent()) {
            Vehicle vehicleDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(vehicleDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
