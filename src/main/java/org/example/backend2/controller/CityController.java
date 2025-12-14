//package org.example.backend2.controller;
//
//import org.example.backend2.mapper.CityDtoMapper;
//import org.example.backend2.service.CityService;
//import org.springframework.web.bind.annotation.*;
//
//
//import java.util.List;
//
//
//import org.example.backend2.dto.CityDto;
//
//@RestController
//@RequestMapping("/city")
//@CrossOrigin(origins = "*")
//public class CityController {
//
//    private final CityService service;
//    private final CityDtoMapper mapper;
//
//    public CityController(
//            CityService service,
//            CityDtoMapper mapper
//    ) {
//        this.service = service;
//        this.mapper = mapper;
//    }
//
//    @GetMapping
//    public List<CityDto> getAll() {
//        return service.findAll()
//                .stream()
//                .map(mapper::toDto)
//                .toList();
//    }
//
//    @GetMapping("/{id}")
//    public CityDto getById(@PathVariable String id) {
//        return service.findById(id)
//                .map(mapper::toDto)
//                .orElseThrow(() ->
//                        new IllegalArgumentException(
//                                "City not found: " + id
//                        )
//                );
//    }
//
//    @PostMapping
//    public CityDto create(@RequestBody CityDto dto) {
//        return mapper.toDto(
//                service.save(
//                        mapper.toDomain(dto)
//                )
//        );
//    }
//
//    @PutMapping("/{id}")
//    public CityDto update(
//            @PathVariable String id,
//            @RequestBody CityDto dto
//    ) {
//        dto.setId(id);
//        return mapper.toDto(
//                service.save(
//                        mapper.toDomain(dto)
//                )
//        );
//    }
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable String id) {
//        service.deleteById(id);
//    }
//}
