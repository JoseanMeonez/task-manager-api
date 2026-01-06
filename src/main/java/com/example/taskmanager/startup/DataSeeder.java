package com.example.taskmanager.startup;

import com.example.taskmanager.domain.Role;
import com.example.taskmanager.domain.User;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPasswordHash(passwordEncoder.encode("password"));
            
            Set<Role> roles = new HashSet<>();
            roles.add(Role.ROLE_ADMIN);
            admin.setRoles(roles);
            
            userRepository.save(admin);
            System.out.println("Admin user created successfully");
        }
    }
}
