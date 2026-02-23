package com.isaac.mr_carwash.backend.subsidiary;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SubsidiaryRepository extends CrudRepository<Subsidiary, UUID> {
}
