package org.example.backend2.repository.port;




import org.example.backend2.domain.City;

import java.util.List;
import java.util.Optional;

public interface CityRepositoryPort {

    List<City> findAll();
    Optional<City> findById(String id);
    City save(City city);
    void deleteById(String id);
}
