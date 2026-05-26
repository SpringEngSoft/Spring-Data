package com.exemplo.usuariosimples.dto;

import jakarta.validation.constraints.NotNull;

public class PremiacaoRequestDTO {

    @NotNull(message = "ID do aluno é obrigatório")
    private Long alunoId;

    @NotNull(message = "ID do curso é obrigatório")
    private Long cursoId;

    @NotNull(message = "Pontos são obrigatórios")
    private Integer pontos;

    private String motivo;

    public PremiacaoRequestDTO() {
    }

    public PremiacaoRequestDTO(Long alunoId, Long cursoId, Integer pontos, String motivo) {
        this.alunoId = alunoId;
        this.cursoId = cursoId;
        this.pontos = pontos;
        this.motivo = motivo;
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

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public void setPontos(Integer pontos) {
        this.pontos = pontos;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
}