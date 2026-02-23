package com.isaac.mr_carwash.backend.brand;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BrandServiceImpl implements BrandService {
    final private BrandRepository repository;

    public BrandServiceImpl(BrandRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Brand> findAll() {
        return (List<Brand>) this.repository.findAll();
    }

    @Override
    public Optional<Brand> findById(UUID id) {
        return this.repository.findById(id);
    }

    @Override
    public Brand save(Brand brand) {
        return this.repository.save(brand);
    }

    @Override
    public Optional<Brand> deleteById(UUID id) {
        Optional<Brand> brandOptional = repository.findById(id);
        repository.deleteById(id);
        return brandOptional;
    }
}
