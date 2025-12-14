package org.example.backend2.repository.sql.mapper;


import org.example.backend2.domain.Action;
import org.example.backend2.repository.sql.entity.ActionEntity;

public class ActionMapper {

    public static Action toDomain(ActionEntity e) {
        if (e == null) return null;

        Action a = new Action();
        a.setId(String.valueOf(e.getId()));
        a.setName(e.getName());
        return a;
    }

    public static ActionEntity toEntity(Action d) {
        if (d == null) return null;

        ActionEntity e = new ActionEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setName(d.getName());
        return e;
    }
}
