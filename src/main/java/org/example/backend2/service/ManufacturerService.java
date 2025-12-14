package org.example.backend2.service;

import org.example.backend2.domain.Manufacturer;
import org.example.backend2.repository.port.ManufacturerRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ManufacturerService {

    private final ManufacturerRepositoryPort repository;

    public ManufacturerService(ManufacturerRepositoryPort repository) {
        this.repository = repository;
    }

    public List<Manufacturer> findAll() {
        return repository.findAll();
    }

    public Optional<Manufacturer> findById(String id) {
        return repository.findById(id);
    }

    public Manufacturer save(Manufacturer manufacturer) {
        return repository.save(manufacturer);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
