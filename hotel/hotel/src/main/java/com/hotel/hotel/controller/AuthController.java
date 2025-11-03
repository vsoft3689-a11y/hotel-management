package com.hotel.hotel.controller;

import com.hotel.hotel.entity.User;
import com.hotel.hotel.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // LOGIN
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> loginRequest) {
        Map<String, Object> response = new HashMap<>();
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");

        User user = userRepository.findByUsername(username).orElse(null);

        if(user != null && passwordEncoder.matches(password, user.getPassword())) {
            response.put("id", user.getId());
            response.put("username", user.getUsername());
            response.put("name", user.getUsername());
            response.put("email", user.getEmail());
            response.put("role", user.getRole().toUpperCase());
        } else {
            response.put("message", "Invalid username or password");
        }

        return response;
    }

    // REGISTER
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Map<String, String> registerRequest) {
        Map<String, Object> response = new HashMap<>();
        String username = registerRequest.get("username");

        if(userRepository.existsByUsername(username)) {
            response.put("message", "Username already exists");
            return response;
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(registerRequest.get("email"));
        user.setPassword(passwordEncoder.encode(registerRequest.get("password")));
        user.setRole("USER");

        userRepository.save(user);
        response.put("message", "Registration successful");
        return response;
    }
}
