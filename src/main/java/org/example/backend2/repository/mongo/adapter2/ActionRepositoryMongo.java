package org.example.backend2.repository.mongo.adapter2;

import org.example.backend2.domain.Action;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.example.backend2.repository.mongo.mapper.PersonMongoMapper;
import org.example.backend2.repository.port.ActionRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import java.util.*;
@Repository
@Profile("mongo")
public class ActionRepositoryMongo implements ActionRepositoryPort {

    private final MongoTemplate mongo;
    private final PersonMongoMapper personMapper;

    public ActionRepositoryMongo(
            MongoTemplate mongo,
            PersonMongoMapper personMapper
    ) {
        this.mongo = mongo;
        this.personMapper = personMapper;
    }

    @Override
    public List<Action> findAll() {

        Set<Action> result = new HashSet<>();

        List<PersonDocument> persons = mongo.findAll(PersonDocument.class);

        for (PersonDocument p : persons) {
            if (p.getRentalHistory() == null) continue;

            p.getRentalHistory().forEach(rh -> {
                if (rh.getAction() != null) {
                    result.add(personMapper.toAction(rh.getAction()));
                }
            });
        }

        return new ArrayList<>(result);
    }

    @Override
    public Optional<Action> findById(String id) {

        Query q = Query.query(
                Criteria.where("rentalHistory.action.id").is(id)
        );

        PersonDocument p = mongo.findOne(q, PersonDocument.class);

        if (p == null || p.getRentalHistory() == null) {
            return Optional.empty();
        }

        return p.getRentalHistory().stream()
                .map(PersonDocument.RentalHistoryEntry::getAction)
                .filter(a -> a != null && id.equals(a.getId()))
                .findFirst()
                .map(personMapper::toAction);
    }

    @Override
    public Action save(Action action) {

        if (action.getId() == null) {
            action.setId(UUID.randomUUID().toString());
        }

        Query q = Query.query(
                Criteria.where("rentalHistory.action.id").is(action.getId())
        );

        Update u = new Update()
                .set("rentalHistory.$[rh].action.name", action.getName());

        mongo.updateMulti(
                q,
                u.filterArray(Criteria.where("rh.action.id").is(action.getId())),
                PersonDocument.class
        );

        return action;
    }

    @Override
    public void deleteById(String id) {

        Query q = Query.query(
                Criteria.where("rentalHistory.action.id").is(id)
        );

        Update u = new Update()
                .unset("rentalHistory.$[rh].action");

        mongo.updateMulti(
                q,
                u.filterArray(Criteria.where("rh.action.id").is(id)),
                PersonDocument.class
        );
    }
}
