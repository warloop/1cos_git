package org.example.backend2.repository.sql.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "sites")
@Data

public class SiteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;
    private String postalCode;

    @ManyToOne
    @JoinColumn(name = "city_id", nullable = false)
    private CityEntity city;
}
