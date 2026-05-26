package com.exemplo.usuariosimples.dto;

import java.time.LocalDate;

public class PremiacaoResponseDTO {

    private Long id;
    private Long alunoId;
    private Long cursoId;
    private Integer pontos;
    private String motivo;
    private LocalDate dataPremiacao;

    public PremiacaoResponseDTO() {
    }

    public PremiacaoResponseDTO(Long id, Long alunoId, Long cursoId, Integer pontos, String motivo, LocalDate dataPremiacao) {
        this.id = id;
        this.alunoId = alunoId;
        this.cursoId = cursoId;
        this.pontos = pontos;
        this.motivo = motivo;
        this.dataPremiacao = dataPremiacao;
    }

    public Long getId() {
        return id;
    }

    public Long getAlunoId() {
        return alunoId;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public Integer getPontos() {
        return pontos;
    }

    public String getMotivo() {
        return motivo;
    }

    public LocalDate getDataPremiacao() {
        return dataPremiacao;
    }
}