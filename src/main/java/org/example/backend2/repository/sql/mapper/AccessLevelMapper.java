package org.example.backend2.repository.sql.mapper;


import org.example.backend2.domain.AccessLevel;
import org.example.backend2.repository.sql.entity.AccessLevelEntity;

public class AccessLevelMapper {

    public static AccessLevel toDomain(AccessLevelEntity e) {
        if (e == null) return null;

        AccessLevel a = new AccessLevel();
        a.setId(String.valueOf(e.getId()));
        a.setName(e.getName());
        return a;
    }

    public static AccessLevelEntity toEntity(AccessLevel d) {
        if (d == null) return null;

        AccessLevelEntity e = new AccessLevelEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setName(d.getName());
        return e;
    }
}
