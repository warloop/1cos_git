package org.example.backend2.repository.port;



import org.example.backend2.domain.Device;

import java.util.List;
import java.util.Optional;

public interface DeviceRepositoryPort {

    List<Device> findAll();
    Optional<Device> findById(String id);
    Device save(Device device);
    void deleteById(String id);
}
