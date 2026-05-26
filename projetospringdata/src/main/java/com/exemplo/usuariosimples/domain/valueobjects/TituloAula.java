package com.exemplo.usuariosimples.domain.valueobjects;

import jakarta.persistence.Embeddable;

@Embeddable
public class TituloAula {

    private String valor;

    public TituloAula() {
    }

    public TituloAula(String valor) {
        this.valor = valor != null && !valor.isBlank() ? valor : "Aula sem título";
    }

    public String getValor() {
        return valor;
    }
}