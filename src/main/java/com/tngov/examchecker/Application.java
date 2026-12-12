package com.tngov.examchecker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Spring Boot application entry point.
 * Starts embedded Undertow server on port 8080.
 * ComponentScan includes the 'controller' package alongside this package.
 */
@SpringBootApplication
@ComponentScan(basePackages = {"com.tngov.examchecker", "controller"})
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
