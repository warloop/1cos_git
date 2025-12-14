package org.example.backend2.service;

import org.example.backend2.domain.RentalHistory;
import org.example.backend2.repository.port.RentalHistoryRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RentalHistoryService {

    private final RentalHistoryRepositoryPort repository;

    public RentalHistoryService(RentalHistoryRepositoryPort repository) {
        this.repository = repository;
    }

    public List<RentalHistory> findAllOrderByDateDesc() {
        return repository.findAllOrderByDateDesc();
    }

    public Optional<RentalHistory> findById(String id) {
        return repository.findById(id);
    }

    public List<RentalHistory> findByPersonId(String personId) {
        return repository.findByPersonId(personId);
    }

    public List<RentalHistory> findByDeviceId(String deviceId) {
        return repository.findByDeviceId(deviceId);
    }
}
