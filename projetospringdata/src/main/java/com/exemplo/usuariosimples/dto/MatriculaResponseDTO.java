package com.exemplo.usuariosimples.dto;

import java.time.LocalDate;

public class MatriculaResponseDTO {

    private Long id;
    private Long alunoId;
    private Long cursoId;
    private LocalDate dataMatricula;

    public MatriculaResponseDTO() {
    }

    public MatriculaResponseDTO(Long id, Long alunoId, Long cursoId, LocalDate dataMatricula) {
        this.id = id;
        this.alunoId = alunoId;
        this.cursoId = cursoId;
        this.dataMatricula = dataMatricula;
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

    public LocalDate getDataMatricula() {
        return dataMatricula;
    }
}