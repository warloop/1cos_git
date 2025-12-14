package org.example.backend2.dto;

public record SiteDto(
        String id,
        String name,
        String address,
        String postalCode,
        CityDto city
) {}
