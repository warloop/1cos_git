package org.example.backend2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.boot.jdbc.autoconfigure.DataSourceTransactionManagerAutoConfiguration;


@SpringBootApplication
        (exclude = {
        DataSourceAutoConfiguration.class,
        DataSourceTransactionManagerAutoConfiguration.class,
 HibernateJpaAutoConfiguration.class
})
public class Backend2Application {
    public static void main(String[] args) {
//        System.setProperty("spring.data.mongodb.database", "bazy_danych");
        SpringApplication.run(Backend2Application.class, args);
    }

}