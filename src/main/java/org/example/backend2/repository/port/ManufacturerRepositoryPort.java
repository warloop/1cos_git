package org.example.backend2.repository.port;




import org.example.backend2.domain.Manufacturer;

import java.util.List;
import java.util.Optional;

public interface ManufacturerRepositoryPort {

    List<Manufacturer> findAll();
    Optional<Manufacturer> findById(String id);
    Manufacturer save(Manufacturer manufacturer);
    void deleteById(String id);
}
