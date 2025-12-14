package org.example.backend2.repository.mongo.repository;

import org.example.backend2.repository.mongo.entity.DeviceDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import org.bson.types.ObjectId;


public interface DeviceMongoRepository
        extends MongoRepository<DeviceDocument, ObjectId> {
}
