package org.example.backend2.repository.sql.adapter;
import org.example.backend2.domain.Type;
import org.example.backend2.repository.port.TypeRepositoryPort;
import org.example.backend2.repository.sql.jpa.TypeJpaRepository;
import org.example.backend2.repository.sql.mapper.TypeMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("sql")
public class TypeRepositorySql
        implements TypeRepositoryPort {

    private final TypeJpaRepository jpa;

    public TypeRepositorySql(TypeJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Type> findAll() {
        return jpa.findAll().stream()
                .map(TypeMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Type> findById(String id) {
        return jpa.findById(Long.valueOf(id))
                .map(TypeMapper::toDomain);
    }

    @Override
    public Type save(Type t) {
        return TypeMapper.toDomain(
                jpa.save(
                        TypeMapper.toEntity(t)
                )
        );
    }

    @Override
    public void deleteById(String id) {
        jpa.deleteById(Long.valueOf(id));
    }
}
