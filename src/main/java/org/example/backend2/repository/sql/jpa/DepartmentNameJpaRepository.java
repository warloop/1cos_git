package org.example.backend2.repository.sql.jpa;


import org.example.backend2.repository.sql.entity.DepartmentNameEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentNameJpaRepository
        extends JpaRepository<DepartmentNameEntity, Long> {
}
