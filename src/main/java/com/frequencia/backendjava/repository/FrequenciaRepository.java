package com.frequencia.backendjava.repository;
import com.frequencia.backendjava.model.Frequencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FrequenciaRepository extends JpaRepository<Frequencia, Long> {
    List<Frequencia> findByAlunoId(Long alunoId);
    void deleteByAlunoId(Long alunoId);
}