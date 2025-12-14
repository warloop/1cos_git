package org.example.backend2.repository.mongo.entity;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;

@Document(collection = "devices")
@Data
public class DeviceDocument {

    @Id
    private ObjectId id;

    private String name;
    private LocalDate createdDate;
    private LocalDate changedDate;

    private AccessLevel accessLevel;
    private Manufacturer manufacturer;
    private Type type;
    private Status status;



    @Data
    public static class AccessLevel {
        private String id;
        private String name;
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
