package org.example.backend2.repository.sql.mapper;

import org.example.backend2.domain.Device;
import org.example.backend2.repository.sql.entity.DeviceEntity;
public class DeviceMapper {

    public static Device toDomain(DeviceEntity e) {
        if (e == null) return null;

        Device d = new Device();
        d.setId(String.valueOf(e.getId()));
        d.setName(e.getName());
        d.setAccessLevel(AccessLevelMapper.toDomain(e.getAccessLevel()));
        d.setStatus(StatusMapper.toDomain(e.getStatus()));
        d.setType(TypeMapper.toDomain(e.getType()));
        d.setManufacturer(ManufacturerMapper.toDomain(e.getManufacturer()));
        return d;
    }

    public static DeviceEntity toEntity(Device d) {
        if (d == null) return null;

        DeviceEntity e = new DeviceEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setName(d.getName());
        e.setAccessLevel(AccessLevelMapper.toEntity(d.getAccessLevel()));
        e.setStatus(StatusMapper.toEntity(d.getStatus()));
        e.setType(TypeMapper.toEntity(d.getType()));
        e.setManufacturer(ManufacturerMapper.toEntity(d.getManufacturer()));
        return e;
    }
}
