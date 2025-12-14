package org.example.backend2.dto;


import jakarta.validation.constraints.NotBlank;

public record AccessLevelCreateDto(
        @NotBlank String name
) {}
