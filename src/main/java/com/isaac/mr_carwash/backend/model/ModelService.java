package com.isaac.mr_carwash.backend.model;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ModelService {
    List<Model> findAll();
    Optional<Model> findById(UUID id);
    Model save(Model model);
    Optional<Model> deleteById(UUID id);
}
