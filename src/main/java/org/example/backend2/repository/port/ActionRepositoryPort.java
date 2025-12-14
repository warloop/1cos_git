package org.example.backend2.repository.port;



import org.example.backend2.domain.Action;

import java.util.List;
import java.util.Optional;

public interface ActionRepositoryPort {

    List<Action> findAll();
    Optional<Action> findById(String id);
    Action save(Action action);
    void deleteById(String id);
}
