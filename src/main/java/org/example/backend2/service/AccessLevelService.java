package org.example.backend2.service;

import org.example.backend2.domain.AccessLevel;
import org.example.backend2.repository.port.AccessLevelRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccessLevelService {

    private final AccessLevelRepositoryPort repository;

    public AccessLevelService(AccessLevelRepositoryPort repository) {
        this.repository = repository;
    }

    public List<AccessLevel> findAll() {
        return repository.findAll();
    }

    public Optional<AccessLevel> findById(String id) {
        return repository.findById(id);
    }

    public AccessLevel save(AccessLevel accessLevel) {
        return repository.save(accessLevel);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
