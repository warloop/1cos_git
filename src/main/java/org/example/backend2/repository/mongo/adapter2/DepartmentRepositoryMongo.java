package org.example.backend2.repository.mongo.adapter2;

import org.example.backend2.domain.City;
import org.example.backend2.domain.Department;
import org.example.backend2.domain.DepartmentName;
import org.example.backend2.domain.Site;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.example.backend2.repository.mongo.mapper.PersonMongoMapper;
import org.example.backend2.repository.port.DepartmentRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@Profile("mongo")
public class DepartmentRepositoryMongo
        implements DepartmentRepositoryPort {

    private final MongoTemplate mongo;
    private final PersonMongoMapper personMapper;

    public DepartmentRepositoryMongo(
            MongoTemplate mongo,
            PersonMongoMapper personMapper
    ) {
        this.mongo = mongo;
        this.personMapper = personMapper;
    }

    @Override
    public List<Department> findAll() {

        Map<String, Department> result = new HashMap<>();

        for (PersonDocument p : mongo.findAll(PersonDocument.class)) {
            if (p.getDepartment() == null) continue;

            Department d = personMapper.toDepartment(p.getDepartment());
            result.put(d.getId(), d);
        }

        return new ArrayList<>(result.values());
    }

    @Override
    public Optional<Department> findById(String id) {

        Query q = Query.query(
                Criteria.where("department.id").is(id)
        );

        PersonDocument p = mongo.findOne(q, PersonDocument.class);

        if (p == null || p.getDepartment() == null) {
            return Optional.empty();
        }

        return Optional.of(
                personMapper.toDepartment(p.getDepartment())
        );
    }

    @Override
    public Department save(Department department) {

        if (department.getId() == null) {
            department.setId(UUID.randomUUID().toString());
        }

        Query q = Query.query(
                Criteria.where("department.id").is(department.getId())
        );

        Update u = new Update()
                .set("department.room", department.getRoom())
                .set("department.floor", department.getFloor());

        if (department.getDepartmentName() != null) {
            u.set(
                    "department.name",
                    department.getDepartmentName().getName()
            );
        }

        if (department.getSite() != null) {
            u.set("department.site.id", department.getSite().getId())
                    .set("department.site.name", department.getSite().getName())
                    .set("department.site.address", department.getSite().getAddress())
                    .set("department.site.postalCode", department.getSite().getPostalCode());
        }

        mongo.updateMulti(q, u, PersonDocument.class);
        return department;
    }

    @Override
    public void deleteById(String id) {

        Query q = Query.query(
                Criteria.where("department.id").is(id)
        );

        mongo.updateMulti(
                q,
                new Update().unset("department"),
                PersonDocument.class
        );
    }

    @Override
    public Department assignSite(String departmentId, String siteId) {

        Query q = Query.query(
                Criteria.where("department.id").is(departmentId)
        );

        mongo.updateMulti(
                q,
                new Update().set("department.site.id", siteId),
                PersonDocument.class
        );

        return findById(departmentId).orElseThrow();
    }
}

