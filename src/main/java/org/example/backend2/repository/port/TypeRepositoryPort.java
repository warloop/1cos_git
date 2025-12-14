package org.example.backend2.repository.port;



import org.example.backend2.domain.Type;

import java.util.List;
import java.util.Optional;

public interface TypeRepositoryPort {

    List<Type> findAll();
    Optional<Type> findById(String id);

    Type save(Type type);
    void deleteById(String id);
}
