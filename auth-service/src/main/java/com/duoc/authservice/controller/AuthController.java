package com.duoc.authservice.controller;

import com.duoc.authservice.config.JwtUtil;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil = new JwtUtil();
    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/login")
    @CircuitBreaker(name = "authService", fallbackMethod = "loginFallback")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        System.out.println("Received username: '" + request.getUsername() + "', password: '" + request.getPassword() + "'");
        // Simulate calling another service
        String response = restTemplate.getForObject("http://localhost:8080/api/cuentas", String.class);
        if ("authuser".equals(request.getUsername()) && "authpass".equals(request.getPassword())) {
            String token = jwtUtil.generateToken(request.getUsername(), "AUTH");
            return ResponseEntity.ok(Map.of("token", token));
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }

    public ResponseEntity<?> loginFallback(LoginRequest request, Throwable t) {
        return ResponseEntity.status(503).body("Service unavailable: " + t.getMessage());
    }
}

class LoginRequest {
    private String username;
    private String password;

    // Getters and setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}