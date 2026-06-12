package com.frequencia.backendjava.dto;

import com.frequencia.backendjava.model.Frequencia;
import java.time.LocalDateTime;

public class FrequenciaDTO {

    private Long id;
    private Long alunoId;
    private String nomeAluno;
    private String turmaAluno;
    private LocalDateTime dataHora;
    private String tipoRegistro;

    public FrequenciaDTO() {}

    public FrequenciaDTO(Frequencia frequencia) {
        this.id = frequencia.getId();
        this.alunoId = frequencia.getAluno().getId();
        this.nomeAluno = frequencia.getAluno().getNome();
        this.turmaAluno = frequencia.getAluno().getTurma();
        this.dataHora = frequencia.getDataHora();
        this.tipoRegistro = frequencia.getTipoRegistro();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getAlunoId() { return alunoId; }
    public void setAlunoId(Long alunoId) { this.alunoId = alunoId; }

    public String getNomeAluno() { return nomeAluno; }
    public void setNomeAluno(String nomeAluno) { this.nomeAluno = nomeAluno; }

    public String getTurmaAluno() { return turmaAluno; }
    public void setTurmaAluno(String turmaAluno) { this.turmaAluno = turmaAluno; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public String getTipoRegistro() { return tipoRegistro; }
    public void setTipoRegistro(String tipoRegistro) { this.tipoRegistro = tipoRegistro; }
}