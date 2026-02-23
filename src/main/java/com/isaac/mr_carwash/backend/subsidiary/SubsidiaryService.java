package com.isaac.mr_carwash.backend.subsidiary;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SubsidiaryService {
    List<Subsidiary> findAll();
    Optional<Subsidiary> findById(UUID id);
    Subsidiary save(Subsidiary subsidiary);
    Optional<Subsidiary> deleteById(UUID id);
}
