package com.isaac.mr_carwash.backend.status;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StatusService {
    List<Status> findAll();
    Optional<Status> findById(UUID id);
    Status save(Status status);
    Optional<Status> deleteById(UUID id);
}
