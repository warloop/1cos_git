package org.example.backend2.repository.sql.mapper;


import org.example.backend2.domain.City;
import org.example.backend2.repository.sql.entity.CityEntity;

public class CityMapper {

    public static City toDomain(CityEntity e) {
        if (e == null) return null;

        City c = new City();
        c.setId(String.valueOf(e.getId()));
        c.setName(e.getName());
        return c;
    }

    public static CityEntity toEntity(City d) {
        if (d == null) return null;

        CityEntity e = new CityEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setName(d.getName());
        return e;
    }
}
