package org.example.backend2.controller;


import org.example.backend2.service.ActionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


import org.example.backend2.dto.ActionDto;
import org.example.backend2.mapper.ActionDtoMapper;

@RestController
@RequestMapping("/action")
@CrossOrigin(origins = "*")
public class ActionController {

    private final ActionService service;
    private final ActionDtoMapper mapper;

    public ActionController(
            ActionService service,
            ActionDtoMapper mapper
    ) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<ActionDto> getAll() {
        return service.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ActionDto getById(@PathVariable String id) {
        return service.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "" + id
                        )
                );
    }

    @PostMapping
    public ActionDto create(@RequestBody ActionDto dto) {
        return mapper.toDto(
                service.save(
                        mapper.toDomain(dto)
                )
        );
    }

    @PutMapping("/{id}")
    public ActionDto update(
            @PathVariable String id,
            @RequestBody ActionDto dto
    ) {
        ActionDto fixed = new ActionDto(id, dto.name());
        return mapper.toDto(
                service.save(
                        mapper.toDomain(fixed)
                )
        );
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }
}
