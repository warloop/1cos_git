package org.example.backend2.repository.sql.adapter;


import org.example.backend2.domain.City;
import org.example.backend2.repository.port.CityRepositoryPort;
import org.example.backend2.repository.sql.jpa.CityJpaRepository;
import org.example.backend2.repository.sql.mapper.CityMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
public class CityRepositorySql implements CityRepositoryPort {

    private final CityJpaRepository jpa;

    public CityRepositorySql(CityJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<City> findAll() {
        return jpa.findAll()
                .stream()
                .map(CityMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<City> findById(String id) {
        return jpa.findById(Long.valueOf(id))
                .map(CityMapper::toDomain);
    }

    @Override
    public City save(City city) {
        return CityMapper.toDomain(
                jpa.save(
                        CityMapper.toEntity(city)
                )
        );
    }

    @Override
    public void deleteById(String id) {
        jpa.deleteById(Long.valueOf(id));
    }
}

