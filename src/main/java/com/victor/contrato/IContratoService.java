package com.victor.contrato;

public interface IContratoService {

    Boolean atualizar(Contrato contrato);

    Contrato buscarPorNumero(Long numero);

    void excluir(Long numero);
}


