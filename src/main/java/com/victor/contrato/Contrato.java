package com.victor.contrato;

public class Contrato {

    private Long numero;
    private String descricao;

    public Contrato(Long numero, String descricao) {
        this.numero = numero;
        this.descricao = descricao;
    }

    public Long getNumero() {
        return numero;
    }

    public String getDescricao() {
        return descricao;
    }
}
