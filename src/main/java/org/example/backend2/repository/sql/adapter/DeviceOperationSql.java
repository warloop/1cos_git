package org.example.backend2.repository.sql.adapter;

import jakarta.transaction.Transactional;
import org.example.backend2.domain.Device;
import org.example.backend2.repository.port.DeviceOperationPort;
import org.example.backend2.repository.sql.entity.*;
import org.example.backend2.repository.sql.jpa.*;
import org.example.backend2.repository.sql.mapper.DeviceMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;


@Repository
@Profile("sql")
@Transactional
public class DeviceOperationSql implements DeviceOperationPort {

    private final DeviceJpaRepository deviceJpa;
    private final PersonJpaRepository personJpa;
    private final StatusJpaRepository statusJpa;
    private final ActionJpaRepository actionJpa;
    private final RentalHistoryJpaRepository rentalJpa;

    public DeviceOperationSql(
            DeviceJpaRepository deviceJpa,
            PersonJpaRepository personJpa,
            StatusJpaRepository statusJpa,
            ActionJpaRepository actionJpa,
            RentalHistoryJpaRepository rentalJpa
    ) {
        this.deviceJpa = deviceJpa;
        this.personJpa = personJpa;
        this.statusJpa = statusJpa;
        this.actionJpa = actionJpa;
        this.rentalJpa = rentalJpa;
    }

    @Override
    public Device rent(String deviceId, String personId) {

        DeviceEntity device =
                deviceJpa.findById(Long.valueOf(deviceId)).orElseThrow();

        PersonEntity person =
                personJpa.findById(Long.valueOf(personId)).orElseThrow();


        if (person.getAccessLevel().getId() < device.getAccessLevel().getId()) {
            throw new RuntimeException("Brak uprawnień");
        }

        StatusEntity rented =
                statusJpa.findByName("RENTED").orElseThrow();

        ActionEntity rentAction =
                actionJpa.findByName("RENT").orElseThrow();

        device.setStatus(rented);
        deviceJpa.save(device);

        rentalJpa.save(new RentalHistoryEntity(
                null,
                LocalDate.now(),
                person,
                device,
                rentAction
        ));

        return DeviceMapper.toDomain(device);
    }

    @Override
    public Device returnDevice(String deviceId) {

        DeviceEntity device =
                deviceJpa.findById(Long.valueOf(deviceId)).orElseThrow();

        StatusEntity available =
                statusJpa.findByName("AVAILABLE").orElseThrow();

        ActionEntity returnAction =
                actionJpa.findByName("RETURN").orElseThrow();

        RentalHistoryEntity last =
                rentalJpa.findTopByDeviceOrderByCreatedDateDesc(device);

        PersonEntity lastPerson =
                last != null ? last.getPerson() : null;

        device.setStatus(available);
        deviceJpa.save(device);

        rentalJpa.save(new RentalHistoryEntity(
                null,
                LocalDate.now(),
                lastPerson,
                device,
                returnAction
        ));

        return DeviceMapper.toDomain(device);
    }
}
