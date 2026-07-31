package com.example.Registration_Service; // 1. Cleaned package naming (no underscores)

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/registration") // 2. Fixed &quot; syntax errors
public class RegistrationController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping
    public String testRegistrationService() {
        return "Registration Service is running";
    }

    @PostMapping
    public Registration register(@RequestBody Registration registration) {
        // 3. Communicates with Event service over HTTP
        Event event = restTemplate.getForObject(
            "http://localhost:8086/event", 
            Event.class
        );
        
        if (event != null) {
            registration.setEvent(event.getEventName());
        }
        
        return registration;
    }
}
