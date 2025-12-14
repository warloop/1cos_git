package org.example.backend2.controller;


import org.example.backend2.domain.RentalHistory;
import org.example.backend2.service.RentalHistoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/history")
@CrossOrigin(origins = "*")
public class RentalHistoryController {

    private final RentalHistoryService service;

    public RentalHistoryController(RentalHistoryService service) {
        this.service = service;
    }



    @GetMapping
    public List<RentalHistory> getAll() {
        return service.findAllOrderByDateDesc();
    }

    @GetMapping("/{id}")
    public RentalHistory getById(@PathVariable String id) {
        return service.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "" + id
                        )
                );
    }

    @GetMapping("/person/{personId}")
    public List<RentalHistory> getByPerson(@PathVariable String personId) {
        return service.findByPersonId(personId);
    }

    @GetMapping("/device/{deviceId}")
    public List<RentalHistory> getByDevice(@PathVariable String deviceId) {
        return service.findByDeviceId(deviceId);
    }
}
