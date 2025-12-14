package org.example.backend2.controller;


import org.example.backend2.domain.DepartmentName;
import org.example.backend2.service.DepartmentNameService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department-name")
@CrossOrigin(origins = "*")
public class DepartmentNameController {

    private final DepartmentNameService service;

    public DepartmentNameController(DepartmentNameService service) {
        this.service = service;
    }


    @GetMapping
    public List<DepartmentName> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public DepartmentName getById(@PathVariable String id) {
        return service.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "DepartmentName not found: " + id
                        )
                );
    }


    @PostMapping
    public DepartmentName create(@RequestBody DepartmentName departmentName) {
        return service.save(departmentName);
    }



    @PutMapping("/{id}")
    public DepartmentName update(
            @PathVariable String id,
            @RequestBody DepartmentName departmentName
    ) {
        departmentName.setId(id);
        return service.save(departmentName);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }
}
