package org.example.backend2.repository.sql.adapter;

import org.example.backend2.domain.DepartmentName;
import org.example.backend2.repository.port.DepartmentNameRepositoryPort;
import org.example.backend2.repository.sql.jpa.DepartmentNameJpaRepository;
import org.example.backend2.repository.sql.mapper.DepartmentNameMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
public class DepartmentNameRepositorySql
        implements DepartmentNameRepositoryPort {

    private final DepartmentNameJpaRepository jpa;

    public DepartmentNameRepositorySql(DepartmentNameJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<DepartmentName> findAll() {
        return jpa.findAll().stream()
                .map(DepartmentNameMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<DepartmentName> findById(String id) {
        return jpa.findById(Long.valueOf(id))
                .map(DepartmentNameMapper::toDomain);
    }

    @Override
    public DepartmentName save(DepartmentName d) {
        return DepartmentNameMapper.toDomain(
                jpa.save(
                        DepartmentNameMapper.toEntity(d)
                )
        );
    }

    @Override
    public void deleteById(String id) {
        jpa.deleteById(Long.valueOf(id));
    }
}

