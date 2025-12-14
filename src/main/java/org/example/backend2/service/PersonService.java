package org.example.backend2.service;

import org.example.backend2.domain.Person;
import org.example.backend2.repository.port.PersonRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    private final PersonRepositoryPort repository;

    public PersonService(PersonRepositoryPort repository) {
        this.repository = repository;
    }



    public List<Person> findAll() {
        return repository.findAll();
    }

    public Optional<Person> findById(String id) {
        return repository.findById(id);
    }

    public Person save(Person person) {
        return repository.save(person);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }



    public Person assignDepartment(String personId, String departmentId) {
        return repository.assignDepartment(personId, departmentId);
    }

    public Person changeAccessLevel(String personId, String accessLevelId) {
        return repository.changeAccessLevel(personId, accessLevelId);
    }
}
