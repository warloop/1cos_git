package org.example.backend2.repository.mongo.mapper;

import org.bson.types.ObjectId;
import org.example.backend2.domain.*;
import org.example.backend2.repository.mongo.entity.DeviceDocument;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.springframework.stereotype.Component;

@Component
public class DeviceMongoMapper {

    public Device toDomain(DeviceDocument doc) {
        if (doc == null) return null;

        Device d = new Device();
        d.setId(doc.getId().toHexString());
        d.setName(doc.getName());
        d.setCreatedDate(doc.getCreatedDate());
        d.setChangedDate(doc.getChangedDate());

        d.setAccessLevel(toAccessLevel(doc.getAccessLevel()));
        d.setManufacturer(toManufacturer(doc.getManufacturer()));
        d.setType(toType(doc.getType()));
        d.setStatus(toStatus(doc.getStatus()));

        return d;
    }

    public DeviceDocument toDocument(Device src) {
        if (src == null) return null;

        DeviceDocument doc = new DeviceDocument();
        doc.setId(src.getId() != null ? new ObjectId(src.getId()) : null);
        doc.setName(src.getName());
        doc.setCreatedDate(src.getCreatedDate());
        doc.setChangedDate(src.getChangedDate());

        doc.setAccessLevel(toAccessLevel(src.getAccessLevel()));
        doc.setManufacturer(toManufacturer(src.getManufacturer()));
        doc.setType(toType(src.getType()));
        doc.setStatus(toStatus(src.getStatus()));

        return doc;
    }


    public AccessLevel toAccessLevel(DeviceDocument.AccessLevel src) {
        if (src == null) return null;
        return new AccessLevel(src.getId(), src.getName());
    }

    public Manufacturer toManufacturer(DeviceDocument.Manufacturer src) {
        if (src == null) return null;
        return new Manufacturer(src.getId(), src.getName(), src.getCode());
    }

    public Type toType(DeviceDocument.Type src) {
        if (src == null) return null;
        return new Type(src.getId(), src.getName());
    }

    public Status toStatus(DeviceDocument.Status src) {
        if (src == null) return null;
        return new Status(src.getId(), src.getName());
    }


    public DeviceDocument.AccessLevel toAccessLevel(AccessLevel src) {
        if (src == null) return null;
        DeviceDocument.AccessLevel a = new DeviceDocument.AccessLevel();
        a.setId(src.getId());
        a.setName(src.getName());
        return a;
    }

    public DeviceDocument.Manufacturer toManufacturer(Manufacturer src) {
        if (src == null) return null;
        DeviceDocument.Manufacturer m = new DeviceDocument.Manufacturer();
        m.setId(src.getId());
        m.setName(src.getName());
        m.setCode(src.getCode());
        return m;
    }

    public DeviceDocument.Type toType(Type src) {
        if (src == null) return null;
        DeviceDocument.Type t = new DeviceDocument.Type();
        t.setId(src.getId());
        t.setName(src.getName());
        return t;
    }

    public DeviceDocument.Status toStatus(Status src) {
        if (src == null) return null;
        DeviceDocument.Status s = new DeviceDocument.Status();
        s.setId(src.getId());
        s.setName(src.getName());
        return s;
    }
    public Device toDomainSnapshot(PersonDocument.DeviceSnapshot src) {
        if (src == null) return null;

        Device d = new Device();
        d.setId(src.getId());
        d.setName(src.getName());

        if (src.getManufacturer() != null) {
            Manufacturer m = new Manufacturer();
            m.setId(src.getManufacturer().getId());
            m.setName(src.getManufacturer().getName());
            m.setCode(src.getManufacturer().getCode());
            d.setManufacturer(m);
        }

        if (src.getType() != null) {
            Type t = new Type();
            t.setId(src.getType().getId());
            t.setName(src.getType().getName());
            d.setType(t);
        }

        if (src.getStatus() != null) {
            Status s = new Status();
            s.setId(src.getStatus().getId());
            s.setName(src.getStatus().getName());
            d.setStatus(s);
        }

        return d;
    }

    public PersonDocument.DeviceSnapshot toSnapshot(DeviceDocument device) {
        if (device == null) return null;

        PersonDocument.DeviceSnapshot s =
                new PersonDocument.DeviceSnapshot();

        s.setId(device.getId().toHexString());
        s.setName(device.getName());

        if (device.getManufacturer() != null) {
            PersonDocument.Manufacturer m =
                    new PersonDocument.Manufacturer();
            m.setId(device.getManufacturer().getId());
            m.setName(device.getManufacturer().getName());
            m.setCode(device.getManufacturer().getCode());
            s.setManufacturer(m);
        }

        if (device.getType() != null) {
            PersonDocument.Type t = new PersonDocument.Type();
            t.setId(device.getType().getId());
            t.setName(device.getType().getName());
            s.setType(t);
        }

        if (device.getStatus() != null) {
            PersonDocument.Status st = new PersonDocument.Status();
            st.setId(device.getStatus().getId());
            st.setName(device.getStatus().getName());
            s.setStatus(st);
        }

        return s;
    }


}
