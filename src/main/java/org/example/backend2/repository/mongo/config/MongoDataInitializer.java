package org.example.backend2.repository.mongo.config;


import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.example.backend2.repository.mongo.entity.DeviceDocument;
import org.example.backend2.repository.mongo.entity.PersonDocument;
import org.example.backend2.repository.mongo.repository.DeviceMongoRepository;
import org.example.backend2.repository.mongo.repository.PersonMongoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@Profile("mongo")
@RequiredArgsConstructor
public class MongoDataInitializer implements CommandLineRunner {

    private final PersonMongoRepository personRepository;
    private final DeviceMongoRepository deviceRepository;

    @Override
    public void run(String... args) {


        personRepository.deleteAll();
        deviceRepository.deleteAll();


        PersonDocument.AccessLevel admin = new PersonDocument.AccessLevel();
        admin.setId("AL_ADMIN");
        admin.setName("ADMIN");

        PersonDocument.AccessLevel user = new PersonDocument.AccessLevel();
        user.setId("AL_USER");
        user.setName("USER");

        DeviceDocument.AccessLevel deviceAccess = new DeviceDocument.AccessLevel();
        deviceAccess.setId("AL_DEVICE");
        deviceAccess.setName("DEVICE_USER");

        PersonDocument.City city = new PersonDocument.City();
        city.setId("CITY_WAW");
        city.setName("Warszawa");

        PersonDocument.Site site = new PersonDocument.Site();
        site.setId("SITE_MAIN");
        site.setName("Główny Budynek");
        site.setAddress("ul. Testowa 1");
        site.setPostalCode("00-001");
        site.setCity(city);

        PersonDocument.Department hr = new PersonDocument.Department();
        hr.setId("DEP_HR");
        hr.setName("HR");
        hr.setRoom("101A");
        hr.setFloor(1);
        hr.setSite(site);


        DeviceDocument.Manufacturer dell = new DeviceDocument.Manufacturer();
        dell.setId("MAN_DELL");
        dell.setName("Dell");
        dell.setCode("DELL");

        DeviceDocument.Type laptop = new DeviceDocument.Type();
        laptop.setId("TYPE_LAPTOP");
        laptop.setName("Laptop");

        DeviceDocument.Status available = new DeviceDocument.Status();
        available.setId("STATUS_AVAILABLE");
        available.setName("Available");

        DeviceDocument device1 = new DeviceDocument();
        device1.setId(new ObjectId());
        device1.setName("Dell Latitude 5440");
        device1.setCreatedDate(LocalDate.now().minusMonths(2));
        device1.setChangedDate(LocalDate.now());
        device1.setAccessLevel(deviceAccess);
        device1.setManufacturer(dell);
        device1.setType(laptop);
        device1.setStatus(available);

        deviceRepository.save(device1);


        PersonDocument person1 = new PersonDocument();
        person1.setId(new ObjectId());
        person1.setName("Ewa");
        person1.setSurname("Nowak");
        person1.setBirthDate(LocalDate.of(1988, 11, 3));
        person1.setEmploymentDate(LocalDate.of(2019, 4, 20));
        person1.setAccessLevel(admin);
        person1.setDepartment(hr);

        PersonDocument person2 = new PersonDocument();
        person2.setId(new ObjectId());
        person2.setName("Mateusz");
        person2.setSurname("Fiedosiuk");
        person2.setBirthDate(LocalDate.of(1995, 5, 10));
        person2.setEmploymentDate(LocalDate.of(2023, 1, 1));
        person2.setAccessLevel(user);

        personRepository.saveAll(List.of(person1, person2));

        System.out.println("Baza danych MongoDB została zainicjalizowana danymi testowymi.");
    }
}
