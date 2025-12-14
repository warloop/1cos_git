package org.example.backend2.repository.port;





import org.example.backend2.domain.Site;

import java.util.List;
import java.util.Optional;

public interface SiteRepositoryPort {

    List<Site> findAll();
    Optional<Site> findById(String id);
    Site save(Site site);
    void deleteById(String id);
}
