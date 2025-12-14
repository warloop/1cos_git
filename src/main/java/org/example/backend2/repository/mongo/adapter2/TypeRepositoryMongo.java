package org.example.backend2.repository.mongo.adapter2;

import lombok.RequiredArgsConstructor;
import org.example.backend2.domain.Type;
import org.example.backend2.repository.mongo.entity.DeviceDocument;
import org.example.backend2.repository.mongo.mapper.DeviceMongoMapper;
import org.example.backend2.repository.mongo.repository.DeviceMongoRepository;
import org.example.backend2.repository.port.TypeRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
@Profile("mongo")
@RequiredArgsConstructor
public class TypeRepositoryMongo implements TypeRepositoryPort {

    private final DeviceMongoRepository deviceRepository;
    private final DeviceMongoMapper deviceMapper;

    @Override
    public List<Type> findAll() {
        return deviceRepository.findAll()
                .stream()
                .map(DeviceDocument::getType)
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(
                        DeviceDocument.Type::getId,
                        deviceMapper::toType,
                        (a, b) -> a
                ))
                .values()
                .stream()
                .toList();
    }

    @Override
    public Optional<Type> findById(String id) {
        return deviceRepository.findAll()
                .stream()
                .map(DeviceDocument::getType)
                .filter(t -> t != null && id.equals(t.getId()))
                .findFirst()
                .map(deviceMapper::toType);
    }

    @Override
    public Type save(Type type) {
        if (type == null || type.getId() == null) {
            throw new IllegalArgumentException("Type or id is null");
        }

        List<DeviceDocument> devices = deviceRepository.findAll();

        devices.stream()
                .filter(d -> d.getType() != null)
                .filter(d -> type.getId().equals(d.getType().getId()))
                .forEach(d -> d.getType().setName(type.getName()));

        deviceRepository.saveAll(devices);
        return type;
    }

    @Override
    public void deleteById(String id) {
        deviceRepository.findAll().forEach(device -> {
            if (device.getType() != null &&
                    id.equals(device.getType().getId())) {

                device.setType(null);
                deviceRepository.save(device);
            }
        });
    }
}

