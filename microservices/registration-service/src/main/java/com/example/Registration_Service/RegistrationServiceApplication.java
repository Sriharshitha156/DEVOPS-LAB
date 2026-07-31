package com.example.Registration_Service; // 1. Matched lowercase package naming convention

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class RegistrationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RegistrationServiceApplication.class, args);
    }

    // 2. Added the RestTemplate Bean required by your RegistrationController
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
} // 3. Added the missing closing bracket
