package org.example.backend2.controller;

import org.example.backend2.mapper.AccessLevelDtoMapper;
import org.example.backend2.domain.AccessLevel;
import org.example.backend2.dto.AccessLevelDto;
import org.example.backend2.service.AccessLevelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/access-level")
@CrossOrigin(origins = "*")
public class AccessLevelController {

    private final AccessLevelService service;
    private final AccessLevelDtoMapper mapper;

    public AccessLevelController(
            AccessLevelService service,
            AccessLevelDtoMapper mapper
    ) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<AccessLevelDto> getAll() {
        return service.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public AccessLevelDto getById(@PathVariable String id) {
        return service.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() ->
                        new IllegalArgumentException("" + id)
                );
    }

    @PostMapping
    public AccessLevelDto create(@RequestBody AccessLevelDto dto) {
        AccessLevel saved = service.save(
                mapper.toDomain(dto)
        );
        return mapper.toDto(saved);
    }

    @PutMapping("/{id}")
    public AccessLevelDto update(
            @PathVariable String id,
            @RequestBody AccessLevelDto dto
    ) {
        dto.setId(id);
        AccessLevel saved = service.save(
                mapper.toDomain(dto)
        );
        return mapper.toDto(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);

    }
}