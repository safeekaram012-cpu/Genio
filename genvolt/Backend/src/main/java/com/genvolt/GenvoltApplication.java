package com.genvolt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application Class for GenVolt
 * This is the entry point for the Spring Boot application
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@SpringBootApplication
public class GenvoltApplication {

    public static void main(String[] args) {
        SpringApplication.run(GenvoltApplication.class, args);
        System.out.println("========================================");
        System.out.println("  GenVolt Backend Started Successfully!");
        System.out.println("  Access API at: http://localhost:8080/api");
        System.out.println("========================================");
    }
}
