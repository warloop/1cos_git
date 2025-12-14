package org.example.backend2.repository.port;




import org.example.backend2.domain.DepartmentName;

import java.util.List;
import java.util.Optional;

public interface DepartmentNameRepositoryPort {

    List<DepartmentName> findAll();
    Optional<DepartmentName> findById(String id);
    DepartmentName save(DepartmentName departmentName);
    void deleteById(String id);
}
