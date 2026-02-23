package com.isaac.mr_carwash.backend.employee;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EmployeeService {
    List<Employee> findAll();
    Optional<Employee> findById(UUID id);
    Employee save(Employee employee);
    Optional<Employee> deleteById(UUID id);
}
