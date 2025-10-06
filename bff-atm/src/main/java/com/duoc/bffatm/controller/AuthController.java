package com.duoc.bffatm.controller;

import com.duoc.bffatm.config.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil = new JwtUtil();

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        if ("atmuser".equals(request.getUsername()) && "atmpass".equals(request.getPassword())) {
            String token = jwtUtil.generateToken(request.getUsername(), "ATM");
            return ResponseEntity.ok(Map.of("token", token));
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}