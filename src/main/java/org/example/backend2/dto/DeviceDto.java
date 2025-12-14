package org.example.backend2.dto;

import java.time.LocalDate;

public record DeviceDto(
        String id,
        String name,
        ManufacturerDto manufacturer,
        TypeDto type,
        StatusDto status,
        AccessLevelDto accessLevel,
        LocalDate createdDate,
        LocalDate changedDate
) {}
