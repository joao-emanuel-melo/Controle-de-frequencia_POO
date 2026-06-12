package com.frequencia.backendjava.service;
import com.frequencia.backendjava.model.Aluno;
import com.frequencia.backendjava.model.Frequencia;
import com.frequencia.backendjava.repository.FrequenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class FrequenciaService {
    @Autowired
    private FrequenciaRepository frequenciaRepository;

    public Frequencia registrarEntrada(Aluno aluno) {
        Frequencia frequencia = new Frequencia();
        frequencia.setAluno(aluno);
        frequencia.setDataHora(LocalDateTime.now());
        frequencia.setTipoRegistro("ENTRADA");
        return frequenciaRepository.save(frequencia);
    }
}