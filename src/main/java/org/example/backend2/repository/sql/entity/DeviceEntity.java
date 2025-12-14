package org.example.backend2.repository.sql.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "devices")
@Data

public class DeviceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    private ManufacturerEntity manufacturer;

    @ManyToOne
    private TypeEntity type;

    @ManyToOne
    private StatusEntity status;

    @ManyToOne
    private AccessLevelEntity accessLevel;
}
