package org.example.backend2.repository.sql.jpa;


import org.example.backend2.repository.sql.entity.CityEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityJpaRepository
        extends JpaRepository<CityEntity, Long> {
}
