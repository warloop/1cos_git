package org.example.backend2.repository.port;




import org.example.backend2.domain.AccessLevel;

import java.util.List;
import java.util.Optional;

public interface AccessLevelRepositoryPort {

    List<AccessLevel> findAll();
    Optional<AccessLevel> findById(String id);
    AccessLevel save(AccessLevel accessLevel);
    void deleteById(String id);
}
