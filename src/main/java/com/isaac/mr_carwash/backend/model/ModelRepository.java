package com.isaac.mr_carwash.backend.model;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ModelRepository extends CrudRepository<Model, UUID> {
}
