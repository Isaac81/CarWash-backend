package com.isaac.mr_carwash.backend.model;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ModelServiceImpl implements ModelService {
     final private ModelRepository repository;

    public ModelServiceImpl(ModelRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Model> findAll() {
        return (List<Model>) repository.findAll();
    }

    @Override
    public Optional<Model> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public Model save(Model model) {
        return repository.save(model);
    }

    @Override
    public Optional<Model> deleteById(UUID id) {
        Optional<Model> modelOptional = repository.findById(id);
        repository.deleteById(id);
        return modelOptional;
    }
}
