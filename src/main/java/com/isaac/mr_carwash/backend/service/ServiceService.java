package com.isaac.mr_carwash.backend.service;

import java.util.List;
import java.util.Optional;

public interface ServiceService {
    List<Service> findAll();
    Optional<Service> findById(int id);
    List<Service> findByName(String name);
    Service save(Service service);
    Optional<Service> deleteById(int id);
}
