package com.example.experiment6;

import com.example.experiment6.model.User;
import com.example.experiment6.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Experiment6Application {

    public static void main(String[] args) {
        SpringApplication.run(Experiment6Application.class, args);
    }

    // Seed demo users into H2 database on startup
    @Bean
    CommandLineRunner seedUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {

                User user1 = new User();
                user1.setUsername("user123");
                user1.setPassword(passwordEncoder.encode("password123"));
                user1.setRole("USER");

                User user2 = new User();
                user2.setUsername("admin1");
                user2.setPassword(passwordEncoder.encode("admin123"));
                user2.setRole("ADMIN");

                userRepository.save(user1);
                userRepository.save(user2);

                System.out.println("✅ Demo users seeded successfully!");
            }
        };
    }
}