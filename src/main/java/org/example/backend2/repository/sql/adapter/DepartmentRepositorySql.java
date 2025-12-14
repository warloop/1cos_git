package org.example.backend2.repository.sql.adapter;


import jakarta.transaction.Transactional;
import org.example.backend2.domain.Department;
import org.example.backend2.repository.port.DepartmentRepositoryPort;
import org.example.backend2.repository.sql.entity.DepartmentEntity;
import org.example.backend2.repository.sql.entity.SiteEntity;
import org.example.backend2.repository.sql.jpa.DepartmentJpaRepository;
import org.example.backend2.repository.sql.jpa.PersonJpaRepository;
import org.example.backend2.repository.sql.jpa.SiteJpaRepository;
import org.example.backend2.repository.sql.mapper.DepartmentMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
public class DepartmentRepositorySql implements DepartmentRepositoryPort {

    private final DepartmentJpaRepository departmentJpa;
    private final SiteJpaRepository siteJpa;
    private final PersonJpaRepository personJpa;

    public DepartmentRepositorySql(
            DepartmentJpaRepository departmentJpa,
            SiteJpaRepository siteJpa,
            PersonJpaRepository personJpa
    ) {
        this.departmentJpa = departmentJpa;
        this.siteJpa = siteJpa;
        this.personJpa = personJpa;
    }

    @Override
    public List<Department> findAll() {
        return departmentJpa.findAll()
                .stream()
                .map(DepartmentMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Department> findById(String id) {
        return departmentJpa.findById(Long.valueOf(id))
                .map(DepartmentMapper::toDomain);
    }

    @Override
    public Department save(Department d) {
        DepartmentEntity entity = DepartmentMapper.toEntity(d);


        if (d.getSite() != null) {
            SiteEntity site = siteJpa.findById(
                    Long.valueOf(d.getSite().getId())
            ).orElseThrow();
            entity.setSite(site);
        }

        if (d.getDepartmentName() != null) {
            entity.setDepartmentName(
                    entity.getDepartmentName()
            );
        }

        return DepartmentMapper.toDomain(
                departmentJpa.save(entity)
        );
    }

    @Override
    @Transactional
    public void deleteById(String id) {

        DepartmentEntity dep = departmentJpa.findById(Long.valueOf(id))
                .orElseThrow();

        // 1) Odłącz osoby od działu
        var persons = personJpa.findByDepartment(dep);
        persons.forEach(p -> p.setDepartment(null));
        personJpa.saveAll(persons);

        // 2) Usuń dział
        departmentJpa.delete(dep);
    }

    @Override
    public Department assignSite(String departmentId, String siteId) {

        DepartmentEntity dep = departmentJpa.findById(
                Long.valueOf(departmentId)
        ).orElseThrow();

        SiteEntity site = siteJpa.findById(
                Long.valueOf(siteId)
        ).orElseThrow();

        dep.setSite(site);
        return DepartmentMapper.toDomain(
                departmentJpa.save(dep)
        );
    }
}
