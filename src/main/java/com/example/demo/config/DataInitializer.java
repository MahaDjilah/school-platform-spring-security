package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        create("admin",   "admin123",   "ROLE_ADMIN",   "Admin",   "admin@test.com",   30);
        create("teacher", "teacher123", "ROLE_TEACHER", "Teacher", "teacher@test.com", 35);
        create("student", "student123", "ROLE_STUDENT", "Student", "student@test.com", 20);
    }

    private void create(String username, String rawPassword, String role,
                        String name, String email, int age) {
        if (userRepository.findByUsername(username).isEmpty()) {
            User u = new User();
            u.setUsername(username);
            u.setPassword(passwordEncoder.encode(rawPassword));
            u.setRole(role);
            u.setName(name);
            u.setEmail(email);
            u.setAge(age);
            userRepository.save(u);
        }
    }
}
