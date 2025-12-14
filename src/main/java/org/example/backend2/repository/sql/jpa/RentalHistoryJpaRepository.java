package org.example.backend2.repository.sql.jpa;


import org.example.backend2.repository.sql.entity.DeviceEntity;
import org.example.backend2.repository.sql.entity.PersonEntity;
import org.example.backend2.repository.sql.entity.RentalHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RentalHistoryJpaRepository
        extends JpaRepository<RentalHistoryEntity, Long> {

    void deleteByPerson(PersonEntity person);
    void deleteByDevice(DeviceEntity device);

    RentalHistoryEntity findTopByDeviceOrderByCreatedDateDesc(DeviceEntity device);

    List<RentalHistoryEntity> findAllByOrderByCreatedDateDesc();
    List<RentalHistoryEntity> findByPersonId(Long personId);
    List<RentalHistoryEntity> findByDeviceId(Long deviceId);
}
