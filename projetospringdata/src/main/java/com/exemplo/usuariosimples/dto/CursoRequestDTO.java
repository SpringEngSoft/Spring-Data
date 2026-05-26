package com.exemplo.usuariosimples.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CursoRequestDTO {

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @NotNull(message = "Total de horas é obrigatório")
    private Long totalHoras;

    public CursoRequestDTO() {
    }

    public CursoRequestDTO(String nome, Long totalHoras) {
        this.nome = nome;
        this.totalHoras = totalHoras;
    }

    public String getNome() {
        return nome;
    }

    public Long getTotalHoras() {
        return totalHoras;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTotalHoras(Long totalHoras) {
        this.totalHoras = totalHoras;
    }
}