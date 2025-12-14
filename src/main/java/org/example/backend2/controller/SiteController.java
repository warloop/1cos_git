package org.example.backend2.controller;


import org.example.backend2.domain.Site;
import org.example.backend2.service.SiteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/site")
@CrossOrigin(origins = "*")
public class SiteController {

    private final SiteService service;

    public SiteController(SiteService service) {
        this.service = service;
    }



    @GetMapping
    public List<Site> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Site getById(@PathVariable String id) {
        return service.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "" + id
                        )
                );
    }



    @PostMapping
    public Site create(@RequestBody Site site) {
        return service.save(site);
    }



    @PutMapping("/{id}")
    public Site update(
            @PathVariable String id,
            @RequestBody Site site
    ) {
        site.setId(id);
        return service.save(site);
    }



    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }
}
