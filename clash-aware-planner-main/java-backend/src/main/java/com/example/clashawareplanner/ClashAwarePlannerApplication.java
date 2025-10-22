package com.example.clashawareplanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class for the Clash-Aware Planner
 * 
 * This class demonstrates several Java concepts:
 * - @SpringBootApplication annotation for auto-configuration
 * - Main method as application entry point
 * - Spring Boot auto-configuration
 * - Dependency injection container
 */
@SpringBootApplication
public class ClashAwarePlannerApplication {

    /**
     * Main method - entry point of the Java application
     * Demonstrates Java's main method concept
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ClashAwarePlannerApplication.class, args);
    }
}

