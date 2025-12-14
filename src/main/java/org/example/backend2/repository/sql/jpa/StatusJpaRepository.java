package org.example.backend2.repository.sql.jpa;


import org.example.backend2.repository.sql.entity.StatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StatusJpaRepository
        extends JpaRepository<StatusEntity, Long> {

    Optional<StatusEntity> findByName(String name);
}
