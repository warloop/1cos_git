package org.example.backend2.repository.sql.jpa;


import org.example.backend2.repository.sql.entity.ActionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ActionJpaRepository
        extends JpaRepository<ActionEntity, Long> {
    Optional<ActionEntity> findByName(String name);
}
