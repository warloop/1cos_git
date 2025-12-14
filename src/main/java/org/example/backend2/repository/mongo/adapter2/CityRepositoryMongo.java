package org.example.backend2.repository.mongo.adapter2;


import org.example.backend2.domain.City;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.example.backend2.repository.mongo.mapper.PersonMongoMapper;
import org.example.backend2.repository.port.CityRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import java.util.*;
@Repository
@Profile("mongo")
public class CityRepositoryMongo implements CityRepositoryPort {

    private final MongoTemplate mongo;
    private final PersonMongoMapper personMapper;

    public CityRepositoryMongo(
            MongoTemplate mongo,
            PersonMongoMapper personMapper
    ) {
        this.mongo = mongo;
        this.personMapper = personMapper;
    }

    @Override
    public List<City> findAll() {

        Set<City> result = new HashSet<>();

        List<PersonDocument> persons = mongo.findAll(PersonDocument.class);

        for (PersonDocument p : persons) {
            if (p.getDepartment() == null) continue;
            if (p.getDepartment().getSite() == null) continue;
            if (p.getDepartment().getSite().getCity() == null) continue;

            result.add(
                    personMapper.toCity(
                            p.getDepartment().getSite().getCity()
                    )
            );
        }

        return new ArrayList<>(result);
    }

    @Override
    public Optional<City> findById(String id) {

        Query q = Query.query(
                Criteria.where("department.site.city.id").is(id)
        );

        PersonDocument p = mongo.findOne(q, PersonDocument.class);

        if (p == null
                || p.getDepartment() == null
                || p.getDepartment().getSite() == null
                || p.getDepartment().getSite().getCity() == null) {
            return Optional.empty();
        }

        return Optional.of(
                personMapper.toCity(
                        p.getDepartment().getSite().getCity()
                )
        );
    }

    @Override
    public City save(City city) {

        if (city.getId() == null) {
            city.setId(UUID.randomUUID().toString());
        }

        Query q = Query.query(
                Criteria.where("department.site.city.id").is(city.getId())
        );

        Update u = new Update()
                .set("department.site.city.name", city.getName());

        mongo.updateMulti(q, u, PersonDocument.class);

        return city;
    }

    @Override
    public void deleteById(String id) {

        Query q = Query.query(
                Criteria.where("department.site.city.id").is(id)
        );

        Update u = new Update()
                .unset("department.site.city");

        mongo.updateMulti(q, u, PersonDocument.class);
    }
}
