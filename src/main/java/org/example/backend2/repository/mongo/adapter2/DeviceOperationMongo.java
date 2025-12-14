package org.example.backend2.repository.mongo.adapter2;

import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.example.backend2.domain.Device;
import org.example.backend2.repository.mongo.entity.DeviceDocument;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.example.backend2.repository.mongo.mapper.DeviceMongoMapper;
import org.example.backend2.repository.mongo.repository.DeviceMongoRepository;
import org.example.backend2.repository.mongo.repository.PersonMongoRepository;
import org.example.backend2.repository.port.DeviceOperationPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;

@Repository
@Profile("mongo")
@RequiredArgsConstructor
public class DeviceOperationMongo implements DeviceOperationPort {

    private final DeviceMongoRepository deviceRepository;
    private final PersonMongoRepository personRepository;
    private final DeviceMongoMapper deviceMapper;

    @Override
    public Device rent(String deviceId, String personId) {

        ObjectId devId = new ObjectId(deviceId);
        ObjectId perId = new ObjectId(personId);

        DeviceDocument device = deviceRepository.findById(devId)
                .orElseThrow(() -> new IllegalStateException("Device not found"));

        PersonDocument person = personRepository.findById(perId)
                .orElseThrow(() -> new IllegalStateException("Person not found"));

        // zmiana statusu urządzenia
        DeviceDocument.Status status = new DeviceDocument.Status();
        status.setId("STATUS_RENTED");
        status.setName("Rented");

        device.setStatus(status);
        device.setChangedDate(LocalDate.now());
        deviceRepository.save(device);

        // wpis do historii osoby
        PersonDocument.RentalHistoryEntry entry =
                new PersonDocument.RentalHistoryEntry();

        entry.setId(new ObjectId().toHexString());
        entry.setCreatedDate(LocalDate.now());

        PersonDocument.Action action = new PersonDocument.Action();
        action.setId("RENT");
        action.setName("Rent");
        entry.setAction(action);

        entry.setDevice(deviceMapper.toSnapshot(device));

        if (person.getRentalHistory() == null) {
            person.setRentalHistory(new ArrayList<>());
        }

        person.getRentalHistory().add(entry);
        personRepository.save(person);

        return deviceMapper.toDomain(device);
    }


    private PersonDocument.DeviceSnapshot toSnapshot(DeviceDocument device) {

        PersonDocument.DeviceSnapshot snapshot =
                new PersonDocument.DeviceSnapshot();

        snapshot.setId(String.valueOf(device.getId()));
        snapshot.setName(device.getName());

        snapshot.setManufacturer(toManufacturer(device));
        snapshot.setType(toType(device));
        snapshot.setStatus(toStatus(device));

        return snapshot;
    }

    private PersonDocument.Manufacturer toManufacturer(DeviceDocument device) {
        if (device.getManufacturer() == null) return null;

        PersonDocument.Manufacturer m =
                new PersonDocument.Manufacturer();

        m.setId(device.getManufacturer().getId());
        m.setName(device.getManufacturer().getName());
        m.setCode(device.getManufacturer().getCode());

        return m;
    }

    private PersonDocument.Type toType(DeviceDocument device) {
        if (device.getType() == null) return null;

        PersonDocument.Type t = new PersonDocument.Type();
        t.setId(device.getType().getId());
        t.setName(device.getType().getName());

        return t;
    }

    private PersonDocument.Status toStatus(DeviceDocument device) {
        if (device.getStatus() == null) return null;

        PersonDocument.Status s = new PersonDocument.Status();
        s.setId(device.getStatus().getId());
        s.setName(device.getStatus().getName());

        return s;
    }



    private Device toDomain(DeviceDocument doc) {

        Device d = new Device();
        d.setId(doc.getId().toHexString());
        d.setName(doc.getName());

        if (doc.getManufacturer() != null) {
            var m = new org.example.backend2.domain.Manufacturer();
            m.setId(doc.getManufacturer().getId());
            m.setName(doc.getManufacturer().getName());
            m.setCode(doc.getManufacturer().getCode());
            d.setManufacturer(m);
        }

        if (doc.getType() != null) {
            var t = new org.example.backend2.domain.Type();
            t.setId(doc.getType().getId());
            t.setName(doc.getType().getName());
            d.setType(t);
        }

        if (doc.getStatus() != null) {
            var s = new org.example.backend2.domain.Status();
            s.setId(doc.getStatus().getId());
            s.setName(doc.getStatus().getName());
            d.setStatus(s);
        }

        return d;
    }
    @Override
    public Device returnDevice(String deviceId) {

        ObjectId devId = new ObjectId(deviceId);

        DeviceDocument device = deviceRepository.findById(devId)
                .orElseThrow(() -> new IllegalStateException("Device not found"));

        DeviceDocument.Status status = new DeviceDocument.Status();
        status.setId("STATUS_AVAILABLE");
        status.setName("Available");

        device.setStatus(status);
        device.setChangedDate(LocalDate.now());
        deviceRepository.save(device);

        return deviceMapper.toDomain(device);
    }

}
