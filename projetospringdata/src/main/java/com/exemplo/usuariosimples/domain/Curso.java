package com.exemplo.usuariosimples.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "cursos")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(name = "total_horas", nullable = false)
    private Long totalHoras;

    public Curso() {
    }

    public Curso(String nome, Long totalHoras) {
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

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTotalHoras(Long totalHoras) {
        this.totalHoras = totalHoras;
    }
}