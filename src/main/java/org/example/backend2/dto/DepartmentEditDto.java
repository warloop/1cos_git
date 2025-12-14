package org.example.backend2.dto;


public record DepartmentEditDto(
        String name,
        String room,
        Integer floor,
        String siteId
) {}
