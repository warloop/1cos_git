package org.example.backend2.repository.port;




import org.example.backend2.domain.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentRepositoryPort {

    List<Department> findAll();
    Optional<Department> findById(String id);
    Department save(Department department);
    void deleteById(String id);

    Department assignSite(String departmentId, String siteId);
}

