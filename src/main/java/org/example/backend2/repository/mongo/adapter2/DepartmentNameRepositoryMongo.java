package org.example.backend2.repository.mongo.adapter2;

import org.example.backend2.domain.DepartmentName;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.example.backend2.repository.mongo.mapper.PersonMongoMapper;
import org.example.backend2.repository.port.DepartmentNameRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@Profile("mongo")
public class DepartmentNameRepositoryMongo
        implements DepartmentNameRepositoryPort {

    private final MongoTemplate mongo;
    private final PersonMongoMapper personMapper;

    public DepartmentNameRepositoryMongo(
            MongoTemplate mongo,
            PersonMongoMapper personMapper
    ) {
        this.mongo = mongo;
        this.personMapper = personMapper;
    }

    @Override
    public List<DepartmentName> findAll() {

        Map<String, DepartmentName> result = new HashMap<>();

        for (PersonDocument p : mongo.findAll(PersonDocument.class)) {
            if (p.getDepartment() == null) continue;

            DepartmentName dn =
                    personMapper.toDepartmentName(p.getDepartment());

            if (dn != null) {
                result.put(dn.getId(), dn);
            }
        }

        return new ArrayList<>(result.values());
    }

    @Override
    public Optional<DepartmentName> findById(String id) {

        Query q = Query.query(
                Criteria.where("department.id").is(id)
        );

        PersonDocument p = mongo.findOne(q, PersonDocument.class);
        if (p == null || p.getDepartment() == null) {
            return Optional.empty();
        }

        return Optional.ofNullable(
                personMapper.toDepartmentName(p.getDepartment())
        );
    }

    @Override
    public DepartmentName save(DepartmentName departmentName) {

        if (departmentName.getId() == null) {
            departmentName.setId(UUID.randomUUID().toString());
        }

        Query q = Query.query(
                Criteria.where("department.id").is(departmentName.getId())
        );

        Update u = new Update()
                .set("department.name", departmentName.getName());

        mongo.updateMulti(q, u, PersonDocument.class);

        return departmentName;
    }

    @Override
    public void deleteById(String id) {

        Query q = Query.query(
                Criteria.where("department.id").is(id)
        );

        Update u = new Update().unset("department");

        mongo.updateMulti(q, u, PersonDocument.class);
    }
}
