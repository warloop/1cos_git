package org.example.backend2.repository.sql.mapper;


import org.example.backend2.domain.Status;
import org.example.backend2.repository.sql.entity.StatusEntity;

public class StatusMapper {

    public static Status toDomain(StatusEntity e) {
        if (e == null) return null;

        Status s = new Status();
        s.setId(String.valueOf(e.getId()));
        s.setName(e.getName());
        return s;
    }

    public static StatusEntity toEntity(Status d) {
        if (d == null) return null;

        StatusEntity e = new StatusEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setName(d.getName());
        return e;
    }
}
