package org.example.backend2.repository.mongo.adapter2;

import lombok.RequiredArgsConstructor;
import org.example.backend2.domain.Site;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.example.backend2.repository.mongo.mapper.PersonMongoMapper;
import org.example.backend2.repository.mongo.repository.PersonMongoRepository;
import org.example.backend2.repository.port.SiteRepositoryPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;
@Repository
@Profile("mongo")
@RequiredArgsConstructor
public class SiteRepositoryMongo implements SiteRepositoryPort {

    private final PersonMongoRepository personRepository;
    private final PersonMongoMapper personMapper;

    @Override
    public List<Site> findAll() {
        return personRepository.findAll()
                .stream()
                .map(PersonDocument::getDepartment)
                .filter(Objects::nonNull)
                .map(PersonDocument.Department::getSite)
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(
                        PersonDocument.Site::getId,
                        personMapper::toSite,
                        (a, b) -> a
                ))
                .values()
                .stream()
                .toList();
    }

    @Override
    public Optional<Site> findById(String id) {
        return personRepository.findAll()
                .stream()
                .map(PersonDocument::getDepartment)
                .filter(Objects::nonNull)
                .map(PersonDocument.Department::getSite)
                .filter(s -> s != null && id.equals(s.getId()))
                .findFirst()
                .map(personMapper::toSite);
    }

    @Override
    public Site save(Site site) {
        if (site == null || site.getId() == null) {
            throw new IllegalArgumentException("Site or id is null");
        }

        List<PersonDocument> persons = personRepository.findAll();

        persons.stream()
                .map(PersonDocument::getDepartment)
                .filter(Objects::nonNull)
                .filter(d -> d.getSite() != null)
                .filter(d -> site.getId().equals(d.getSite().getId()))
                .forEach(d -> {
                    d.getSite().setName(site.getName());
                    d.getSite().setAddress(site.getAddress());
                    d.getSite().setPostalCode(site.getPostalCode());
                });

        personRepository.saveAll(persons);
        return site;
    }

    @Override
    public void deleteById(String id) {
        personRepository.findAll().forEach(person -> {
            if (person.getDepartment() != null &&
                    person.getDepartment().getSite() != null &&
                    id.equals(person.getDepartment().getSite().getId())) {

                person.getDepartment().setSite(null);
                personRepository.save(person);
            }
        });
    }
}

