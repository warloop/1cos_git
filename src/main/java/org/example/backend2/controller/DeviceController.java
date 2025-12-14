package org.example.backend2.controller;


import org.example.backend2.domain.Device;
import org.example.backend2.service.DeviceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/device")
@CrossOrigin(origins = "*")
public class DeviceController {

    private final DeviceService service;

    public DeviceController(DeviceService service) {
        this.service = service;
    }



    @GetMapping
    public List<Device> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Device getById(@PathVariable String id) {
        return service.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "" + id
                        )
                );
    }



    @PostMapping
    public Device create(@RequestBody Device device) {
        return service.save(device);
    }



    @PutMapping("/{id}")
    public Device update(
            @PathVariable String id,
            @RequestBody Device device
    ) {
        device.setId(id);
        return service.save(device);
    }



    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }


    @PostMapping("/{deviceId}/rent/{personId}")
    public Device rent(
            @PathVariable String deviceId,
            @PathVariable String personId
    ) {
        return service.rent(deviceId, personId);
    }



    @PostMapping("/{deviceId}/return")
    public Device returnDevice(@PathVariable String deviceId) {
        return service.returnDevice(deviceId);
    }
}
