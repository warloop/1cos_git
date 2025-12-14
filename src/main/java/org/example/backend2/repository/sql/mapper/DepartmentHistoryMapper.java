package org.example.backend2.repository.sql.mapper;

import org.example.backend2.domain.DepartmentHistory;
import org.example.backend2.repository.sql.entity.DepartmentHistoryEntity;
import org.example.backend2.repository.sql.mapper.DepartmentMapper;

public class DepartmentHistoryMapper {

    public static DepartmentHistory toDomain(DepartmentHistoryEntity e) {
        if (e == null) return null;

        DepartmentHistory h = new DepartmentHistory();
        h.setId(String.valueOf(e.getId()));
        h.setMeta(e.getMeta());
        h.setCreatedDate(e.getCreatedDate());
        h.setDepartment(
                DepartmentMapper.toDomain(e.getDepartment())
        );
        return h;
    }

    public static DepartmentHistoryEntity toEntity(DepartmentHistory d) {
        if (d == null) return null;

        DepartmentHistoryEntity e = new DepartmentHistoryEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setMeta(d.getMeta());
        e.setCreatedDate(d.getCreatedDate());
        e.setDepartment(
                DepartmentMapper.toEntity(d.getDepartment())
        );
        return e;
    }
}
