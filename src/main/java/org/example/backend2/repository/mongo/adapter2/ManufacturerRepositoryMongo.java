package org.example.backend2.repository.mongo.adapter2;

import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.example.backend2.domain.Manufacturer;
import org.example.backend2.repository.mongo.entity.DeviceDocument;
import org.example.backend2.repository.mongo.mapper.DeviceMongoMapper;
import org.example.backend2.repository.mongo.repository.DeviceMongoRepository;
import org.example.backend2.repository.port.ManufacturerRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@Profile("mongo")
@RequiredArgsConstructor
public class ManufacturerRepositoryMongo
        implements ManufacturerRepositoryPort {

    private final DeviceMongoRepository deviceRepository;
    private final DeviceMongoMapper deviceMapper;

    @Override
    public List<Manufacturer> findAll() {

        Map<String, Manufacturer> result = new HashMap<>();

        for (DeviceDocument device : deviceRepository.findAll()) {
            DeviceDocument.Manufacturer m = device.getManufacturer();
            if (m != null && m.getId() != null) {
                Manufacturer domain = deviceMapper.toManufacturer(m);
                result.put(domain.getId(), domain);
            }
        }

        return new ArrayList<>(result.values());
    }

    @Override
    public Optional<Manufacturer> findById(String id) {

        return deviceRepository.findAll()
                .stream()
                .map(DeviceDocument::getManufacturer)
                .filter(m -> m != null && id.equals(m.getId()))
                .findFirst()
                .map(deviceMapper::toManufacturer);
    }

    @Override
    public Manufacturer save(Manufacturer manufacturer) {

        if (manufacturer == null || manufacturer.getId() == null) {
            throw new IllegalArgumentException("Manufacturer or id is null");
        }

        List<DeviceDocument> devices = deviceRepository.findAll();

        for (DeviceDocument d : devices) {
            if (d.getManufacturer() != null
                    && manufacturer.getId().equals(d.getManufacturer().getId())) {

                d.setManufacturer(
                        deviceMapper.toManufacturer(manufacturer)
                );
            }
        }

        deviceRepository.saveAll(devices);
        return manufacturer;
    }

    @Override
    public void deleteById(String id) {

        List<DeviceDocument> devices = deviceRepository.findAll();

        for (DeviceDocument d : devices) {
            if (d.getManufacturer() != null
                    && id.equals(d.getManufacturer().getId())) {
                d.setManufacturer(null);
            }
        }

        deviceRepository.saveAll(devices);
    }
}

