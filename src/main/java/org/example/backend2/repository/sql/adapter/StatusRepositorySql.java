package org.example.backend2.repository.sql.adapter;

import org.example.backend2.domain.Status;
import org.example.backend2.repository.port.StatusRepositoryPort;
import org.example.backend2.repository.sql.jpa.StatusJpaRepository;
import org.example.backend2.repository.sql.mapper.StatusMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
public class StatusRepositorySql
        implements StatusRepositoryPort {

    private final StatusJpaRepository jpa;

    public StatusRepositorySql(StatusJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Status> findAll() {
        return jpa.findAll().stream()
                .map(StatusMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Status> findById(String id) {
        return jpa.findById(Long.valueOf(id))
                .map(StatusMapper::toDomain);
    }

    @Override
    public Optional<Status> findByName(String name) {
        return jpa.findByName(name)
                .map(StatusMapper::toDomain);
    }

    @Override
    public Status save(Status s) {
        return StatusMapper.toDomain(
                jpa.save(
                        StatusMapper.toEntity(s)
                )
        );
    }

    @Override
    public void deleteById(String id) {
        jpa.deleteById(Long.valueOf(id));
    }
}
