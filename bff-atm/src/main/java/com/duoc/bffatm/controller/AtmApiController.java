package com.duoc.bffatm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class AtmApiController {

    @Autowired
    private RestTemplate restTemplate;

    private final String BASE_URL = "http://banco-xyz:8080";

    @GetMapping("/saldo/{cuentaId}")
    public ResponseEntity<Map<String, Object>> getSaldo(@PathVariable Long cuentaId) {
        // Consulta de saldo para cajeros
        ResponseEntity<List> response = restTemplate.getForEntity(BASE_URL + "/api/cuentas", List.class);
        List<Map<String, Object>> cuentas = response.getBody();
        Map<String, Object> cuenta = cuentas.stream()
            .filter(c -> cuentaId.longValue() == ((Number) c.get("cuentaId")).longValue())
            .findFirst()
            .orElse(null);
        if (cuenta != null) {
            return ResponseEntity.ok(Map.of("saldo", cuenta.get("saldo")));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/retiro")
    public ResponseEntity<String> realizarRetiro(@RequestBody Map<String, Object> retiro) {
        // Simular retiro - en realidad, llamar al microservicio para actualizar
        Long cuentaId = ((Number) retiro.get("cuentaId")).longValue();
        Double monto = ((Number) retiro.get("monto")).doubleValue();
        // Lógica para validar y procesar retiro
        return ResponseEntity.ok("Retiro procesado");
    }

    @GetMapping("/transacciones/{cuentaId}")
    public ResponseEntity<List<Map<String, Object>>> getTransaccionesRecientes(@PathVariable Long cuentaId) {
        ResponseEntity<List> response = restTemplate.getForEntity(BASE_URL + "/api/transacciones", List.class);
        List<Map<String, Object>> transacciones = response.getBody();
        List<Map<String, Object>> recientes = transacciones.stream()
            .filter(tx -> cuentaId.longValue() == ((Number) tx.get("id")).longValue())
            .limit(5) // Últimas 5
            .collect(Collectors.toList());
        return ResponseEntity.ok(recientes);
    }
}