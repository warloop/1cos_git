package org.example.backend2.service;


import org.example.backend2.domain.Department;
import org.example.backend2.domain.DepartmentHistory;
import org.example.backend2.repository.port.DepartmentHistoryRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentHistoryService {

    private final DepartmentHistoryRepositoryPort repository;

    public DepartmentHistoryService(DepartmentHistoryRepositoryPort repository) {
        this.repository = repository;
    }

    public List<DepartmentHistory> getAll() {
        return repository.findAll();
    }

    public DepartmentHistory getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public DepartmentHistory save(DepartmentHistory h) {
        return repository.save(h);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }

    public List<DepartmentHistory> getByDepartment(Department department) {
        return repository.findByDepartment(department);
    }
}
