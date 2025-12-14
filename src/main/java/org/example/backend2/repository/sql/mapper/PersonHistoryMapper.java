package org.example.backend2.repository.sql.mapper;

import org.example.backend2.domain.PersonHistory;
import org.example.backend2.repository.sql.entity.PersonHistoryEntity;
import org.example.backend2.repository.sql.mapper.PersonMapper;

public class PersonHistoryMapper {

    public static PersonHistory toDomain(PersonHistoryEntity e) {
        if (e == null) return null;

        PersonHistory h = new PersonHistory();
        h.setId(String.valueOf(e.getId()));
        h.setMeta(e.getMeta());
        h.setCreatedDate(e.getCreatedDate());
        h.setPerson(
                PersonMapper.toDomain(e.getPerson())
        );
        return h;
    }

    public static PersonHistoryEntity toEntity(PersonHistory d) {
        if (d == null) return null;

        PersonHistoryEntity e = new PersonHistoryEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setMeta(d.getMeta());
        e.setCreatedDate(d.getCreatedDate());
        e.setPerson(
                PersonMapper.toEntity(d.getPerson())
        );
        return e;
    }
}
