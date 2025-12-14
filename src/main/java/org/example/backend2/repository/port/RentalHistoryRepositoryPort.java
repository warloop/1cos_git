package org.example.backend2.repository.port;



import org.example.backend2.domain.Device;
import org.example.backend2.domain.Person;
import org.example.backend2.domain.RentalHistory;

import java.util.List;
import java.util.Optional;

public interface RentalHistoryRepositoryPort {

    List<RentalHistory> findAll();
    Optional<RentalHistory> findById(String id);
    RentalHistory save(RentalHistory history);
    void deleteById(String id);

    void deleteByPerson(Person person);
    void deleteByDevice(Device device);

    RentalHistory findLastForDevice(Device device);
    List<RentalHistory> findAllOrderByDateDesc();
    List<RentalHistory> findByPersonId(String personId);
    List<RentalHistory> findByDeviceId(String deviceId);
}
