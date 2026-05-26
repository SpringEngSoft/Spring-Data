package com.exemplo.usuariosimples.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class MatriculaRequestDTO {

    @NotNull(message = "ID do aluno é obrigatório")
    private Long alunoId;

    @NotNull(message = "ID do curso é obrigatório")
    private Long cursoId;

    @NotNull(message = "Data da matrícula é obrigatória")
    private LocalDate dataMatricula;

    public MatriculaRequestDTO() {
    }

    public MatriculaRequestDTO(Long alunoId, Long cursoId, LocalDate dataMatricula) {
        this.alunoId = alunoId;
        this.cursoId = cursoId;
        this.dataMatricula = dataMatricula;
    }

    public Long getAlunoId() {
        return alunoId;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public LocalDate getDataMatricula() {
        return dataMatricula;
    }

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public void setDataMatricula(LocalDate dataMatricula) {
        this.dataMatricula = dataMatricula;
    }
}