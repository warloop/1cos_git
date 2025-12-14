package org.example.backend2.repository.sql.jpa;

import org.example.backend2.repository.sql.entity.DeviceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceJpaRepository
        extends JpaRepository<DeviceEntity, Long> {
}
