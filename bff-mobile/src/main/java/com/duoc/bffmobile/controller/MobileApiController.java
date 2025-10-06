package com.duoc.bffmobile.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/mobile")
public class MobileApiController {

    @Autowired
    private RestTemplate restTemplate;

    private final String BASE_URL = "http://banco-xyz:8080";

    @GetMapping("/cuentas")
    public ResponseEntity<List<Map<String, Object>>> getCuentasLigeras() {
        // Para móvil, devolver solo datos esenciales: id, numero, saldo
        ResponseEntity<List> response = restTemplate.getForEntity(BASE_URL + "/api/cuentas", List.class);
        List<Map<String, Object>> cuentas = response.getBody();
        if (cuentas == null) {
            return ResponseEntity.ok(List.of());
        }
        List<Map<String, Object>> ligeras = cuentas.stream()
            .map(cuenta -> {
                Map<String, Object> map = new HashMap<>();
                map.put("nombre", cuenta.get("nombre"));
                map.put("tipo", cuenta.get("tipo"));
                map.put("saldo", cuenta.get("saldo"));
                return map;
            })
            .collect(Collectors.toList());
        return ResponseEntity.ok(ligeras);
    }

    @GetMapping("/transacciones")
    public ResponseEntity<List<Map<String, Object>>> getTransaccionesLigeras() {
        ResponseEntity<List> response = restTemplate.getForEntity(BASE_URL + "/api/transacciones", List.class);
        List<Map<String, Object>> transacciones = response.getBody();
        if (transacciones == null) {
            return ResponseEntity.ok(List.of());
        }
        List<Map<String, Object>> ligeras = transacciones.stream()
            .map(tx -> {
                Map<String, Object> map = new HashMap<>();
                map.put("id", tx.get("id"));
                map.put("tipo", tx.get("tipo"));
                map.put("monto", tx.get("monto"));
                map.put("fecha", tx.get("fecha"));
                return map;
            })
            .collect(Collectors.toList());
        return ResponseEntity.ok(ligeras);
    }
}