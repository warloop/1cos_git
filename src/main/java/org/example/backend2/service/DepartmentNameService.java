package org.example.backend2.service;

import org.example.backend2.domain.DepartmentName;
import org.example.backend2.repository.port.DepartmentNameRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentNameService {

    private final DepartmentNameRepositoryPort repository;

    public DepartmentNameService(DepartmentNameRepositoryPort repository) {
        this.repository = repository;
    }

    public List<DepartmentName> findAll() {
        return repository.findAll();
    }

    public Optional<DepartmentName> findById(String id) {
        return repository.findById(id);
    }

    public DepartmentName save(DepartmentName departmentName) {
        return repository.save(departmentName);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
