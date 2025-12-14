package org.example.backend2.repository.sql.adapter;

import org.example.backend2.domain.Person;
import org.example.backend2.domain.PersonHistory;
import org.example.backend2.repository.port.PersonHistoryRepositoryPort;
import org.example.backend2.repository.sql.entity.PersonEntity;
import org.example.backend2.repository.sql.entity.PersonHistoryEntity;
import org.example.backend2.repository.sql.jpa.PersonHistoryJpaRepository;
import org.example.backend2.repository.sql.jpa.PersonJpaRepository;
import org.example.backend2.repository.sql.mapper.PersonHistoryMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
public class PersonHistoryRepositorySql
        implements PersonHistoryRepositoryPort {

    private final PersonHistoryJpaRepository jpa;
    private final PersonJpaRepository personJpa;

    public PersonHistoryRepositorySql(
            PersonHistoryJpaRepository jpa,
            PersonJpaRepository personJpa
    ) {
        this.jpa = jpa;
        this.personJpa = personJpa;
    }

    @Override
    public List<PersonHistory> findAll() {
        return jpa.findAll().stream()
                .map(PersonHistoryMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<PersonHistory> findById(String id) {
        return jpa.findById(Long.valueOf(id))
                .map(PersonHistoryMapper::toDomain);
    }

    @Override
    public PersonHistory save(PersonHistory h) {
        PersonHistoryEntity entity =
                PersonHistoryMapper.toEntity(h);


        if (h.getPerson() != null) {
            PersonEntity person =
                    personJpa.findById(
                            Long.valueOf(h.getPerson().getId())
                    ).orElseThrow();

            entity.setPerson(person);
        }

        return PersonHistoryMapper.toDomain(
                jpa.save(entity)
        );
    }

    @Override
    public void deleteById(String id) {
        jpa.deleteById(Long.valueOf(id));
    }

    @Override
    public List<PersonHistory> findByPerson(Person person) {
        PersonEntity pe =
                personJpa.findById(
                        Long.valueOf(person.getId())
                ).orElseThrow();

        return jpa.findByPerson(pe).stream()
                .map(PersonHistoryMapper::toDomain)
                .toList();
    }
}

