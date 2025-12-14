package org.example.backend2.repository.mongo.adapter2;

import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.example.backend2.domain.Person;
import org.example.backend2.domain.PersonHistory;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.example.backend2.repository.mongo.mapper.PersonMongoMapper;
import org.example.backend2.repository.mongo.repository.PersonMongoRepository;
import org.example.backend2.repository.port.PersonHistoryRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;
@Repository
@Profile("mongo")
@RequiredArgsConstructor
public class PersonHistoryRepositoryMongo
        implements PersonHistoryRepositoryPort {

    private final PersonMongoRepository personRepository;
    private final PersonMongoMapper personMapper;

    @Override
    public List<PersonHistory> findAll() {
        return personRepository.findAll()
                .stream()
                .flatMap(p -> Optional.ofNullable(p.getHistory()).stream())
                .flatMap(List::stream)
                .map(personMapper::toPersonHistory)
                .toList();
    }

    @Override
    public Optional<PersonHistory> findById(String id) {
        return personRepository.findAll()
                .stream()
                .flatMap(p -> Optional.ofNullable(p.getHistory()).stream())
                .flatMap(List::stream)
                .filter(h -> id.equals(h.getId()))
                .findFirst()
                .map(personMapper::toPersonHistory);
    }

    @Override
    public PersonHistory save(PersonHistory history) {
        throw new UnsupportedOperationException(
                "Use save(Person person, PersonHistory history) instead");
    }

    @Override
    public void deleteById(String id) {
        personRepository.findAll().forEach(person -> {
            if (person.getHistory() != null) {
                boolean removed =
                        person.getHistory().removeIf(h -> id.equals(h.getId()));
                if (removed) {
                    personRepository.save(person);
                }
            }
        });
    }

    @Override
    public List<PersonHistory> findByPerson(Person person) {

        if (person == null || person.getId() == null) {
            return List.of();
        }

        ObjectId personId = new ObjectId(person.getId());

        return personRepository.findById(personId)
                .map(PersonDocument::getHistory)
                .stream()
                .flatMap(List::stream)
                .map(personMapper::toPersonHistory)
                .toList();
    }
}
