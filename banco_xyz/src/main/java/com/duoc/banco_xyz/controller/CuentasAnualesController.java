package com.duoc.banco_xyz.controller;

import com.duoc.banco_xyz.model.CuentaAnual;
import com.duoc.banco_xyz.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas-anuales")
public class CuentasAnualesController {

    @Autowired
    private DataService dataService;

    @GetMapping
    public List<CuentaAnual> getAllCuentasAnuales() {
        return dataService.getCuentasAnuales();
    }
}
