package com.isaac.mr_carwash.backend.brand;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BrandRepository extends CrudRepository<Brand, UUID> {
}
