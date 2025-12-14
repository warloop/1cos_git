package org.example.backend2.repository.port;




import org.example.backend2.domain.Status;

import java.util.List;
import java.util.Optional;

public interface StatusRepositoryPort {

    List<Status> findAll();
    Optional<Status> findById(String id);
    Optional<Status> findByName(String name);

    Status save(Status status);
    void deleteById(String id);
}
