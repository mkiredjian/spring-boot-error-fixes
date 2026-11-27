package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// Spring Boot 3.x location. In Spring Boot 4.x the class lives in
// org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * Fix 3: this service doesn't need a database (yet), so tell Spring Boot not to build a DataSource.
 * JPA and Spring Data repository auto-configuration back off automatically when no DataSource exists.
 */
@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
