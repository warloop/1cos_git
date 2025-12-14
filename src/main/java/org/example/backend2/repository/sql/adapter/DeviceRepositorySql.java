package org.example.backend2.repository.sql.adapter;

import org.example.backend2.domain.Device;
import org.example.backend2.repository.port.DeviceRepositoryPort;
import org.example.backend2.repository.sql.entity.AccessLevelEntity;
import org.example.backend2.repository.sql.entity.DeviceEntity;
import org.example.backend2.repository.sql.entity.StatusEntity;
import org.example.backend2.repository.sql.jpa.AccessLevelJpaRepository;
import org.example.backend2.repository.sql.jpa.DeviceJpaRepository;
import org.example.backend2.repository.sql.jpa.StatusJpaRepository;
import org.example.backend2.repository.sql.mapper.DeviceMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
public class DeviceRepositorySql implements DeviceRepositoryPort {

    private final DeviceJpaRepository deviceJpa;
    private final StatusJpaRepository statusJpa;
    private final AccessLevelJpaRepository accessLevelJpa;

    public DeviceRepositorySql(
            DeviceJpaRepository deviceJpa,
            StatusJpaRepository statusJpa,
            AccessLevelJpaRepository accessLevelJpa
    ) {
        this.deviceJpa = deviceJpa;
        this.statusJpa = statusJpa;
        this.accessLevelJpa = accessLevelJpa;
    }

    @Override
    public List<Device> findAll() {
        return deviceJpa.findAll()
                .stream()
                .map(DeviceMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Device> findById(String id) {
        return deviceJpa.findById(Long.valueOf(id))
                .map(DeviceMapper::toDomain);
    }

    @Override
    public Device save(Device d) {
        DeviceEntity entity = DeviceMapper.toEntity(d);


        if (d.getStatus() != null) {
            StatusEntity status = statusJpa.findById(
                    Long.valueOf(d.getStatus().getId())
            ).orElseThrow();
            entity.setStatus(status);
        }

        if (d.getAccessLevel() != null) {
            AccessLevelEntity level = accessLevelJpa.findById(
                    Long.valueOf(d.getAccessLevel().getId())
            ).orElseThrow();
            entity.setAccessLevel(level);
        }

        return DeviceMapper.toDomain(
                deviceJpa.save(entity)
        );
    }

    @Override
    public void deleteById(String id) {
        deviceJpa.deleteById(Long.valueOf(id));
    }
}
