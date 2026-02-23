package com.isaac.mr_carwash.backend.subsidiary;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/subsidiary")
public class SubsidiaryController {
    final private SubsidiaryServiceImpl service;

    public SubsidiaryController(SubsidiaryServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Subsidiary>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Subsidiary> findById(@PathVariable UUID id) {
        Optional<Subsidiary> subsidiaryOptional = service.findById(id);
        if (subsidiaryOptional.isPresent()) {
            return ResponseEntity.ok(subsidiaryOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<Subsidiary> create(@RequestBody Subsidiary subsidiary) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(subsidiary));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Subsidiary> update(@PathVariable UUID id, @RequestBody Subsidiary subsidiary) {
        Optional<Subsidiary> subsidiaryOptional = service.findById(id);
        if (subsidiaryOptional.isPresent()) {
            Subsidiary subsidiaryToUpdate = subsidiaryOptional.orElseThrow();
            subsidiaryToUpdate.setAddress(subsidiary.getAddress());
            subsidiaryToUpdate.setIpAddress(subsidiary.getIpAddress());
            subsidiaryToUpdate.setName(subsidiary.getName());
            subsidiaryToUpdate.setPhoneNumber(subsidiary.getPhoneNumber());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(subsidiaryToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Subsidiary> deleteById(@PathVariable UUID id) {
        Optional<Subsidiary> subsidiaryOptional = service.findById(id);
        if (subsidiaryOptional.isPresent()) {
            Subsidiary subsidiaryDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(subsidiaryDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
