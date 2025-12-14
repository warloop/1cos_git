package org.example.backend2.service;



import org.example.backend2.domain.Person;
import org.example.backend2.domain.PersonHistory;
import org.example.backend2.repository.port.PersonHistoryRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonHistoryService {

    private final PersonHistoryRepositoryPort repository;

    public PersonHistoryService(PersonHistoryRepositoryPort repository) {
        this.repository = repository;
    }

    public List<PersonHistory> getAll() {
        return repository.findAll();
    }

    public PersonHistory getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public PersonHistory save(PersonHistory history) {
        return repository.save(history);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }

    public List<PersonHistory> getByPerson(Person person) {
        return repository.findByPerson(person);
    }
}
