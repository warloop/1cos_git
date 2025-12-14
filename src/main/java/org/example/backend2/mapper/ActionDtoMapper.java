package org.example.backend2.mapper;


import org.example.backend2.domain.Action;
import org.example.backend2.dto.ActionDto;
import org.springframework.stereotype.Component;

@Component
public class ActionDtoMapper {

    public ActionDto toDto(Action domain) {
        if (domain == null) {
            return null;
        }
        return new ActionDto(
                domain.getId(),
                domain.getName()
        );
    }

    public Action toDomain(ActionDto dto) {
        if (dto == null) {
            return null;
        }
        return new Action(
                dto.id(),
                dto.name()
        );
    }
}
