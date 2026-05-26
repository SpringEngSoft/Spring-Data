package com.exemplo.usuariosimples.dto;

public class CursoResponseDTO {

    private Long id;
    private String nome;
    private Long totalHoras;

    public CursoResponseDTO() {
    }

    public CursoResponseDTO(Long id, String nome, Long totalHoras) {
        this.id = id;
        this.nome = nome;
        this.totalHoras = totalHoras;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Long getTotalHoras() {
        return totalHoras;
    }
}