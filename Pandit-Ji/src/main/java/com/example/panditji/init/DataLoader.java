package com.example.panditji.init;

import com.example.panditji.auth.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    private final UserService userService;

    public DataLoader(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void run(String... args) throws Exception {
        try {
            userService.register("admin", "admin@pandit.com", "admin123");
            System.out.println("Created admin/admin123");
        } catch (Exception e) {
        }
    }
}