package org.example.backend2.repository.sql.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "departments")
@Data

public class DepartmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "department_name_id")
    private DepartmentNameEntity departmentName;

    @ManyToOne
    @JoinColumn(name = "site_id")
    private SiteEntity site;

    private String room;
    private Integer floor;
}
