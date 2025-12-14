package org.example.backend2.repository.sql;


import org.example.backend2.domain.*;
import org.example.backend2.service.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@Profile("sql")
public class DataInitializer implements CommandLineRunner {

    private final AccessLevelService accessLevelService;
    private final StatusService statusService;
    private final ActionService actionService;
    private final TypeService typeService;
    private final ManufacturerService manufacturerService;
    private final CityService cityService;
    private final SiteService siteService;
    private final DepartmentNameService departmentNameService;
    private final DepartmentService departmentService;
    private final PersonService personService;
    private final DeviceService deviceService;

    public DataInitializer(
            AccessLevelService accessLevelService,
            StatusService statusService,
            ActionService actionService,
            TypeService typeService,
            ManufacturerService manufacturerService,
            CityService cityService,
            SiteService siteService,
            DepartmentNameService departmentNameService,
            DepartmentService departmentService,
            PersonService personService,
            DeviceService deviceService
    ) {
        this.accessLevelService = accessLevelService;
        this.statusService = statusService;
        this.actionService = actionService;
        this.typeService = typeService;
        this.manufacturerService = manufacturerService;
        this.cityService = cityService;
        this.siteService = siteService;
        this.departmentNameService = departmentNameService;
        this.departmentService = departmentService;
        this.personService = personService;
        this.deviceService = deviceService;
    }

    @Override
    public void run(String... args) {


        AccessLevel user = accessLevelService.save(
                new AccessLevel(null, "USER")
        );

        AccessLevel admin = accessLevelService.save(
                new AccessLevel(null, "ADMIN")
        );

        Status available = statusService.save(
                new Status(null, "AVAILABLE")
        );

        Status rented = statusService.save(
                new Status(null, "RENTED")
        );



        Action rent = actionService.save(
                new Action(null, "RENT")
        );

        Action ret = actionService.save(
                new Action(null, "RETURN")
        );



        Type laptop = typeService.save(
                new Type(null, "LAPTOP")
        );

        Type phone = typeService.save(
                new Type(null, "PHONE")
        );



        Manufacturer dell = manufacturerService.save(
                new Manufacturer(null, "Dell", "DELL")
        );

        Manufacturer apple = manufacturerService.save(
                new Manufacturer(null, "Apple", "APPLE")
        );



        City krakow = cityService.save(
                new City(null, "Kraków")
        );

        Site hq = siteService.save(
                new Site(
                        null,
                        "HQ",
                        "ul. Główna 1",
                        "30-001",
                        krakow
                )
        );



        DepartmentName itName = departmentNameService.save(
                new DepartmentName(null, "IT")
        );

        Department it = departmentService.save(
                new Department(
                        null,
                        itName,
                        null,
                        "101",
                        1
                )
        );

        departmentService.assignSite(it.getId(), hq.getId());


        Person jan = personService.save(
                new Person(
                        null,
                        "Jan",
                        "Kowalski",
                        LocalDate.of(1990, 5, 10),
                        LocalDate.of(2020, 1, 1),
                        it,
                        user,
                        LocalDate.now(),
                        null,
                        List.of(),
                        List.of()
                )
        );

        Person anna = personService.save(
                new Person(
                        null,
                        "Anna",
                        "Nowak",
                        LocalDate.of(1988, 3, 15),
                        LocalDate.of(2019, 6, 1),
                        it,
                        admin,
                        LocalDate.now(),
                        null,
                        List.of(),
                        List.of()
                )
        );



        Device laptop1 = deviceService.save(
                new Device(
                        null,
                        "Dell Latitude",
                        dell,
                        laptop,
                        available,
                        user,
                        LocalDate.now(),
                        null
                )
        );

        Device phone1 = deviceService.save(
                new Device(
                        null,
                        "iPhone 13",
                        apple,
                        phone,
                        available,
                        admin,
                        LocalDate.now(),
                        null
                )
        );


        deviceService.rent(laptop1.getId(), jan.getId());
    }
}
