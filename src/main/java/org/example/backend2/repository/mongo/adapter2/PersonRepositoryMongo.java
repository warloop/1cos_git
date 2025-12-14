package org.example.backend2.repository.mongo.adapter2;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.example.backend2.domain.*;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.example.backend2.repository.mongo.mapper.PersonMongoMapper;
import org.example.backend2.repository.mongo.repository.PersonMongoRepository;
import org.example.backend2.repository.port.PersonRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
@Profile("mongo")
@RequiredArgsConstructor
public class PersonRepositoryMongo implements PersonRepositoryPort {

    private final PersonMongoRepository personRepository;
    private final MongoTemplate mongoTemplate;
    private final PersonMongoMapper personMapper;

    @PostConstruct
    void debugMongo() {
        System.out.println(">>> MONGO DB NAME = " + mongoTemplate.getDb().getName());
    }

    @Override
    public List<Person> findAll() {
        return personRepository.findAll()
                .stream()
                .map(personMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Person> findById(String id) {
        return personRepository.findById(new ObjectId(id))
                .map(personMapper::toDomain);
    }

    @Override
    public Person save(Person person) {
        PersonDocument document = personMapper.toDocument(person);
        PersonDocument saved = personRepository.save(document);
        return personMapper.toDomain(saved);
    }

    @Override
    public void deleteById(String id) {
        personRepository.deleteById(new ObjectId(id));
    }

    @Override
    public Person assignDepartment(String personId, String departmentId) {

        PersonDocument person = personRepository.findById(new ObjectId(personId))
                .orElseThrow(() -> new IllegalStateException("Person not found"));

        PersonDocument.Department department = new PersonDocument.Department();
        department.setId(departmentId);

        person.setDepartment(department);
        return personMapper.toDomain(personRepository.save(person));
    }

    @Override
    public Person changeAccessLevel(String personId, String accessLevelId) {

        PersonDocument person = personRepository.findById(new ObjectId(personId))
                .orElseThrow(() -> new IllegalStateException("Person not found"));

        PersonDocument.AccessLevel accessLevel = new PersonDocument.AccessLevel();
        accessLevel.setId(accessLevelId);

        person.setAccessLevel(accessLevel);
        return personMapper.toDomain(personRepository.save(person));
    }
}
