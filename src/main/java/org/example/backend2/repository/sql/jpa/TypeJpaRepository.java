package org.example.backend2.repository.sql.jpa;


import org.example.backend2.repository.sql.entity.TypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TypeJpaRepository
        extends JpaRepository<TypeEntity, Long> {
}
