package org.example.backend2.controller;


import org.example.backend2.domain.Type;
import org.example.backend2.service.TypeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/type")
@CrossOrigin(origins = "*")
public class TypeController {

    private final TypeService service;

    public TypeController(TypeService service) {
        this.service = service;
    }


    @GetMapping
    public List<Type> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Type getById(@PathVariable String id) {
        return service.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "" + id
                        )
                );
    }


    @PostMapping
    public Type create(@RequestBody Type type) {
        return service.save(type);
    }


    @PutMapping("/{id}")
    public Type update(
            @PathVariable String id,
            @RequestBody Type type
    ) {
        type.setId(id);
        return service.save(type);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }
}
