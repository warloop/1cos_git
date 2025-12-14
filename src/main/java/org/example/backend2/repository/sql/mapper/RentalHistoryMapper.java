package org.example.backend2.repository.sql.mapper;

import org.example.backend2.domain.RentalHistory;
import org.example.backend2.repository.sql.entity.RentalHistoryEntity;
import org.example.backend2.repository.sql.mapper.PersonMapper;
import org.example.backend2.repository.sql.mapper.DeviceMapper;
import org.example.backend2.repository.sql.mapper.ActionMapper;

public class RentalHistoryMapper {

    public static RentalHistory toDomain(RentalHistoryEntity e) {
        if (e == null) return null;

        RentalHistory h = new RentalHistory();
        h.setId(String.valueOf(e.getId()));
        h.setCreatedDate(e.getCreatedDate());
        h.setPerson(PersonMapper.toDomain(e.getPerson()));
        h.setDevice(DeviceMapper.toDomain(e.getDevice()));
        h.setAction(ActionMapper.toDomain(e.getAction()));
        return h;
    }

    public static RentalHistoryEntity toEntity(RentalHistory d) {
        if (d == null) return null;

        RentalHistoryEntity e = new RentalHistoryEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setCreatedDate(d.getCreatedDate());
        e.setPerson(PersonMapper.toEntity(d.getPerson()));
        e.setDevice(DeviceMapper.toEntity(d.getDevice()));
        e.setAction(ActionMapper.toEntity(d.getAction()));
        return e;
    }
}
