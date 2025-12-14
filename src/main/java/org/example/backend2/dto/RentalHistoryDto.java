package org.example.backend2.dto;

import java.time.LocalDate;

public record RentalHistoryDto(
        String id,
        LocalDate createdDate,
        ActionDto action,
        DeviceDto device
) {}
