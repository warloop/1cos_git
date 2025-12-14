package org.example.backend2.repository.sql.adapter;


import org.example.backend2.domain.Department;
import org.example.backend2.domain.DepartmentHistory;
import org.example.backend2.repository.port.DepartmentHistoryRepositoryPort;
import org.example.backend2.repository.sql.entity.DepartmentEntity;
import org.example.backend2.repository.sql.entity.DepartmentHistoryEntity;
import org.example.backend2.repository.sql.jpa.DepartmentHistoryJpaRepository;
import org.example.backend2.repository.sql.jpa.DepartmentJpaRepository;
import org.example.backend2.repository.sql.mapper.DepartmentHistoryMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
public class DepartmentHistoryRepositorySql
        implements DepartmentHistoryRepositoryPort {

    private final DepartmentHistoryJpaRepository jpa;
    private final DepartmentJpaRepository departmentJpa;

    public DepartmentHistoryRepositorySql(
            DepartmentHistoryJpaRepository jpa,
            DepartmentJpaRepository departmentJpa) {
        this.jpa = jpa;
        this.departmentJpa = departmentJpa;
    }

    @Override
    public List<DepartmentHistory> findAll() {
        return jpa.findAll().stream()
                .map(DepartmentHistoryMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<DepartmentHistory> findById(String id) {
        return jpa.findById(Long.valueOf(id))
                .map(DepartmentHistoryMapper::toDomain);
    }

    @Override
    public DepartmentHistory save(DepartmentHistory h) {
        DepartmentHistoryEntity entity =
                DepartmentHistoryMapper.toEntity(h);


        if (h.getDepartment() != null) {
            DepartmentEntity dep =
                    departmentJpa.findById(
                            Long.valueOf(h.getDepartment().getId())
                    ).orElseThrow();

            entity.setDepartment(dep);
        }

        return DepartmentHistoryMapper.toDomain(
                jpa.save(entity)
        );
    }

    @Override
    public void deleteById(String id) {
        jpa.deleteById(Long.valueOf(id));
    }

    @Override
    public List<DepartmentHistory> findByDepartment(Department department) {
        DepartmentEntity dep =
                departmentJpa.findById(
                        Long.valueOf(department.getId())
                ).orElseThrow();

        return jpa.findByDepartment(dep).stream()
                .map(DepartmentHistoryMapper::toDomain)
                .toList();
    }
}

