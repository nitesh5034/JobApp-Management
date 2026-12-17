package com.spb.config;

import com.spb.entity.*;
import com.spb.repository.PortalUserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    CommandLineRunner createAdmin(
            PortalUserRepository repository,
            PasswordEncoder encoder) {

        return args -> {
            if (!repository.existsByUsernameIgnoreCase("admin")) {

                PortalUser admin = new PortalUser(
                        "admin",
                        "admin@example.com",
                        encoder.encode("Admin@12345"),
                        PortalRole.ADMIN
                );

                repository.save(admin);
            }
        };
    }
}