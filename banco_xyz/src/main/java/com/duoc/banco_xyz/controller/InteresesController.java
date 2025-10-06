package com.duoc.banco_xyz.controller;

import com.duoc.banco_xyz.model.Interes;
import com.duoc.banco_xyz.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/intereses")
public class InteresesController {

    @Autowired
    private DataService dataService;

    @GetMapping
    public List<Interes> getAllIntereses() {
        return dataService.getIntereses();
    }
}
