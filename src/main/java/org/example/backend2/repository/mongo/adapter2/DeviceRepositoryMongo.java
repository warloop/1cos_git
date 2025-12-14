package org.example.backend2.repository.mongo.adapter2;

import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.example.backend2.domain.*;
import org.example.backend2.repository.mongo.entity.DeviceDocument;
import org.example.backend2.repository.mongo.mapper.DeviceMongoMapper;
import org.example.backend2.repository.mongo.repository.DeviceMongoRepository;
import org.example.backend2.repository.port.DeviceRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("mongo")
@RequiredArgsConstructor
public class DeviceRepositoryMongo implements DeviceRepositoryPort {

    private final DeviceMongoRepository mongoRepository;
    private final DeviceMongoMapper deviceMapper;

    @Override
    public List<Device> findAll() {
        return mongoRepository.findAll()
                .stream()
                .map(deviceMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Device> findById(String id) {
        return mongoRepository.findById(new ObjectId(id))
                .map(deviceMapper::toDomain);
    }

    @Override
    public Device save(Device device) {
        DeviceDocument document = deviceMapper.toDocument(device);
        DeviceDocument saved = mongoRepository.save(document);
        return deviceMapper.toDomain(saved);
    }

    @Override
    public void deleteById(String id) {
        mongoRepository.deleteById(new ObjectId(id));
    }
}

