package org.example.backend2.repository.sql.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "rental_history")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class RentalHistoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_date", nullable = false)
    private LocalDate createdDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "person_id")
    private PersonEntity person;

    @ManyToOne(optional = false)
    @JoinColumn(name = "device_id")
    private DeviceEntity device;

    @ManyToOne(optional = false)
    @JoinColumn(name = "action_id")
    private ActionEntity action;
}
