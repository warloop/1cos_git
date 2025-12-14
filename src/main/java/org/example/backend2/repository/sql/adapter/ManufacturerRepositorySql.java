package org.example.backend2.repository.sql.adapter;


import org.example.backend2.domain.Manufacturer;
import org.example.backend2.repository.port.ManufacturerRepositoryPort;
import org.example.backend2.repository.sql.jpa.ManufacturerJpaRepository;
import org.example.backend2.repository.sql.mapper.ManufacturerMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
public class ManufacturerRepositorySql
        implements ManufacturerRepositoryPort {

    private final ManufacturerJpaRepository jpa;

    public ManufacturerRepositorySql(ManufacturerJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Manufacturer> findAll() {
        return jpa.findAll()
                .stream()
                .map(ManufacturerMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Manufacturer> findById(String id) {
        return jpa.findById(Long.valueOf(id))
                .map(ManufacturerMapper::toDomain);
    }

    @Override
    public Manufacturer save(Manufacturer m) {
        return ManufacturerMapper.toDomain(
                jpa.save(
                        ManufacturerMapper.toEntity(m)
                )
        );
    }

    @Override
    public void deleteById(String id) {
        jpa.deleteById(Long.valueOf(id));
    }
}

