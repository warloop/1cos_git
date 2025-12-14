package org.example.backend2.domain;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Device {

    private String id;
    private String name;
    private Manufacturer manufacturer;
    private Type type;
    private Status status;
    private AccessLevel accessLevel;

    private LocalDate createdDate;
    private LocalDate changedDate;

}

