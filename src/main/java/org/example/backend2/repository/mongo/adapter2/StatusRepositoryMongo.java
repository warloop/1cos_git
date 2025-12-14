package org.example.backend2.repository.mongo.adapter2;

import lombok.RequiredArgsConstructor;
import org.example.backend2.domain.Status;
import org.example.backend2.repository.mongo.entity.DeviceDocument;
import org.example.backend2.repository.mongo.mapper.DeviceMongoMapper;
import org.example.backend2.repository.mongo.repository.DeviceMongoRepository;
import org.example.backend2.repository.port.StatusRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;
@Repository
@Profile("mongo")
@RequiredArgsConstructor
public class StatusRepositoryMongo implements StatusRepositoryPort {

    private final DeviceMongoRepository deviceRepository;
    private final DeviceMongoMapper deviceMapper;

    @Override
    public List<Status> findAll() {
        return deviceRepository.findAll()
                .stream()
                .map(DeviceDocument::getStatus)
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(
                        DeviceDocument.Status::getId,
                        deviceMapper::toStatus,
                        (a, b) -> a
                ))
                .values()
                .stream()
                .toList();
    }

    @Override
    public Optional<Status> findById(String id) {
        return deviceRepository.findAll()
                .stream()
                .map(DeviceDocument::getStatus)
                .filter(s -> s != null && id.equals(s.getId()))
                .findFirst()
                .map(deviceMapper::toStatus);
    }

    @Override
    public Optional<Status> findByName(String name) {
        return deviceRepository.findAll()
                .stream()
                .map(DeviceDocument::getStatus)
                .filter(s -> s != null && name.equalsIgnoreCase(s.getName()))
                .findFirst()
                .map(deviceMapper::toStatus);
    }

    @Override
    public Status save(Status status) {
        if (status == null || status.getId() == null) {
            throw new IllegalArgumentException("Status or id is null");
        }

        List<DeviceDocument> devices = deviceRepository.findAll();

        devices.stream()
                .filter(d -> d.getStatus() != null)
                .filter(d -> status.getId().equals(d.getStatus().getId()))
                .forEach(d -> d.getStatus().setName(status.getName()));

        deviceRepository.saveAll(devices);
        return status;
    }

    @Override
    public void deleteById(String id) {
        deviceRepository.findAll().forEach(device -> {
            if (device.getStatus() != null &&
                    id.equals(device.getStatus().getId())) {

                device.setStatus(null);
                deviceRepository.save(device);
            }
        });
    }
}
