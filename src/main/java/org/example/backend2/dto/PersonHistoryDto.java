package org.example.backend2.dto;

import java.time.LocalDate;

public record PersonHistoryDto(
        String id,
        String meta,
        LocalDate createdDate
) {}
