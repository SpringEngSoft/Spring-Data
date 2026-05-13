package com.exemplo.usuariosimples.dto;

public class ProfessorResponseDTO {

    private Long id;
    private String nome;
    private String email;
    private String area;

    public ProfessorResponseDTO() {
    }

    public ProfessorResponseDTO(Long id, String nome, String email, String area) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.area = area;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getArea() {
        return area;
    }
}