package org.example.backend2.repository.sql.mapper;


import org.example.backend2.domain.DepartmentName;
import org.example.backend2.repository.sql.entity.DepartmentNameEntity;

public class DepartmentNameMapper {

    public static DepartmentName toDomain(DepartmentNameEntity e) {
        if (e == null) return null;

        DepartmentName d = new DepartmentName();
        d.setId(String.valueOf(e.getId()));
        d.setName(e.getName());
        return d;
    }

    public static DepartmentNameEntity toEntity(DepartmentName d) {
        if (d == null) return null;

        DepartmentNameEntity e = new DepartmentNameEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setName(d.getName());
        return e;
    }
}
