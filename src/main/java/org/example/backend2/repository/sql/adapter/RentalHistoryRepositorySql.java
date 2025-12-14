package org.example.backend2.repository.sql.adapter;

import jakarta.transaction.Transactional;
import org.example.backend2.domain.Device;
import org.example.backend2.domain.Person;
import org.example.backend2.domain.RentalHistory;
import org.example.backend2.repository.port.RentalHistoryRepositoryPort;
import org.example.backend2.repository.sql.entity.ActionEntity;
import org.example.backend2.repository.sql.entity.DeviceEntity;
import org.example.backend2.repository.sql.entity.PersonEntity;
import org.example.backend2.repository.sql.entity.RentalHistoryEntity;
import org.example.backend2.repository.sql.jpa.ActionJpaRepository;
import org.example.backend2.repository.sql.jpa.DeviceJpaRepository;
import org.example.backend2.repository.sql.jpa.PersonJpaRepository;
import org.example.backend2.repository.sql.jpa.RentalHistoryJpaRepository;
import org.example.backend2.repository.sql.mapper.RentalHistoryMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
@Transactional
public class RentalHistoryRepositorySql
        implements RentalHistoryRepositoryPort {

    private final RentalHistoryJpaRepository rentalJpa;
    private final PersonJpaRepository personJpa;
    private final DeviceJpaRepository deviceJpa;
    private final ActionJpaRepository actionJpa;

    public RentalHistoryRepositorySql(
            RentalHistoryJpaRepository rentalJpa,
            PersonJpaRepository personJpa,
            DeviceJpaRepository deviceJpa,
            ActionJpaRepository actionJpa
    ) {
        this.rentalJpa = rentalJpa;
        this.personJpa = personJpa;
        this.deviceJpa = deviceJpa;
        this.actionJpa = actionJpa;
    }

    @Override
    public List<RentalHistory> findAll() {
        return rentalJpa.findAll().stream()
                .map(RentalHistoryMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<RentalHistory> findById(String id) {
        return rentalJpa.findById(Long.valueOf(id))
                .map(RentalHistoryMapper::toDomain);
    }

    @Override
    public RentalHistory save(RentalHistory h) {

        RentalHistoryEntity entity =
                RentalHistoryMapper.toEntity(h);

        if (h.getPerson() != null) {
            PersonEntity p =
                    personJpa.findById(
                            Long.valueOf(h.getPerson().getId())
                    ).orElseThrow();
            entity.setPerson(p);
        }

        if (h.getDevice() != null) {
            DeviceEntity d =
                    deviceJpa.findById(
                            Long.valueOf(h.getDevice().getId())
                    ).orElseThrow();
            entity.setDevice(d);
        }

        if (h.getAction() != null) {
            ActionEntity a =
                    actionJpa.findById(
                            Long.valueOf(h.getAction().getId())
                    ).orElseThrow();
            entity.setAction(a);
        }

        return RentalHistoryMapper.toDomain(
                rentalJpa.save(entity)
        );
    }

    @Override
    public void deleteById(String id) {
        rentalJpa.deleteById(Long.valueOf(id));
    }

    @Override
    public void deleteByPerson(Person person) {
        PersonEntity pe =
                personJpa.findById(
                        Long.valueOf(person.getId())
                ).orElseThrow();

        rentalJpa.deleteByPerson(pe);
    }

    @Override
    public void deleteByDevice(Device device) {
        DeviceEntity de =
                deviceJpa.findById(
                        Long.valueOf(device.getId())
                ).orElseThrow();

        rentalJpa.deleteByDevice(de);
    }

    @Override
    public RentalHistory findLastForDevice(Device device) {
        DeviceEntity de =
                deviceJpa.findById(
                        Long.valueOf(device.getId())
                ).orElseThrow();

        RentalHistoryEntity e =
                rentalJpa.findTopByDeviceOrderByCreatedDateDesc(de);

        return e != null
                ? RentalHistoryMapper.toDomain(e)
                : null;
    }

    @Override
    public List<RentalHistory> findAllOrderByDateDesc() {
        return rentalJpa.findAllByOrderByCreatedDateDesc()
                .stream()
                .map(RentalHistoryMapper::toDomain)
                .toList();
    }

    @Override
    public List<RentalHistory> findByPersonId(String personId) {
        return rentalJpa.findByPersonId(Long.valueOf(personId))
                .stream()
                .map(RentalHistoryMapper::toDomain)
                .toList();
    }

    @Override
    public List<RentalHistory> findByDeviceId(String deviceId) {
        return rentalJpa.findByDeviceId(Long.valueOf(deviceId))
                .stream()
                .map(RentalHistoryMapper::toDomain)
                .toList();
    }
}
