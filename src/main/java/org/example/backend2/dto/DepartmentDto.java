package org.example.backend2.dto;

public record DepartmentDto(
        String id,
        DepartmentNameDto departmentName,
        SiteDto site,
        String room,
        Integer floor
) {}
