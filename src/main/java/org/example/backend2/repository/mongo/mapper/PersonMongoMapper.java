package org.example.backend2.repository.mongo.mapper;

import org.bson.types.ObjectId;
import org.example.backend2.domain.*;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PersonMongoMapper {

    private final DeviceMongoMapper deviceMapper;

    public PersonMongoMapper(DeviceMongoMapper deviceMapper) {
        this.deviceMapper = deviceMapper;
    }

    public Person toDomain(PersonDocument doc) {
        if (doc == null) return null;

        Person p = new Person();
        p.setId(doc.getId().toHexString());
        p.setName(doc.getName());
        p.setSurname(doc.getSurname());
        p.setBirthDate(doc.getBirthDate());
        p.setEmploymentDate(doc.getEmploymentDate());

        p.setAccessLevel(toAccessLevel(doc.getAccessLevel()));
        p.setDepartment(toDepartment(doc.getDepartment()));

        p.setHistory(
                Optional.ofNullable(doc.getHistory())
                        .orElse(List.of())
                        .stream()
                        .map(h -> toPersonHistory(h, p))
                        .toList()
        );

        p.setRentalHistory(
                Optional.ofNullable(doc.getRentalHistory())
                        .orElse(List.<PersonDocument.RentalHistoryEntry>of())
                        .stream()
                        .map(r -> toRentalHistory(r, p))
                        .toList()
        );


        return p;
    }

    public PersonDocument toDocument(Person src) {
        if (src == null) return null;

        PersonDocument doc = new PersonDocument();
        doc.setId(src.getId() != null ? new ObjectId(src.getId()) : null);
        doc.setName(src.getName());
        doc.setSurname(src.getSurname());
        doc.setBirthDate(src.getBirthDate());
        doc.setEmploymentDate(src.getEmploymentDate());

        doc.setAccessLevel(toAccessLevel(src.getAccessLevel()));
        doc.setDepartment(toDepartment(src.getDepartment()));

        doc.setRentalHistory(
                Optional.ofNullable(src.getRentalHistory())
                        .orElse(List.of())
                        .stream()
                        .map(this::toRentalHistoryDocument)
                        .toList()
        );

        doc.setHistory(
                Optional.ofNullable(src.getHistory())
                        .orElse(List.of())
                        .stream()
                        .map(this::toPersonHistoryDocument)
                        .toList()
        );

        return doc;
    }



    public AccessLevel toAccessLevel(PersonDocument.AccessLevel src) {
        if (src == null) return null;
        return new AccessLevel(src.getId(), src.getName());
    }

    public PersonDocument.AccessLevel toAccessLevel(AccessLevel src) {
        if (src == null) return null;
        PersonDocument.AccessLevel a = new PersonDocument.AccessLevel();
        a.setId(src.getId());
        a.setName(src.getName());
        return a;
    }

    public Department toDepartment(PersonDocument.Department src) {
        if (src == null) return null;

        Department d = new Department();
        d.setId(src.getId());
        d.setRoom(src.getRoom());
        d.setFloor(src.getFloor());

        if (src.getName() != null) {
            d.setDepartmentName(new DepartmentName(src.getId(), src.getName()));
        }

        d.setSite(toSite(src.getSite()));
        return d;
    }

    public PersonDocument.Department toDepartment(Department src) {
        if (src == null) return null;

        PersonDocument.Department d = new PersonDocument.Department();
        d.setId(src.getId());
        d.setRoom(src.getRoom());
        d.setFloor(src.getFloor());

        if (src.getDepartmentName() != null) {
            d.setName(src.getDepartmentName().getName());
        }

        d.setSite(toSite(src.getSite()));
        return d;
    }

    public Site toSite(PersonDocument.Site src) {
        if (src == null) return null;

        Site s = new Site();
        s.setId(src.getId());
        s.setName(src.getName());
        s.setAddress(src.getAddress());
        s.setPostalCode(src.getPostalCode());

        if (src.getCity() != null) {
            s.setCity(new City(src.getCity().getId(), src.getCity().getName()));
        }
        return s;
    }

    public PersonDocument.Site toSite(Site src) {
        if (src == null) return null;

        PersonDocument.Site s = new PersonDocument.Site();
        s.setId(src.getId());
        s.setName(src.getName());
        s.setAddress(src.getAddress());
        s.setPostalCode(src.getPostalCode());

        if (src.getCity() != null) {
            PersonDocument.City c = new PersonDocument.City();
            c.setId(src.getCity().getId());
            c.setName(src.getCity().getName());
            s.setCity(c);
        }
        return s;
    }

    private PersonHistory toPersonHistory(PersonDocument.HistoryEntry src, Person p) {
        PersonHistory h = new PersonHistory();
        h.setId(src.getId());
        h.setMeta(src.getMeta());
        h.setCreatedDate(src.getCreatedDate());
        h.setPerson(p);
        return h;
    }

    private PersonDocument.RentalHistoryEntry toRentalHistoryDocument(RentalHistory src) {
        if (src == null) return null;

        PersonDocument.RentalHistoryEntry r = new PersonDocument.RentalHistoryEntry();
        r.setId(src.getId());
        r.setCreatedDate(src.getCreatedDate());

        if (src.getAction() != null) {
            PersonDocument.Action a = new PersonDocument.Action();
            a.setId(src.getAction().getId());
            a.setName(src.getAction().getName());
            r.setAction(a);
        }

        if (src.getDevice() != null) {
            PersonDocument.DeviceSnapshot d = new PersonDocument.DeviceSnapshot();
            d.setId(src.getDevice().getId());
            d.setName(src.getDevice().getName());

            if (src.getDevice().getManufacturer() != null) {
                PersonDocument.Manufacturer m = new PersonDocument.Manufacturer();
                m.setId(src.getDevice().getManufacturer().getId());
                m.setName(src.getDevice().getManufacturer().getName());
                m.setCode(src.getDevice().getManufacturer().getCode());
                d.setManufacturer(m);
            }

            if (src.getDevice().getType() != null) {
                PersonDocument.Type t = new PersonDocument.Type();
                t.setId(src.getDevice().getType().getId());
                t.setName(src.getDevice().getType().getName());
                d.setType(t);
            }

            if (src.getDevice().getStatus() != null) {
                PersonDocument.Status s = new PersonDocument.Status();
                s.setId(src.getDevice().getStatus().getId());
                s.setName(src.getDevice().getStatus().getName());
                d.setStatus(s);
            }

            r.setDevice(d);
        }

        return r;
    }
    private PersonDocument.HistoryEntry toPersonHistoryDocument(PersonHistory src) {
        if (src == null) return null;

        PersonDocument.HistoryEntry h = new PersonDocument.HistoryEntry();
        h.setId(src.getId());
        h.setMeta(src.getMeta());
        h.setCreatedDate(src.getCreatedDate());
        return h;
    }
    private RentalHistory toRentalHistory(PersonDocument.RentalHistoryEntry src, Person p) {
        if (src == null) return null;

        RentalHistory r = new RentalHistory();
        r.setId(src.getId());
        r.setCreatedDate(src.getCreatedDate());
        r.setPerson(p);

        if (src.getAction() != null) {
            r.setAction(new Action(
                    src.getAction().getId(),
                    src.getAction().getName()
            ));
        }

        if (src.getDevice() != null) {
            r.setDevice(deviceMapper.toDomainSnapshot(src.getDevice()));
        }

        return r;
    }
    public Action toAction(PersonDocument.Action src) {
        if (src == null) return null;

        return new Action(
                src.getId(),
                src.getName()
        );
    }


    public City toCity(PersonDocument.City src) {
        if (src == null) return null;
        return new City(src.getId(), src.getName());
    }

    public DepartmentHistory toDepartmentHistory(
            PersonDocument.HistoryEntry src,
            PersonDocument.Department dep
    ) {
        if (src == null || dep == null) return null;

        DepartmentHistory dh = new DepartmentHistory();
        dh.setId(src.getId());
        dh.setMeta(src.getMeta());
        dh.setCreatedDate(src.getCreatedDate());

        Department d = new Department();
        d.setId(dep.getId());
        d.setRoom(dep.getRoom());
        d.setFloor(dep.getFloor());

        if (dep.getName() != null) {
            d.setDepartmentName(
                    new DepartmentName(dep.getId(), dep.getName())
            );
        }

        dh.setDepartment(d);
        return dh;
    }

    public PersonDocument.HistoryEntry toDepartmentHistoryEmbedded(
            DepartmentHistory src
    ) {
        if (src == null) return null;

        PersonDocument.HistoryEntry e = new PersonDocument.HistoryEntry();
        e.setId(src.getId());
        e.setMeta(src.getMeta());
        e.setCreatedDate(src.getCreatedDate());
        return e;
    }
    public DepartmentName toDepartmentName(PersonDocument.Department src) {
        if (src == null || src.getName() == null) return null;

        return new DepartmentName(
                src.getId(),
                src.getName()
        );
    }
    public PersonHistory toPersonHistory(PersonDocument.HistoryEntry src) {
        if (src == null) return null;

        PersonHistory h = new PersonHistory();
        h.setId(src.getId());
        h.setMeta(src.getMeta());
        h.setCreatedDate(src.getCreatedDate());
        return h;
    }
    public RentalHistory toRentalHistory(PersonDocument.RentalHistoryEntry src) {
        if (src == null) return null;

        RentalHistory r = new RentalHistory();
        r.setId(src.getId());
        r.setCreatedDate(src.getCreatedDate());

        if (src.getAction() != null) {
            r.setAction(new Action(
                    src.getAction().getId(),
                    src.getAction().getName()
            ));
        }

        if (src.getDevice() != null) {
            r.setDevice(deviceMapper.toDomainSnapshot(src.getDevice()));
        }

        return r;
    }


}
