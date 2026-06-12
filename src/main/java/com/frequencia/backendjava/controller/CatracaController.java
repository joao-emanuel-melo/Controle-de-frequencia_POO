package com.frequencia.backendjava.controller;
import com.frequencia.backendjava.service.CatracaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/catraca")
public class CatracaController {
    @Autowired
    private CatracaService catracaService;

    @GetMapping("/status")
    public String status() {
        return "Status atual da catraca: " + catracaService.getStatus();
    }
}