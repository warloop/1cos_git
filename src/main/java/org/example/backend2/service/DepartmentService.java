package org.example.backend2.service;


import org.example.backend2.domain.Department;
import org.example.backend2.domain.DepartmentName;
import org.example.backend2.domain.Site;
import org.example.backend2.dto.DepartmentEditDto;
import org.example.backend2.repository.port.DepartmentRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepositoryPort repository;

    public DepartmentService(DepartmentRepositoryPort repository) {
        this.repository = repository;
    }

    public List<Department> findAll() {
        return repository.findAll();
    }

    public Optional<Department> findById(String id) {
        return repository.findById(id);
    }

    public Department save(Department department) {
        return repository.save(department);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public Department assignSite(String departmentId, String siteId) {
        return repository.assignSite(departmentId, siteId);
    }


    public DepartmentEditDto update(String id, DepartmentEditDto dto) {

        Department d = repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Department not found"));

        if (d.getDepartmentName() == null) {
            d.setDepartmentName(new DepartmentName(id, dto.name()));
        } else {
            d.getDepartmentName().setName(dto.name());
        }

        d.setRoom(dto.room());
        d.setFloor(dto.floor());

        if (dto.siteId() != null) {
            Site s = new Site();
            s.setId(dto.siteId());
            d.setSite(s);
        } else {
            d.setSite(null);
        }

        Department saved = repository.save(d);

        return new DepartmentEditDto(
                saved.getDepartmentName() != null
                        ? saved.getDepartmentName().getName()
                        : null,
                saved.getRoom(),
                saved.getFloor(),
                saved.getSite() != null ? saved.getSite().getId() : null
        );
    }

}
