package com.isaac.mr_carwash.backend.color;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ColorService {
    List<Color> findAll();
    Optional<Color> findById(UUID id);
    Optional<Color> findByHexCode(String hexCode);
    Color save(Color color);
    Optional<Color> deleteById(UUID id);
}
