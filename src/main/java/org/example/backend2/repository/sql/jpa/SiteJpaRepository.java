package org.example.backend2.repository.sql.jpa;

import org.example.backend2.repository.sql.entity.SiteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SiteJpaRepository
        extends JpaRepository<SiteEntity, Long> {
}

