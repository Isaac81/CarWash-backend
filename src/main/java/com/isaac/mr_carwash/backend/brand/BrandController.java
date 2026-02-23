package com.isaac.mr_carwash.backend.brand;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/brand")
public class BrandController {
    final private BrandServiceImpl service;

    public BrandController(BrandServiceImpl service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Brand>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Brand> findById(@PathVariable UUID id) {
        Optional<Brand> brandOptional = service.findById(id);
        if (brandOptional.isPresent()) {
            return ResponseEntity.ok(brandOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }



    @PostMapping
    public ResponseEntity<Brand> create (@RequestBody Brand brand) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(brand));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Brand> update (@PathVariable UUID id, @RequestBody Brand brand) {
        Optional<Brand> brandOptional = service.findById(id);
        if (brandOptional.isPresent()) {
            Brand brandToUpdate = brandOptional.orElseThrow();
            brandToUpdate.setName(brand.getName());

            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(brandToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Brand> deleteById(@PathVariable UUID id) {
        Optional<Brand> brandOptional = service.findById(id);
        if (brandOptional.isPresent()) {
            Brand brandDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(brandDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
