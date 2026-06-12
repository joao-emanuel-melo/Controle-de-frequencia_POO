package com.frequencia.backendjava.strategy;
import com.frequencia.backendjava.model.Aluno;
import java.util.Optional;
import java.util.List;

public interface ReconhecimentoStrategy {
    Optional<Aluno> identificarAluno(String frame, List<Aluno> alunosDb);
}