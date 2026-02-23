package com.isaac.mr_carwash.backend.service_performed;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ServicePerformedService {
    List<ServicePerformed> findAll();
    Optional<ServicePerformed> findById(UUID id);
    ServicePerformed save(ServicePerformed employeeService);
    Optional<ServicePerformed> deleteById(UUID id);
}
