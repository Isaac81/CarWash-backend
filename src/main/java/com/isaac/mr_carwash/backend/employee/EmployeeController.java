package com.isaac.mr_carwash.backend.employee;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/employee")
public class EmployeeController {
    final private EmployeeServiceImpl service;

    public EmployeeController(EmployeeServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Employee>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> findById(@PathVariable UUID id) {
        Optional<Employee> employeeOptional = service.findById(id);
        if (employeeOptional.isPresent()) {
            return ResponseEntity.ok(employeeOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<Employee> create(@RequestBody Employee employee) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(employee));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable UUID id, @RequestBody Employee employee) {
        Optional<Employee> employeeOptional = service.findById(id);
        if (employeeOptional.isPresent()) {
            Employee employeeToUpdate = employeeOptional.orElseThrow();
            employeeToUpdate.setAddress(employee.getAddress());
            employeeToUpdate.setName(employee.getName());
            employeeToUpdate.setMiddleName(employee.getMiddleName());
            employeeToUpdate.setLastname(employee.getLastname());
            employeeToUpdate.setRole(employee.getRole());
            employeeToUpdate.setUsername(employee.getUsername());
            employeeToUpdate.setPassword(employee.getPassword());
            employeeToUpdate.setPhoneNumber(employee.getPhoneNumber());
            employeeToUpdate.setSubsidiary(employee.getSubsidiary());

            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(employeeToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Employee> deleteById(@PathVariable UUID id) {
        Optional<Employee> employeeOptional = service.findById(id);
        if (employeeOptional.isPresent()) {
            Employee employeeDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(employeeDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
