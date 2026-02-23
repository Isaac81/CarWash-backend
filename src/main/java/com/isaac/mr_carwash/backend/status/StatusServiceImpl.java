package com.isaac.mr_carwash.backend.status;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class StatusServiceImpl implements StatusService {
    final private StatusRepository repository;

    public StatusServiceImpl(StatusRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Status> findAll() {
        return (List<Status>) repository.findAll();
    }

    @Override
    public Optional<Status> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public Status save(Status status) {
        return repository.save(status);
    }

    @Override
    public Optional<Status> deleteById(UUID id) {
        Optional<Status> statusDeleted = repository.findById(id);
        repository.deleteById(id);
        return statusDeleted;
    }
}
