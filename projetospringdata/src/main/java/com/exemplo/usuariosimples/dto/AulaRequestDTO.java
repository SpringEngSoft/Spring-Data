package com.exemplo.usuariosimples.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AulaRequestDTO {

    @NotNull(message = "ID do curso é obrigatório")
    private Long cursoId;

    @NotBlank(message = "Título da aula é obrigatório")
    private String titulo;

    private String descricao;

    @NotNull(message = "Ordem da aula é obrigatória")
    private Integer ordem;

    public AulaRequestDTO() {
    }

    public AulaRequestDTO(Long cursoId, String titulo, String descricao, Integer ordem) {
        this.cursoId = cursoId;
        this.titulo = titulo;
        this.descricao = descricao;
        this.ordem = ordem;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public Integer getOrdem() {
        return ordem;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setOrdem(Integer ordem) {
        this.ordem = ordem;
    }
}