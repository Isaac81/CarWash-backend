package com.isaac.mr_carwash.backend.service_performed;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ServicePerformedRepository extends CrudRepository<ServicePerformed, UUID> {
}
