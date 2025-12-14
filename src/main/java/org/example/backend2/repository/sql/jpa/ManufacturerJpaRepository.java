package org.example.backend2.repository.sql.jpa;


import org.example.backend2.repository.sql.entity.ManufacturerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ManufacturerJpaRepository
        extends JpaRepository<ManufacturerEntity, Long> {
}
