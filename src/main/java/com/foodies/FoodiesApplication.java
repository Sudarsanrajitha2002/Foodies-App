package com.foodies;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FoodiesApplication {
    public static void main(String[] args) {
        SpringApplication.run(FoodiesApplication.class, args);
        System.out.println("Foodies App is running on port 8080");
    }
}
