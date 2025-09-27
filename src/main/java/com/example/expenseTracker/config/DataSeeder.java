package com.example.expenseTracker.config;

import com.example.expenseTracker.model.Role;
import com.example.expenseTracker.model.User;
import com.example.expenseTracker.repository.UsersRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(UsersRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            String adminEmail = "admin@gmail.com";
            if (userRepository.findUserByEmail(adminEmail).isEmpty()) {
                User admin = new User();
                admin.setEmail(adminEmail);
                admin.setPassword(passwordEncoder.encode("admin")); // hash password
                admin.setRole(Role.ADMIN);
                userRepository.save(admin);

                System.out.println("✅ Admin user created: " + adminEmail + " / admin123");
            }
        };
    }
}
