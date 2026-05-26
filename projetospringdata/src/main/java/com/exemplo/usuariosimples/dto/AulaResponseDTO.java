package com.exemplo.usuariosimples.dto;

public class AulaResponseDTO {

    private Long id;
    private Long cursoId;
    private String titulo;
    private String descricao;
    private Integer ordem;

    public AulaResponseDTO() {
    }

    public AulaResponseDTO(Long id, Long cursoId, String titulo, String descricao, Integer ordem) {
        this.id = id;
        this.cursoId = cursoId;
        this.titulo = titulo;
        this.descricao = descricao;
        this.ordem = ordem;
    }

    public Long getId() {
        return id;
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
}