package org.example.backend2.service;

import org.example.backend2.domain.Type;
import org.example.backend2.repository.port.TypeRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TypeService {

    private final TypeRepositoryPort repository;

    public TypeService(TypeRepositoryPort repository) {
        this.repository = repository;
    }

    public List<Type> findAll() {
        return repository.findAll();
    }

    public Optional<Type> findById(String id) {
        return repository.findById(id);
    }

    public Type save(Type type) {
        return repository.save(type);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
