package org.example.backend2.repository.sql.adapter;

import org.example.backend2.domain.Action;
import org.example.backend2.repository.port.ActionRepositoryPort;
import org.example.backend2.repository.sql.jpa.ActionJpaRepository;
import org.example.backend2.repository.sql.mapper.ActionMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
public class ActionRepositorySql implements ActionRepositoryPort {

    private final ActionJpaRepository jpa;

    public ActionRepositorySql(ActionJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Action> findAll() {
        return jpa.findAll()
                .stream()
                .map(ActionMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Action> findById(String id) {
        return jpa.findById(Long.valueOf(id))
                .map(ActionMapper::toDomain);
    }

    @Override
    public Action save(Action action) {
        return ActionMapper.toDomain(
                jpa.save(
                        ActionMapper.toEntity(action)
                )
        );
    }

    @Override
    public void deleteById(String id) {
        jpa.deleteById(Long.valueOf(id));
    }
}

