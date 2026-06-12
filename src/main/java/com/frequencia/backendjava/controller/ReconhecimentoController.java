package com.frequencia.backendjava.controller;
import com.frequencia.backendjava.model.Frequencia;
import com.frequencia.backendjava.service.ReconhecimentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/reconhecimento")
public class ReconhecimentoController {
    @Autowired
    private ReconhecimentoService reconhecimentoService;

    @PostMapping("/simular")
    public ResponseEntity<?> simularReconhecimento(@RequestParam String frame) {
        Optional<Frequencia> freq = reconhecimentoService.processarFrame(frame);
        if (freq.isPresent()) {
            return ResponseEntity.ok().body("Aluno reconhecido com sucesso! Frequência registrada.");
        }
        return ResponseEntity.status(401).body("Aluno não reconhecido ou inativo.");
    }
}