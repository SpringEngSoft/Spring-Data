package com.exemplo.usuariosimples.dto;

public class AdministradorResponseDTO {

    private Long id;
    private String nome;
    private String email;
    private String nivelAcesso;

    public AdministradorResponseDTO() {
    }

    public AdministradorResponseDTO(Long id, String nome, String email, String nivelAcesso) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.nivelAcesso = nivelAcesso;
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

    public String getNivelAcesso() {
        return nivelAcesso;
    }
}