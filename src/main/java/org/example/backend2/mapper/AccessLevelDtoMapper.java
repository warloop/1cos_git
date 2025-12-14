package org.example.backend2.mapper;


import org.example.backend2.domain.AccessLevel;
import org.example.backend2.dto.AccessLevelDto;


import org.springframework.stereotype.Component;

@Component
public class AccessLevelDtoMapper {

    public AccessLevelDto toDto(AccessLevel a) {
        return new AccessLevelDto(
                a.getId(),
                a.getName()
        );
    }

    public AccessLevel toDomain(AccessLevelDto dto) {
        if (dto.getId() == null || dto.getId().isBlank()) {
            throw new IllegalArgumentException("AccessLevel.id must not be null");
        }

        return new AccessLevel(
                dto.getId(),
                dto.getName()
        );
    }
}
