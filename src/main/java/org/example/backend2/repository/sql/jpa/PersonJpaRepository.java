package org.example.backend2.repository.sql.jpa;


import org.example.backend2.repository.sql.entity.DepartmentEntity;
import org.example.backend2.repository.sql.entity.PersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonJpaRepository
        extends JpaRepository<PersonEntity, Long> {
    List<PersonEntity> findByDepartment(DepartmentEntity department);
}
