package org.example.backend2.repository.mongo.entity;

import lombok.Data;
import org.bson.types.ObjectId;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "persons")
@Data
public class PersonDocument {

    @Id
    private ObjectId id;

    private String name;
    private String surname;
    private LocalDate birthDate;
    private LocalDate employmentDate;

    private AccessLevel accessLevel;
    private Department department;

    private List<HistoryEntry> history;
    private List<RentalHistoryEntry> rentalHistory;



    @Data
    public static class AccessLevel {
        private String id;
        private String name;
    }

    @Data
    public static class Department {
        private String id;
        private String name;
        private String room;
        private Integer floor;
        private Site site;
        private List<HistoryEntry> history;
    }

    @Data
    public static class Site {
        private String id;
        private String name;
        private String address;
        private String postalCode;
        private City city;
    }

    @Data
    public static class City {
        private String id;
        private String name;
    }

    @Data
    public static class HistoryEntry {
        private String id;
        private String meta;
        private LocalDate createdDate;
    }

    @Data
    public static class RentalHistoryEntry {
        private String id;
        private LocalDate createdDate;
        private Action action;
        private DeviceSnapshot device;
    }

    @Data
    public static class Action {
        private String id;
        private String name;
    }

    @Data
    public static class DeviceSnapshot {
        private String id;
        private String name;
        private Manufacturer manufacturer;
        private Type type;
        private Status status;
    }

    @Data
    public static class Manufacturer {
        private String id;
        private String name;
        private String code;
    }

    @Data
    public static class Type {
        private String id;
        private String name;
    }

    @Data
    public static class Status {
        private String id;
        private String name;
    }
}
