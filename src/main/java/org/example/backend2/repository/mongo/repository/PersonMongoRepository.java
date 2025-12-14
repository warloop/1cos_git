package org.example.backend2.repository.mongo.repository;

import org.bson.types.ObjectId;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonMongoRepository
        extends MongoRepository<PersonDocument, ObjectId> {
}


