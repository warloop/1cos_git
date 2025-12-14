package org.example.backend2.service;


import org.example.backend2.domain.Action;
import org.example.backend2.repository.port.ActionRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActionService {

    private final ActionRepositoryPort repository;

    public ActionService(ActionRepositoryPort repository) {
        this.repository = repository;
    }

    public List<Action> findAll() {
        return repository.findAll();
    }

    public Optional<Action> findById(String id) {
        return repository.findById(id);
    }

    public Action save(Action action) {
        return repository.save(action);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
