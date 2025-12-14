package org.example.backend2.repository.mongo.adapter2;

import lombok.RequiredArgsConstructor;
import org.example.backend2.domain.AccessLevel;
import org.example.backend2.repository.mongo.entity.DeviceDocument;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.example.backend2.repository.mongo.mapper.DeviceMongoMapper;
import org.example.backend2.repository.mongo.mapper.PersonMongoMapper;
import org.example.backend2.repository.port.AccessLevelRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@Profile("mongo")
@RequiredArgsConstructor
public class AccessLevelRepositoryMongo implements AccessLevelRepositoryPort {

    private final MongoTemplate mongo;
    private final PersonMongoMapper personMapper;
    private final DeviceMongoMapper deviceMapper;

    @Override
    public List<AccessLevel> findAll() {

        Map<String, AccessLevel> result = new HashMap<>();

        mongo.findAll(PersonDocument.class).forEach(p -> {
            if (p.getAccessLevel() != null) {
                AccessLevel a = personMapper.toAccessLevel(p.getAccessLevel());
                result.put(a.getId(), a);
            }
        });

        mongo.findAll(DeviceDocument.class).forEach(d -> {
            if (d.getAccessLevel() != null) {
                AccessLevel a = deviceMapper.toAccessLevel(d.getAccessLevel());
                result.put(a.getId(), a);
            }
        });

        return new ArrayList<>(result.values());
    }

    @Override
    public Optional<AccessLevel> findById(String id) {

        Query q = Query.query(Criteria.where("accessLevel.id").is(id));

        PersonDocument p = mongo.findOne(q, PersonDocument.class);
        if (p != null && p.getAccessLevel() != null) {
            return Optional.of(personMapper.toAccessLevel(p.getAccessLevel()));
        }

        DeviceDocument d = mongo.findOne(q, DeviceDocument.class);
        if (d != null && d.getAccessLevel() != null) {
            return Optional.of(deviceMapper.toAccessLevel(d.getAccessLevel()));
        }

        return Optional.empty();
    }

    @Override
    public AccessLevel save(AccessLevel accessLevel) {

        if (accessLevel.getId() == null) {
            throw new IllegalArgumentException("AccessLevel.id must not be null");
        }

        Query q = Query.query(
                Criteria.where("accessLevel.id").is(accessLevel.getId())
        );

        Update u = new Update()
                .set("accessLevel.id", accessLevel.getId())
                .set("accessLevel.name", accessLevel.getName());

        mongo.updateMulti(q, u, PersonDocument.class);
        mongo.updateMulti(q, u, DeviceDocument.class);

        return accessLevel;
    }

    @Override
    public void deleteById(String id) {

        Query q = Query.query(
                Criteria.where("accessLevel.id").is(id)
        );

        Update u = new Update().unset("accessLevel");

        mongo.updateMulti(q, u, PersonDocument.class);
        mongo.updateMulti(q, u, DeviceDocument.class);
    }
}
