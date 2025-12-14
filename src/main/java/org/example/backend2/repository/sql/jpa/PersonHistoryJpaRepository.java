package org.example.backend2.repository.sql.jpa;


import org.example.backend2.repository.sql.entity.PersonEntity;
import org.example.backend2.repository.sql.entity.PersonHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonHistoryJpaRepository
        extends JpaRepository<PersonHistoryEntity, Long> {

    List<PersonHistoryEntity> findByPerson(PersonEntity person);
}
