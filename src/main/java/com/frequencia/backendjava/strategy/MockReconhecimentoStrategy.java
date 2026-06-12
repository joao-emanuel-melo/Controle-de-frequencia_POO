package com.frequencia.backendjava.strategy;
import com.frequencia.backendjava.model.Aluno;
import org.springframework.stereotype.Component;
import java.util.Optional;
import java.util.List;

@Component
public class MockReconhecimentoStrategy implements ReconhecimentoStrategy {
    @Override
    public Optional<Aluno> identificarAluno(String frame, List<Aluno> alunosDb) {
        return alunosDb.stream()
                .filter(a -> frame.equals(String.valueOf(a.getId())))
                .findFirst();
    }
}