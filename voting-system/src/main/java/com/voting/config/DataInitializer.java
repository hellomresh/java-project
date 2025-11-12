package com.voting.config;

import com.voting.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserService userService;
    
    @Override
    public void run(String... args) throws Exception {
        // Only create admin if it doesn't exist
        if (userService.findByUsername("admin") == null) {
            userService.registerUser("admin", "admin123", "ROLE_ADMIN");
        }
    }
}