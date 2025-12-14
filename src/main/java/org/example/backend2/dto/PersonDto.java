package org.example.backend2.dto;

import java.time.LocalDate;
import java.util.List;

public record PersonDto(
        String id,
        String name,
        String surname,
        LocalDate birthDate,
        LocalDate employmentDate,
        DepartmentDto department,
        AccessLevelDto accessLevel,
        LocalDate createdDate,
        LocalDate changedDate,
        List<PersonHistoryDto> history,
        List<RentalHistoryDto> rentalHistory
) {}
