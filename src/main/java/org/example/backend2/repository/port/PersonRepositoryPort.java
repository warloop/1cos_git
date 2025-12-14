package org.example.backend2.repository.port;





import org.example.backend2.domain.Person;

import java.util.List;
import java.util.Optional;

public interface PersonRepositoryPort {

    List<Person> findAll();
    Optional<Person> findById(String id);
    Person save(Person person);
    void deleteById(String id);

    Person assignDepartment(String personId, String departmentId);
    Person changeAccessLevel(String personId, String accessLevelId);
}
