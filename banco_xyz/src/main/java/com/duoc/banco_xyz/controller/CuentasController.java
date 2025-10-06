package com.duoc.banco_xyz.controller;

import com.duoc.banco_xyz.model.Cuenta;
import com.duoc.banco_xyz.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
public class CuentasController {

    @Autowired
    private DataService dataService;

    @GetMapping
    public List<Cuenta> getAllCuentas() {
        return dataService.getCuentas();
    }

    @GetMapping("/{cuentaId}")
    public Cuenta getCuenta(@PathVariable long cuentaId) {
        return dataService.getCuentas().stream()
                .filter(c -> c.getCuentaId() == cuentaId)
                .findFirst()
                .orElse(null);
    }
}
