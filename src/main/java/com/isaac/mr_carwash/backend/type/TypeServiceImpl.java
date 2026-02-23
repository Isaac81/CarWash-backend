package com.isaac.mr_carwash.backend.type;

import com.isaac.mr_carwash.backend.address.Address;
import org.springframework.stereotype.Service;

import javax.lang.model.element.TypeElement;
import java.util.List;
import java.util.Optional;

@Service
public class TypeServiceImpl implements TypeService {
    final private TypeRepository repository;

    public TypeServiceImpl(TypeRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Type> findAll() {
        return (List<Type>) repository.findAll();
    }

    @Override
    public Optional<Type> findById(int id) {
        return repository.findById(id);
    }

    @Override
    public Type save(Type type) {
        return repository.save(type);
    }

    @Override
    public Optional<Type> deleteById(int id) {
        Optional<Type> typeOptional = repository.findById(id);
        repository.deleteById(id);
        return typeOptional;
    }
}
