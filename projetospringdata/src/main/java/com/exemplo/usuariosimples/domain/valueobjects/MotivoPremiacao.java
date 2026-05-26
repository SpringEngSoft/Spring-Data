package com.exemplo.usuariosimples.domain.valueobjects;

import jakarta.persistence.Embeddable;

@Embeddable
public class MotivoPremiacao {

    private String valor;

    public MotivoPremiacao() {
    }

    public MotivoPremiacao(String valor) {
        this.valor = valor != null && !valor.isBlank() ? valor : "AULA_ASSISTIDA";
    }

    public String getValor() {
        return valor;
    }
}