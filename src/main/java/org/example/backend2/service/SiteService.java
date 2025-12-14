package org.example.backend2.service;

import org.example.backend2.domain.Site;
import org.example.backend2.repository.port.SiteRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SiteService {

    private final SiteRepositoryPort repository;

    public SiteService(SiteRepositoryPort repository) {
        this.repository = repository;
    }

    public List<Site> findAll() {
        return repository.findAll();
    }

    public Optional<Site> findById(String id) {
        return repository.findById(id);
    }

    public Site save(Site site) {
        return repository.save(site);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
