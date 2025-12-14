package org.example.backend2.repository.port;






import org.example.backend2.domain.Department;
import org.example.backend2.domain.DepartmentHistory;

import java.util.List;
import java.util.Optional;

public interface DepartmentHistoryRepositoryPort {

    List<DepartmentHistory> findAll();
    Optional<DepartmentHistory> findById(String id);
    DepartmentHistory save(DepartmentHistory history);
    void deleteById(String id);

    List<DepartmentHistory> findByDepartment(Department department);
}

