package org.example.backend2.repository.mongo.adapter2;

import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.example.backend2.domain.*;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.example.backend2.repository.mongo.mapper.PersonMongoMapper;
import org.example.backend2.repository.mongo.repository.PersonMongoRepository;
import org.example.backend2.repository.port.RentalHistoryRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Stream;
@Repository
@Profile("mongo")
@RequiredArgsConstructor
public class RentalHistoryRepositoryMongo
        implements RentalHistoryRepositoryPort {

    private final PersonMongoRepository personRepository;
    private final PersonMongoMapper personMapper;

    @Override
    public List<RentalHistory> findAll() {
        return personRepository.findAll()
                .stream()
                .flatMap(this::rentalStream)
                .map(personMapper::toRentalHistory)
                .toList();
    }

    @Override
    public Optional<RentalHistory> findById(String id) {
        ObjectId historyId = new ObjectId(id);

        return personRepository.findAll()
                .stream()
                .flatMap(this::rentalStream)
                .filter(r -> historyId.equals(r.getId()))
                .findFirst()
                .map(personMapper::toRentalHistory);
    }

    @Override
    public List<RentalHistory> findAllOrderByDateDesc() {
        return personRepository.findAll()
                .stream()
                .flatMap(this::rentalStream)
                .sorted(Comparator.comparing(
                        PersonDocument.RentalHistoryEntry::getCreatedDate
                ).reversed())
                .map(personMapper::toRentalHistory)
                .toList();
    }

    @Override
    public List<RentalHistory> findByPersonId(String personId) {
        if (personId == null) return List.of();

        return personRepository.findById(new ObjectId(personId))
                .stream()
                .flatMap(this::rentalStream)
                .map(personMapper::toRentalHistory)
                .toList();
    }

    @Override
    public List<RentalHistory> findByDeviceId(String deviceId) {
        if (deviceId == null) return List.of();

        ObjectId devId = new ObjectId(deviceId);

        return personRepository.findAll()
                .stream()
                .flatMap(this::rentalStream)
                .filter(r -> r.getDevice() != null
                        && devId.equals(r.getDevice().getId()))
                .map(personMapper::toRentalHistory)
                .toList();
    }

    @Override
    public RentalHistory findLastForDevice(Device device) {
        if (device == null || device.getId() == null) return null;

        ObjectId deviceId = new ObjectId(device.getId());

        return personRepository.findAll()
                .stream()
                .flatMap(this::rentalStream)
                .filter(r -> r.getDevice() != null
                        && deviceId.equals(r.getDevice().getId()))
                .max(Comparator.comparing(
                        PersonDocument.RentalHistoryEntry::getCreatedDate
                ))
                .map(personMapper::toRentalHistory)
                .orElse(null);
    }

    @Override
    public RentalHistory save(RentalHistory history) {
        throw new UnsupportedOperationException(
                "RentalHistory must be saved through Person");
    }

    @Override
    public void deleteById(String id) {
        ObjectId historyId = new ObjectId(id);

        personRepository.findAll().forEach(person -> {
            if (person.getRentalHistory() != null) {
                boolean removed = person.getRentalHistory()
                        .removeIf(r -> historyId.equals(r.getId()));
                if (removed) {
                    personRepository.save(person);
                }
            }
        });
    }

    @Override
    public void deleteByPerson(Person person) {
        if (person == null || person.getId() == null) return;

        personRepository.findById(new ObjectId(person.getId()))
                .ifPresent(p -> {
                    p.setRentalHistory(List.of());
                    personRepository.save(p);
                });
    }

    @Override
    public void deleteByDevice(Device device) {
        if (device == null || device.getId() == null) return;

        ObjectId deviceId = new ObjectId(device.getId());

        personRepository.findAll().forEach(person -> {
            if (person.getRentalHistory() != null) {
                boolean changed = person.getRentalHistory()
                        .removeIf(r ->
                                r.getDevice() != null
                                        && deviceId.equals(r.getDevice().getId())
                        );
                if (changed) {
                    personRepository.save(person);
                }
            }
        });
    }

    private Stream<PersonDocument.RentalHistoryEntry> rentalStream(PersonDocument p) {
        return Optional.ofNullable(p.getRentalHistory())
                .stream()
                .flatMap(List::stream);
    }
}

