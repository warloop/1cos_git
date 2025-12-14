package org.example.backend2.controller;


import org.example.backend2.domain.Manufacturer;
import org.example.backend2.service.ManufacturerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manufacturer")
@CrossOrigin(origins = "*")
public class ManufacturerController {

    private final ManufacturerService service;

    public ManufacturerController(ManufacturerService service) {
        this.service = service;
    }



    @GetMapping
    public List<Manufacturer> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Manufacturer getById(@PathVariable String id) {
        return service.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "" + id
                        )
                );
    }



    @PostMapping
    public Manufacturer create(@RequestBody Manufacturer manufacturer) {
        return service.save(manufacturer);
    }



    @PutMapping("/{id}")
    public Manufacturer update(
            @PathVariable String id,
            @RequestBody Manufacturer manufacturer
    ) {
        manufacturer.setId(id);
        return service.save(manufacturer);
    }



    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }
}
