package org.example.backend2.service;

import org.example.backend2.domain.Status;
import org.example.backend2.repository.port.StatusRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StatusService {

    private final StatusRepositoryPort repository;

    public StatusService(StatusRepositoryPort repository) {
        this.repository = repository;
    }

    public List<Status> findAll() {
        return repository.findAll();
    }

    public Optional<Status> findById(String id) {
        return repository.findById(id);
    }

    public Status save(Status status) {
        return repository.save(status);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
