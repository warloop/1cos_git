package org.example.backend2.repository.sql.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "persons")

public class PersonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String surname;
    private LocalDate birthDate;
    private LocalDate employmentDate;

    @ManyToOne
    private DepartmentEntity department;

    @ManyToOne
    private AccessLevelEntity accessLevel;

    private LocalDate createdDate;
    private LocalDate changedDate;


}
