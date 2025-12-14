package org.example.backend2.repository.sql.mapper;

import org.example.backend2.domain.Person;
import org.example.backend2.repository.sql.entity.PersonEntity;
import org.example.backend2.repository.sql.mapper.DepartmentMapper;
import org.example.backend2.repository.sql.mapper.AccessLevelMapper;

public class PersonMapper {

    public static Person toDomain(PersonEntity e) {
        if (e == null) return null;

        Person p = new Person();
        p.setId(String.valueOf(e.getId()));
        p.setName(e.getName());
        p.setSurname(e.getSurname());
        p.setBirthDate(e.getBirthDate());
        p.setEmploymentDate(e.getEmploymentDate());
        p.setCreatedDate(e.getCreatedDate());
        p.setChangedDate(e.getChangedDate());

        p.setDepartment(
                DepartmentMapper.toDomain(e.getDepartment())
        );
        p.setAccessLevel(
                AccessLevelMapper.toDomain(e.getAccessLevel())
        );
        return p;
    }

    public static PersonEntity toEntity(Person d) {
        if (d == null) return null;

        PersonEntity e = new PersonEntity();
        if (d.getId() != null) {
            e.setId(Long.valueOf(d.getId()));
        }
        e.setName(d.getName());
        e.setSurname(d.getSurname());
        e.setBirthDate(d.getBirthDate());
        e.setEmploymentDate(d.getEmploymentDate());
        e.setCreatedDate(d.getCreatedDate());
        e.setChangedDate(d.getChangedDate());

        e.setDepartment(
                DepartmentMapper.toEntity(d.getDepartment())
        );
        e.setAccessLevel(
                AccessLevelMapper.toEntity(d.getAccessLevel())
        );
        return e;
    }
}
