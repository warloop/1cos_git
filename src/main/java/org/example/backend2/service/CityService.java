package org.example.backend2.service;



import org.example.backend2.domain.City;
import org.example.backend2.repository.port.CityRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CityService {

    private final CityRepositoryPort repository;

    public CityService(CityRepositoryPort repository) {
        this.repository = repository;
    }

    public List<City> findAll() {
        return repository.findAll();
    }

    public Optional<City> findById(String id) {
        return repository.findById(id);
    }

    public City save(City city) {
        return repository.save(city);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }
}

