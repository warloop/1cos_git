package org.example.backend2.repository.sql.mapper;

import org.example.backend2.domain.Department;
import org.example.backend2.repository.sql.entity.DepartmentEntity;
import org.example.backend2.repository.sql.mapper.DepartmentNameMapper;
import org.example.backend2.repository.sql.mapper.SiteMapper;

public class DepartmentMapper {

    public static Department toDomain(DepartmentEntity e) {
        if (e == null) return null;

        Department d = new Department();
        d.setId(String.valueOf(e.getId()));
        d.setRoom(e.getRoom());
        d.setFloor(e.getFloor());
        d.setDepartmentName(
                DepartmentNameMapper.toDomain(e.getDepartmentName())
        );
        d.setSite(
                SiteMapper.toDomain(e.getSite())
        );
        return d;
    }

    public static DepartmentEntity toEntity(Department d) {
        if (d == null) return null;

        DepartmentEntity e = new DepartmentEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setRoom(d.getRoom());
        e.setFloor(d.getFloor());
        e.setDepartmentName(
                DepartmentNameMapper.toEntity(d.getDepartmentName())
        );
        e.setSite(
                SiteMapper.toEntity(d.getSite())
        );
        return e;
    }
}
