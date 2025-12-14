package org.example.backend2.repository.sql.adapter;

import org.example.backend2.domain.Site;
import org.example.backend2.repository.port.SiteRepositoryPort;
import org.example.backend2.repository.sql.entity.CityEntity;
import org.example.backend2.repository.sql.entity.SiteEntity;
import org.example.backend2.repository.sql.jpa.CityJpaRepository;
import org.example.backend2.repository.sql.jpa.SiteJpaRepository;
import org.example.backend2.repository.sql.mapper.SiteMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
public class SiteRepositorySql implements SiteRepositoryPort {

    private final SiteJpaRepository siteJpa;
    private final CityJpaRepository cityJpa;

    public SiteRepositorySql(
            SiteJpaRepository siteJpa,
            CityJpaRepository cityJpa
    ) {
        this.siteJpa = siteJpa;
        this.cityJpa = cityJpa;
    }

    @Override
    public List<Site> findAll() {
        return siteJpa.findAll().stream()
                .map(SiteMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Site> findById(String id) {
        return siteJpa.findById(Long.valueOf(id))
                .map(SiteMapper::toDomain);
    }

    @Override
    public Site save(Site s) {

        SiteEntity entity = SiteMapper.toEntity(s);


        if (s.getCity() != null) {
            CityEntity city =
                    cityJpa.findById(
                            Long.valueOf(s.getCity().getId())
                    ).orElseThrow();

            entity.setCity(city);
        }

        return SiteMapper.toDomain(
                siteJpa.save(entity)
        );
    }

    @Override
    public void deleteById(String id) {
        siteJpa.deleteById(Long.valueOf(id));
    }
}
