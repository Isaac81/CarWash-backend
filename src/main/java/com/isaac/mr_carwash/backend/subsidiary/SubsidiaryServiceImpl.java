package com.isaac.mr_carwash.backend.subsidiary;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SubsidiaryServiceImpl implements SubsidiaryService {
    final private SubsidiaryRepository repository;

    public SubsidiaryServiceImpl(SubsidiaryRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Subsidiary> findAll() {
        return (List<Subsidiary>) repository.findAll();
    }

    @Override
    public Optional<Subsidiary> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public Subsidiary save(Subsidiary subsidiary) {
        return repository.save(subsidiary);
    }

    @Override
    public Optional<Subsidiary> deleteById(UUID id) {
        Optional<Subsidiary> subsidiaryDeleted = repository.findById(id);
        repository.deleteById(id);
        return subsidiaryDeleted;
    }
}
