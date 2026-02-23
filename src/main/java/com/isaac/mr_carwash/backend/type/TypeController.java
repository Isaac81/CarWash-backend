package com.isaac.mr_carwash.backend.type;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/api/v1.0.0/type")
public class TypeController {
    final private TypeServiceImpl service;

    public TypeController(TypeServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Type>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Type> findById(@PathVariable int id) {
        Optional<Type> typeOptional = service.findById(id);
        if (typeOptional.isPresent()) {
            return ResponseEntity.ok(typeOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<Type> create(@RequestBody Type type) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(type));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Type> update(@PathVariable int id, @RequestBody Type type) {
        Optional<Type> typeOptional = service.findById(id);
        if (typeOptional.isPresent()) {
            Type typeToUpdate = typeOptional.orElseThrow();
            typeToUpdate.setName(type.getName());
            typeToUpdate.setMultiplier(type.getMultiplier());

            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(typeToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Type> deleteById(@PathVariable int id) {
        Optional<Type> typeOptional = service.findById(id);
        if (typeOptional.isPresent()) {
            Type typeDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(typeDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
