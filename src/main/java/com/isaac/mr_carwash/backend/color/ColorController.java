package com.isaac.mr_carwash.backend.color;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/color")
public class ColorController {
    final private ColorServiceImpl service;

    public ColorController(ColorServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Color>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Color> findById(@PathVariable UUID id) {
        Optional<Color> colorOptional = service.findById(id);
        if (colorOptional.isPresent()) {
            return ResponseEntity.ok(colorOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/hex/{code}")
    public ResponseEntity<Color> findByHexCode(@PathVariable String hexcode) {
        Optional<Color> colorOptional = service.findByHexCode(hexcode);
        if (colorOptional.isPresent()) {
            return ResponseEntity.ok(colorOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<Color> create(@RequestBody Color color) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(color));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Color> update(@PathVariable UUID id, @RequestBody Color color) {
        Optional<Color> colorOptional = service.findById(id);
        if (colorOptional.isPresent()) {
            Color colorToUpdate = colorOptional.orElseThrow();
            colorToUpdate.setName(color.getName());
            colorToUpdate.setHexCode(color.getHexCode());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(colorToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Color> deleteById(@PathVariable UUID id) {
        Optional<Color> colorOptional = service.findById(id);
        if (colorOptional.isPresent()){
            Color colorDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(colorOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }
}
