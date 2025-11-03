package com.hotel.hotel;

import com.hotel.hotel.entity.User;
import com.hotel.hotel.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    public void init() {
        // Check if default admin exists
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");                 // login username
            admin.setEmail("admin@gmail.com");         // email
            admin.setPassword(passwordEncoder.encode("admin123")); // encoded password
            admin.setRole("ADMIN");                    // role

            userRepository.save(admin);

            System.out.println("Default admin created: admin / admin123");
        }
    }
}
