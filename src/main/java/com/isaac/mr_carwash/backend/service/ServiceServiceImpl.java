package com.isaac.mr_carwash.backend.service;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Service
public class ServiceServiceImpl implements ServiceService {
    final private ServiceRepository repository;

    public ServiceServiceImpl(ServiceRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Service> findAll() {
        return (List<Service>) repository.findAll();
    }

    @Override
    public Optional<Service> findById(int id) {
        return repository.findById(id);
    }

    @Override
    public List<Service> findByName(String name) {
        return repository.findByName(name);
    }

    @Override
    public Service save(Service service) {
        return repository.save(service);
    }

    @Override
    public Optional<Service> deleteById(int id) {
        Optional<Service> serviceOptional = repository.findById(id);
        repository.deleteById(id);
        return serviceOptional;
    }
}
