package com.isaac.mr_carwash.backend.color;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ColorRepository extends CrudRepository<Color, UUID> {
    Optional<Color> findByHexCode(String hexCode);
}
