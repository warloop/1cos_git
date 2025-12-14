package org.example.backend2.controller;


import org.example.backend2.domain.Status;
import org.example.backend2.service.StatusService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/status")
@CrossOrigin(origins = "*")
public class StatusController {

    private final StatusService service;

    public StatusController(StatusService service) {
        this.service = service;
    }



    @GetMapping
    public List<Status> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Status getById(@PathVariable String id) {
        return service.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "" + id
                        )
                );
    }



    @PostMapping
    public Status create(@RequestBody Status status) {
        return service.save(status);
    }



    @PutMapping("/{id}")
    public Status update(
            @PathVariable String id,
            @RequestBody Status status
    ) {
        status.setId(id);
        return service.save(status);
    }



    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }
}
