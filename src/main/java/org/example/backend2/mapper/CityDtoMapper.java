//package org.example.backend2.mapper;
//
//
//import org.example.backend2.domain.City;
//import org.example.backend2.dto.CityDto;
//import org.example.backend2.repository.sql.entity.CityEntity;
//import org.springframework.stereotype.Component;
//
//
//
//
//    @Component
//    public class CityDtoMapper {
//        public CityDto toDto(CityEntity entity) {
//            CityDto dto = new CityDto();
//            dto.setId(entity.getId());
//            dto.setName(entity.getName());
//            // Dodaj mapowanie pozostałych pól
//            return dto;
//        }
//
//        public CityEntity toDomain(CityDto dto) {
//            CityEntity entity = new CityEntity();
//            entity.setId(dto.getId());
//            entity.setName(dto.getName());
//            // Dodaj mapowanie pozostałych pól
//            return entity;
//        }
//    }
//
