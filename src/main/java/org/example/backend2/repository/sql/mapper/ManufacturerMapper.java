package org.example.backend2.repository.sql.mapper;


import org.example.backend2.domain.Manufacturer;
import org.example.backend2.repository.sql.entity.ManufacturerEntity;

public class ManufacturerMapper {

    public static Manufacturer toDomain(ManufacturerEntity e) {
        if (e == null) return null;

        Manufacturer m = new Manufacturer();
        m.setId(String.valueOf(e.getId()));
        m.setName(e.getName());
        m.setCode(e.getCode());
        return m;
    }

    public static ManufacturerEntity toEntity(Manufacturer d) {
        if (d == null) return null;

        ManufacturerEntity e = new ManufacturerEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setName(d.getName());
        e.setCode(d.getCode());
        return e;
    }
}
