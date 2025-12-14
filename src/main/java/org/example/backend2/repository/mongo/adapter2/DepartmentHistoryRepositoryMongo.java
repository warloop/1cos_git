package org.example.backend2.repository.mongo.adapter2;

import org.example.backend2.domain.Department;
import org.example.backend2.domain.DepartmentHistory;
import org.example.backend2.domain.DepartmentName;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.example.backend2.repository.mongo.mapper.PersonMongoMapper;
import org.example.backend2.repository.port.DepartmentHistoryRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;
@Repository
@Profile("mongo")
public class DepartmentHistoryRepositoryMongo
        implements DepartmentHistoryRepositoryPort {

    private final MongoTemplate mongo;
    private final PersonMongoMapper personMapper;

    public DepartmentHistoryRepositoryMongo(
            MongoTemplate mongo,
            PersonMongoMapper personMapper
    ) {
        this.mongo = mongo;
        this.personMapper = personMapper;
    }

    @Override
    public List<DepartmentHistory> findAll() {

        List<DepartmentHistory> result = new ArrayList<>();

        for (PersonDocument p : mongo.findAll(PersonDocument.class)) {
            if (p.getDepartment() == null) continue;
            if (p.getDepartment().getHistory() == null) continue;

            for (PersonDocument.HistoryEntry h : p.getDepartment().getHistory()) {
                result.add(
                        personMapper.toDepartmentHistory(h, p.getDepartment())
                );
            }
        }

        return result;
    }

    @Override
    public Optional<DepartmentHistory> findById(String id) {

        Query q = Query.query(
                Criteria.where("department.history.id").is(id)
        );

        PersonDocument p = mongo.findOne(q, PersonDocument.class);
        if (p == null || p.getDepartment() == null) {
            return Optional.empty();
        }

        return p.getDepartment().getHistory().stream()
                .filter(h -> id.equals(h.getId()))
                .findFirst()
                .map(h ->
                        personMapper.toDepartmentHistory(
                                h,
                                p.getDepartment()
                        )
                );
    }

    @Override
    public List<DepartmentHistory> findByDepartment(Department department) {

        if (department == null || department.getId() == null) {
            return List.of();
        }

        Query q = Query.query(
                Criteria.where("department.id").is(department.getId())
        );

        List<DepartmentHistory> result = new ArrayList<>();

        for (PersonDocument p : mongo.find(q, PersonDocument.class)) {
            if (p.getDepartment() == null) continue;
            if (p.getDepartment().getHistory() == null) continue;

            for (PersonDocument.HistoryEntry h : p.getDepartment().getHistory()) {
                result.add(
                        personMapper.toDepartmentHistory(h, p.getDepartment())
                );
            }
        }

        return result;
    }

    @Override
    public DepartmentHistory save(DepartmentHistory history) {

        if (history.getId() == null) {
            history.setId(UUID.randomUUID().toString());
        }

        if (history.getCreatedDate() == null) {
            history.setCreatedDate(LocalDate.now());
        }

        Query q = Query.query(
                Criteria.where("department.id")
                        .is(history.getDepartment().getId())
        );

        Update u = new Update().push(
                "department.history",
                personMapper.toDepartmentHistoryEmbedded(history)
        );

        mongo.updateMulti(q, u, PersonDocument.class);
        return history;
    }

    @Override
    public void deleteById(String id) {

        Query q = Query.query(
                Criteria.where("department.history.id").is(id)
        );

        Update u = new Update().pull(
                "department.history",
                Query.query(Criteria.where("id").is(id))
        );

        mongo.updateMulti(q, u, PersonDocument.class);
    }
}
