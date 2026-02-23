package com.isaac.mr_carwash.backend.service_performed;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ServicePerformedServiceImpl implements ServicePerformedService {
    final private ServicePerformedRepository repository;

    public ServicePerformedServiceImpl(ServicePerformedRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<ServicePerformed> findAll() {
        return (List<ServicePerformed>) repository.findAll();
    }

    @Override
    public Optional<ServicePerformed> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public ServicePerformed save(ServicePerformed servicePerformed) {
        return repository.save(servicePerformed);
    }

    @Override
    public Optional<ServicePerformed> deleteById(UUID id) {
        Optional<ServicePerformed> servicePerformedOptional = repository.findById(id);
        repository.deleteById(id);
        return servicePerformedOptional;
    }
}
