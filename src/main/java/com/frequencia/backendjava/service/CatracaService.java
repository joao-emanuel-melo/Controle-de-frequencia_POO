package com.frequencia.backendjava.service;
import org.springframework.stereotype.Service;

@Service
public class CatracaService {
    private String status = "BLOQUEADA";

    public void liberar() {
        this.status = "LIBERADA";
    }

    public void bloquear() {
        this.status = "BLOQUEADA";
    }

    public String getStatus() {
        return this.status;
    }
}