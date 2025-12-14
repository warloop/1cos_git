package org.example.backend2.service;



import org.example.backend2.domain.Device;
import org.example.backend2.repository.port.DeviceOperationPort;
import org.example.backend2.repository.port.DeviceRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeviceService {

    private final DeviceRepositoryPort repository;
    private final DeviceOperationPort operation;

    public DeviceService(
            DeviceRepositoryPort repository,
            DeviceOperationPort operation
    ) {
        this.repository = repository;
        this.operation = operation;
    }



    public List<Device> findAll() {
        return repository.findAll();
    }

    public Optional<Device> findById(String id) {
        return repository.findById(id);
    }

    public Device save(Device device) {
        return repository.save(device);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }



    public Device rent(String deviceId, String personId) {
        return operation.rent(deviceId, personId);
    }

    public Device returnDevice(String deviceId) {
        return operation.returnDevice(deviceId);
    }
}
