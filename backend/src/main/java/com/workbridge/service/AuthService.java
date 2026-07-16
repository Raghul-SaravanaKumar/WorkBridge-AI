package com.workbridge.service;

import com.workbridge.model.User;
import com.workbridge.model.Worker;
import com.workbridge.repository.UserRepository;
import com.workbridge.repository.WorkerRepository;
import com.workbridge.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WorkerRepository workerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public Map<String, Object> register(Map<String, Object> request) {
        String email = (String) request.get("email");
        String password = (String) request.get("password");
        String role = (String) request.get("role"); // "CUSTOMER" or "WORKER"
        String name = (String) request.getOrDefault("name", role.equalsIgnoreCase("CUSTOMER") ? "Customer" : "Worker");

        Map<String, Object> response = new HashMap<>();

        if (userRepository.findByEmail(email).isPresent()) {
            response.put("success", false);
            response.put("message", "Email is already registered.");
            return response;
        }

        // Create User
        User user = new User(email, passwordEncoder.encode(password), role, name);
        userRepository.save(user);

        // If Worker, create default profile
        if ("WORKER".equalsIgnoreCase(role)) {
            String skill = (String) request.getOrDefault("skill", "");
            int experience = ((Number) request.getOrDefault("experience", 0)).intValue();
            String location = (String) request.getOrDefault("location", "");
            double expectedSalary = ((Number) request.getOrDefault("expectedSalary", 0.0)).doubleValue();

            Worker worker = new Worker(name, email, user.getPassword(), skill, experience, location, expectedSalary);
            workerRepository.save(worker);
        }

        response.put("success", true);
        response.put("message", "Registration successful.");
        return response;
    }

    public Map<String, Object> login(String email, String password) {
        Map<String, Object> response = new HashMap<>();
        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isEmpty()) {
            response.put("success", false);
            response.put("message", "User not found.");
            return response;
        }

        User user = userOpt.get();
        if (!passwordEncoder.matches(password, user.getPassword())) {
            response.put("success", false);
            response.put("message", "Incorrect password.");
            return response;
        }

        // Generate JWT Token
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());

        response.put("success", true);
        response.put("token", token);
        response.put("role", user.getRole());
        response.put("email", user.getEmail());
        response.put("id", user.getId());
        response.put("name", user.getName());
        return response;
    }
}
