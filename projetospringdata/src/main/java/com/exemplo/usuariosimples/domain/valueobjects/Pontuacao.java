package com.exemplo.usuariosimples.domain.valueobjects;

import jakarta.persistence.Embeddable;

@Embeddable
public class Pontuacao {

    private Integer valor;

    public Pontuacao() {
    }

    public Pontuacao(Integer valor) {
        this.valor = valor != null && valor > 0 ? valor : 0;
    }

    public Integer getValor() {
        return valor;
    }
}