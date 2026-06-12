package com.frequencia.backendjava.controller;
import com.frequencia.backendjava.model.Frequencia;
import com.frequencia.backendjava.repository.FrequenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/frequencias")
public class FrequenciaController {
    @Autowired
    private FrequenciaRepository frequenciaRepository;

    @GetMapping
    public List<Frequencia> listar() {
        return frequenciaRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Frequencia> buscarPorId(@PathVariable Long id) {
        return frequenciaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}