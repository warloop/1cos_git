package org.example.backend2.repository.port;







import org.example.backend2.domain.Person;
import org.example.backend2.domain.PersonHistory;

import java.util.List;
import java.util.Optional;

public interface PersonHistoryRepositoryPort {

    List<PersonHistory> findAll();
    Optional<PersonHistory> findById(String id);
    PersonHistory save(PersonHistory history);
    void deleteById(String id);

    List<PersonHistory> findByPerson(Person person);
}
