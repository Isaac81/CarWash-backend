package com.isaac.mr_carwash.backend.status;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/status")
public class StatusController {
    final private StatusServiceImpl service;

    public StatusController(StatusServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Status>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Status> findById(@PathVariable UUID id) {
        Optional<Status> statusOptional = service.findById(id);
        if (statusOptional.isPresent()) {
            return ResponseEntity.ok(statusOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<Status> create(@RequestBody Status status) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(status));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Status> update(@PathVariable UUID id, @RequestBody Status status) {
        Optional<Status> statusOptional = service.findById(id);
        if (statusOptional.isPresent()) {
            Status statusToUpdate = statusOptional.orElseThrow();
            statusToUpdate.setName(status.getName());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(statusToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Status> deleteById(@PathVariable UUID id) {
        Optional<Status> statusOptional = service.findById(id);
        if (statusOptional.isPresent()) {
            Status statusDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.ok(statusDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
