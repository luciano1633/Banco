package com.duoc.bffweb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/web")
public class WebApiController {

    @Autowired
    private RestTemplate restTemplate;

    private final String BASE_URL = "http://banco-xyz:8080"; // URL del microservicio principal

    @GetMapping("/cuentas")
    public ResponseEntity<List<Map<String, Object>>> getCuentasCompletas() {
        // Para web, devolver datos completos
        ResponseEntity<List> response = restTemplate.getForEntity(BASE_URL + "/api/cuentas", List.class);
        return ResponseEntity.ok(response.getBody());
    }

    @GetMapping("/transacciones")
    public ResponseEntity<List<Map<String, Object>>> getTransaccionesCompletas() {
        ResponseEntity<List> response = restTemplate.getForEntity(BASE_URL + "/api/transacciones", List.class);
        return ResponseEntity.ok(response.getBody());
    }

    @GetMapping("/intereses")
    public ResponseEntity<List<Map<String, Object>>> getInteresesCompletos() {
        ResponseEntity<List> response = restTemplate.getForEntity(BASE_URL + "/api/intereses", List.class);
        return ResponseEntity.ok(response.getBody());
    }

    @GetMapping("/cuentas-anuales")
    public ResponseEntity<List<Map<String, Object>>> getCuentasAnualesCompletas() {
        ResponseEntity<List> response = restTemplate.getForEntity(BASE_URL + "/api/cuentas-anuales", List.class);
        return ResponseEntity.ok(response.getBody());
    }
}