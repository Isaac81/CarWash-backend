package com.isaac.mr_carwash.backend.status;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface StatusRepository extends CrudRepository<Status, UUID> {
}
