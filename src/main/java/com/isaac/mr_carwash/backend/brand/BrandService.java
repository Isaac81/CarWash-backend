package com.isaac.mr_carwash.backend.brand;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BrandService {
    List<Brand> findAll();
    Optional<Brand> findById(UUID id);
    Brand save(Brand brand);
    Optional<Brand> deleteById(UUID id);
}
