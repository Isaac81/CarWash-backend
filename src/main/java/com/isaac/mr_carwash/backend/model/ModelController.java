package com.isaac.mr_carwash.backend.model;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/model")
public class ModelController {
    final private ModelServiceImpl service;

    public ModelController(ModelServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Model>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Model> findById(@PathVariable UUID id) {
        Optional<Model> modelOptional = service.findById(id);
        if (modelOptional.isPresent()) {
            return ResponseEntity.ok(modelOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<Model> create(@RequestBody Model model) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(model));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Model> update(@PathVariable UUID id, @RequestBody Model model) {
        Optional<Model> modelOptional = service.findById(id);
        if (modelOptional.isPresent()) {
            Model modelToUpdate = modelOptional.orElseThrow();
            modelToUpdate.setName(model.getName());
            modelToUpdate.setMultiplier(model.getMultiplier());
            modelToUpdate.setBrand(model.getBrand());
            modelToUpdate.setType(model.getType());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(modelToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Model> deleteById(@PathVariable UUID id) {
        Optional<Model> modelOptional = service.deleteById(id);
        if (modelOptional.isPresent()) {
            Model modelDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(modelDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
