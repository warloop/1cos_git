package org.example.backend2.repository.sql.jpa;

import org.example.backend2.repository.sql.entity.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentJpaRepository
        extends JpaRepository<DepartmentEntity, Long> {
}
