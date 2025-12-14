package org.example.backend2.repository.sql.adapter;

import jakarta.transaction.Transactional;
import org.example.backend2.domain.Person;
import org.example.backend2.repository.port.PersonRepositoryPort;
import org.example.backend2.repository.sql.entity.AccessLevelEntity;
import org.example.backend2.repository.sql.entity.DepartmentEntity;
import org.example.backend2.repository.sql.entity.PersonEntity;
import org.example.backend2.repository.sql.jpa.AccessLevelJpaRepository;
import org.example.backend2.repository.sql.jpa.DepartmentJpaRepository;
import org.example.backend2.repository.sql.jpa.PersonJpaRepository;
import org.example.backend2.repository.sql.jpa.RentalHistoryJpaRepository;
import org.example.backend2.repository.sql.mapper.PersonMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
@Transactional
public class PersonRepositorySql implements PersonRepositoryPort {

    private final PersonJpaRepository personJpa;
    private final DepartmentJpaRepository departmentJpa;
    private final AccessLevelJpaRepository accessJpa;
    private final RentalHistoryJpaRepository rentalJpa;

    public PersonRepositorySql(
            PersonJpaRepository personJpa,
            DepartmentJpaRepository departmentJpa,
            AccessLevelJpaRepository accessJpa,
            RentalHistoryJpaRepository rentalJpa
    ) {
        this.personJpa = personJpa;
        this.departmentJpa = departmentJpa;
        this.accessJpa = accessJpa;
        this.rentalJpa = rentalJpa;
    }

    @Override
    public List<Person> findAll() {
        return personJpa.findAll().stream()
                .map(PersonMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Person> findById(String id) {
        return personJpa.findById(Long.valueOf(id))
                .map(PersonMapper::toDomain);
    }

    @Override
    public Person save(Person p) {
        PersonEntity entity = PersonMapper.toEntity(p);


        if (p.getDepartment() != null) {
            DepartmentEntity dep =
                    departmentJpa.findById(
                            Long.valueOf(p.getDepartment().getId())
                    ).orElseThrow();
            entity.setDepartment(dep);
        }

        if (p.getAccessLevel() != null) {
            AccessLevelEntity level =
                    accessJpa.findById(
                            Long.valueOf(p.getAccessLevel().getId())
                    ).orElseThrow();
            entity.setAccessLevel(level);
        }

        return PersonMapper.toDomain(
                personJpa.save(entity)
        );
    }

    @Override
    public void deleteById(String id) {

        PersonEntity person =
                personJpa.findById(Long.valueOf(id))
                        .orElseThrow();


        rentalJpa.deleteByPerson(person);

        personJpa.delete(person);
    }

    @Override
    public Person assignDepartment(String personId, String departmentId) {

        PersonEntity p =
                personJpa.findById(Long.valueOf(personId))
                        .orElseThrow();

        DepartmentEntity d =
                departmentJpa.findById(Long.valueOf(departmentId))
                        .orElseThrow();

        p.setDepartment(d);
        return PersonMapper.toDomain(
                personJpa.save(p)
        );
    }

    @Override
    public Person changeAccessLevel(String personId, String accessLevelId) {

        PersonEntity p =
                personJpa.findById(Long.valueOf(personId))
                        .orElseThrow();

        AccessLevelEntity a =
                accessJpa.findById(Long.valueOf(accessLevelId))
                        .orElseThrow();

        p.setAccessLevel(a);
        return PersonMapper.toDomain(
                personJpa.save(p)
        );
    }
}
