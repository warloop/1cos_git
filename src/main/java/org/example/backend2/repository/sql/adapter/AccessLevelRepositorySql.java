package org.example.backend2.repository.sql.adapter;

import org.example.backend2.domain.AccessLevel;
import org.example.backend2.repository.port.AccessLevelRepositoryPort;
import org.example.backend2.repository.sql.jpa.AccessLevelJpaRepository;
import org.example.backend2.repository.sql.mapper.AccessLevelMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
public class AccessLevelRepositorySql implements AccessLevelRepositoryPort {

    private final AccessLevelJpaRepository jpa;

    public AccessLevelRepositorySql(AccessLevelJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<AccessLevel> findAll() {
        return jpa.findAll()
                .stream()
                .map(AccessLevelMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<AccessLevel> findById(String id) {
        return jpa.findById(Long.valueOf(id))
                .map(AccessLevelMapper::toDomain);
    }

    @Override
    public AccessLevel save(AccessLevel accessLevel) {
        return AccessLevelMapper.toDomain(
                jpa.save(
                        AccessLevelMapper.toEntity(accessLevel)
                )
        );
    }

    @Override
    public void deleteById(String id) {
        jpa.deleteById(Long.valueOf(id));
    }
}
