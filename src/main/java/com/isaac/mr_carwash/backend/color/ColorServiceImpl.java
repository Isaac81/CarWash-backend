package com.isaac.mr_carwash.backend.color;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ColorServiceImpl implements ColorService {
    final private ColorRepository repository;

    public ColorServiceImpl(ColorRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Color> findAll() {
        return (List<Color>) repository.findAll();
    }

    @Override
    public Optional<Color> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public Optional<Color> findByHexCode(String hexCode) {
        return repository.findByHexCode(hexCode);
    }

    @Override
    public Color save(Color color) {
        return repository.save(color);
    }

    @Override
    public Optional<Color> deleteById(UUID id) {
        Optional<Color> colorOptional = repository.findById(id);
        repository.deleteById(id);
        return colorOptional;
    }
}
