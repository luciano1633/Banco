package com.duoc.banco_xyz.controller;

import com.duoc.banco_xyz.model.Transaccion;
import com.duoc.banco_xyz.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/transacciones")
public class TransaccionesController {

    @Autowired
    private DataService dataService;

    @GetMapping
    public List<Transaccion> getAllTransacciones() {
        return dataService.getTransacciones();
    }

    @GetMapping("/{id}")
    public Transaccion getTransaccion(@PathVariable long id) {
        return dataService.getTransacciones().stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
