package com.isaac.mr_carwash.backend.type;

import com.isaac.mr_carwash.backend.address.Address;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TypeService {
    List<Type> findAll();
    Optional<Type> findById(int id);
    Type save(Type type);
    Optional<Type> deleteById(int id);
}
