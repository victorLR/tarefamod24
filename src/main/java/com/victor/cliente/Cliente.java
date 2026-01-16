package com.victor.cliente;

public class Cliente {

    private Long cpf;
    private String nome;

    public Cliente(Long cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    public Long getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }
}
