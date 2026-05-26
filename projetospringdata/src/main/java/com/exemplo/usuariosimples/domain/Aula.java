package com.exemplo.usuariosimples.domain;

import com.exemplo.usuariosimples.domain.valueobjects.TituloAula;
import jakarta.persistence.*;

@Entity
@Table(name = "aulas")
public class Aula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "curso_id", nullable = false)
    private Long cursoId;

    @Embedded
    @AttributeOverride(name = "valor", column = @Column(name = "titulo", nullable = false, length = 100))
    private TituloAula titulo;

    @Column(length = 255)
    private String descricao;

    @Column(nullable = false)
    private Integer ordem;

    public Aula() {
    }

    public Aula(Long cursoId, TituloAula titulo, String descricao, Integer ordem) {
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

    public TituloAula getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public Integer getOrdem() {
        return ordem;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public void setTitulo(TituloAula titulo) {
        this.titulo = titulo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setOrdem(Integer ordem) {
        this.ordem = ordem;
    }
}