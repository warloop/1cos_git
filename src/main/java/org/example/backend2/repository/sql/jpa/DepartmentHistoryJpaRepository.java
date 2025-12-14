package org.example.backend2.repository.sql.jpa;


import org.example.backend2.repository.sql.entity.DepartmentEntity;
import org.example.backend2.repository.sql.entity.DepartmentHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DepartmentHistoryJpaRepository
        extends JpaRepository<DepartmentHistoryEntity, Long> {

    List<DepartmentHistoryEntity> findByDepartment(DepartmentEntity department);
}
