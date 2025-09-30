package com.romanruins.tunisia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class for Tunisia Roman Ruins website.
 * 
 * This application showcases the magnificent Roman archaeological sites
 * of Tunisia with detailed information, images, and historical context.
 * 
 * @author Roman Ruins Team
 * @version 1.0.0
 */
@SpringBootApplication
public class TunisiaRomanRuinsApplication {

    public static void main(String[] args) {
        SpringApplication.run(TunisiaRomanRuinsApplication.class, args);
        System.out.println("\n===========================================");
        System.out.println("Tunisia Roman Ruins Application Started!");
        System.out.println("Access the website at: http://localhost:8080");
        System.out.println("===========================================\n");
    }
}
