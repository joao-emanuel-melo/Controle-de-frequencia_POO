package com.frequencia.backendjava.service;
import com.frequencia.backendjava.model.Aluno;
import com.frequencia.backendjava.model.Frequencia;
import com.frequencia.backendjava.repository.AlunoRepository;
import com.frequencia.backendjava.strategy.ReconhecimentoStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ReconhecimentoService {
    @Autowired
    private ReconhecimentoStrategy strategy;
    @Autowired
    private AlunoRepository alunoRepository;
    @Autowired
    private FrequenciaService frequenciaService;
    @Autowired
    private CatracaService catracaService;

    public Optional<Frequencia> processarFrame(String frame) {
        List<Aluno> alunos = alunoRepository.findAll();
        Optional<Aluno> alunoIdentificado = strategy.identificarAluno(frame, alunos);
        
        if (alunoIdentificado.isPresent() && alunoIdentificado.get().isAtivo()) {
            Frequencia freq = frequenciaService.registrarEntrada(alunoIdentificado.get());
            catracaService.liberar();
            return Optional.of(freq);
        } else {
            catracaService.bloquear();
            return Optional.empty();
        }
    }
}