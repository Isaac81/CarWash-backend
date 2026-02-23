package com.isaac.mr_carwash.backend.service_performed;

import jakarta.annotation.security.PermitAll;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/service_performed")
public class ServicePerformedController {
    final private ServicePerformedServiceImpl service;

    public ServicePerformedController(ServicePerformedServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<ServicePerformed>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicePerformed> findById(@PathVariable UUID id) {
        Optional<ServicePerformed> servicePerformedOptional = service.findById(id);
        if (servicePerformedOptional.isPresent()) {
            return ResponseEntity.ok(servicePerformedOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<ServicePerformed> create(@RequestBody ServicePerformed servicePerformed) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(servicePerformed));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicePerformed> update(@PathVariable UUID id, @RequestBody ServicePerformed servicePerformed) {
        Optional<ServicePerformed> servicePerformedOptional = service.findById(id);
        if (servicePerformedOptional.isPresent()) {
            ServicePerformed serviceToUpdate = servicePerformedOptional.orElseThrow();
            serviceToUpdate.setDatetime(servicePerformed.getDatetime());
            serviceToUpdate.setCompletedAt(servicePerformed.getCompletedAt());
            serviceToUpdate.setService(servicePerformed.getService());
            serviceToUpdate.setEmployee(servicePerformed.getEmployee());

            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(serviceToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ServicePerformed> deleteById(@PathVariable UUID id) {
        Optional<ServicePerformed> servicePerformedOptional = service.findById(id);
        if (servicePerformedOptional.isPresent()) {
            ServicePerformed serviceDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(serviceDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
