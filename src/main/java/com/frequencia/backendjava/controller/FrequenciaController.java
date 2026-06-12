package com.frequencia.backendjava.controller;

import com.frequencia.backendjava.dto.FrequenciaDTO;
import com.frequencia.backendjava.repository.FrequenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/frequencias")
public class FrequenciaController {

    @Autowired
    private FrequenciaRepository frequenciaRepository;

    @GetMapping
    public List<FrequenciaDTO> listar() {
        return frequenciaRepository.findAll()
                .stream()
                .map(FrequenciaDTO::new)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FrequenciaDTO> buscarPorId(@PathVariable Long id) {
        return frequenciaRepository.findById(id)
                .map(FrequenciaDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}