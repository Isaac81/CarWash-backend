package com.isaac.mr_carwash.backend.role;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RoleService {
    List<Role> findAll();
    Optional<Role> findById(UUID id);
    Role save(Role role);
    Optional<Role> deleteById(UUID id);
}
