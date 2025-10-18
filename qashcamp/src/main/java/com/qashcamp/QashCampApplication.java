package com.qashcamp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class QashCampApplication {

    public static void main(String[] args) {
        SpringApplication.run(QashCampApplication.class, args);
        System.out.println("🏕️ QashCamp backend is running on port 8081!");
    }
}
