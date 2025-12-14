package org.example.backend2.repository.sql.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "department_names")

public class DepartmentNameEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
