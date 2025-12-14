package org.example.backend2.controller;


import org.example.backend2.domain.Person;
import org.example.backend2.service.PersonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
@CrossOrigin(origins = "*")
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }



    @GetMapping
    public List<Person> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Person getById(@PathVariable String id) {
        return service.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "" + id
                        )
                );
    }



    @PostMapping
    public Person create(@RequestBody Person person) {
        return service.save(person);
    }



    @PutMapping("/{id}")
    public Person update(
            @PathVariable String id,
            @RequestBody Person person
    ) {
        person.setId(id);
        return service.save(person);
    }



    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }



    @PutMapping("/{id}/department/{departmentId}")
    public Person assignDepartment(
            @PathVariable String id,
            @PathVariable String departmentId
    ) {
        return service.assignDepartment(id, departmentId);
    }



    @PutMapping("/{id}/access-level/{accessLevelId}")
    public Person changeAccessLevel(
            @PathVariable String id,
            @PathVariable String accessLevelId
    ) {
        return service.changeAccessLevel(id, accessLevelId);
    }
}
