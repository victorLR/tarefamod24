package com.victor.contrato;

public interface IContratoDao {

    Boolean atualizar(Contrato contrato);

    Contrato buscarPorNumero(Long numero);

    void excluir(Long numero);
}

