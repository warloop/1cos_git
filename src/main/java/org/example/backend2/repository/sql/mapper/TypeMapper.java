package org.example.backend2.repository.sql.mapper;


import org.example.backend2.domain.Type;
import org.example.backend2.repository.sql.entity.TypeEntity;

public class TypeMapper {

    public static Type toDomain(TypeEntity e) {
        if (e == null) return null;

        Type t = new Type();
        t.setId(String.valueOf(e.getId()));
        t.setName(e.getName());
        return t;
    }

    public static TypeEntity toEntity(Type d) {
        if (d == null) return null;

        TypeEntity e = new TypeEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setName(d.getName());
        return e;
    }
}
