package com.isaac.mr_carwash.backend.service;

import com.isaac.mr_carwash.backend.address.Address;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1.0.0/service")
public class ServiceController {
    final private ServiceServiceImpl service;

    public ServiceController(ServiceServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Service>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Service> findById(@PathVariable int id) {
        Optional<Service> serviceOptional = service.findById(id);
        if (serviceOptional.isPresent()) {
            return ResponseEntity.ok(serviceOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<Service>> findByName(@PathVariable String name) {
        return ResponseEntity.ok(service.findByName(name));
    }

    @PostMapping()
    public ResponseEntity<Service> create(@RequestBody Service service) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.service.save(service));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Service> update(@PathVariable int id, @RequestBody Service service) {
        Optional<Service> serviceOptional = this.service.findById(id);
        if (serviceOptional.isPresent()) {
            Service serviceToUpdate = serviceOptional.orElseThrow();
            serviceToUpdate.setName(service.getName());
            serviceToUpdate.setDescription(service.getDescription());
            serviceToUpdate.setBasePrice(service.getBasePrice());

            return ResponseEntity.status(HttpStatus.CREATED).body(this.service.save(serviceToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Service> deleteById(@PathVariable int id) {
        Optional<Service> serviceOptional = service.findById(id);
        if (serviceOptional.isPresent()) {
            Service serviceDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(serviceDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
