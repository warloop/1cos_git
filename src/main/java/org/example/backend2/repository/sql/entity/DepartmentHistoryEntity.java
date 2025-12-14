package org.example.backend2.repository.sql.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "department_history")
@Data

public class DepartmentHistoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String meta;

    @Column(name = "created_date", nullable = false)
    private LocalDate createdDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "department_id")
    private DepartmentEntity department;
}
