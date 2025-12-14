package org.example.backend2.controller;


import org.example.backend2.domain.Department;
import org.example.backend2.domain.DepartmentName;
import org.example.backend2.dto.DepartmentEditDto;
import org.example.backend2.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/departments")
@CrossOrigin(origins = "*")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }


    @GetMapping
    public List<Department> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public DepartmentEditDto getForEdit(@PathVariable String id) {
        Department d = service.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Department not found: " + id)
                );

        return new DepartmentEditDto(
                d.getDepartmentName() != null ? d.getDepartmentName().getName() : null,
                d.getRoom(),
                d.getFloor(),
                d.getSite() != null ? d.getSite().getId() : null
        );
    }


    @PostMapping
    public Department create(@RequestBody Department department) {
        return service.save(department);
    }


    @PutMapping("/{id}")
    public Department update(
            @PathVariable String id,
            @RequestBody DepartmentEditDto dto
    ) {
        Department d = service.findById(id).orElseThrow();

        d.setRoom(dto.room());
        d.setFloor(dto.floor());

        if (dto.name() != null && !dto.name().isBlank()) {
            d.setDepartmentName(new DepartmentName(id, dto.name()));
        }

        if (dto.siteId() != null && !dto.siteId().isBlank()) {
            service.assignSite(id, dto.siteId());
        }

        return service.save(d);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }

    @PutMapping("/{id}/site/{siteId}")
    public Department assignSite(
            @PathVariable String id,
            @PathVariable String siteId
    ) {
        return service.assignSite(id, siteId);
    }
}

