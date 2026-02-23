package com.isaac.mr_carwash.backend.role;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/role")
public class RoleController {
    final private RoleServiceImpl service;

    public RoleController(RoleServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Role>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Role> findById(@PathVariable UUID id) {
        Optional<Role> optionalRole = service.findById(id);
        if (optionalRole.isPresent()) {
            return ResponseEntity.ok(service.findById(id).orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<Role> create(@RequestBody Role role) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(role));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Role> update(@PathVariable UUID id, @RequestBody Role role) {
        Optional<Role> roleOptional = service.findById(id);
        if (roleOptional.isPresent()) {
            Role roleToUpdate = roleOptional.orElseThrow();
            roleToUpdate.setName(role.getName());
            return ResponseEntity.ok(service.findById(id).orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Role> deleteById(@PathVariable UUID id) {
        Optional<Role> roleOptional = service.findById(id);
        if(roleOptional.isPresent()){
            Role roleDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(roleDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
