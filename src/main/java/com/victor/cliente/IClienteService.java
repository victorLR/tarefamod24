package com.victor.cliente;

public interface IClienteService {

    Boolean atualizar(Cliente cliente);

    Cliente buscarPorCpf(Long cpf);

    void excluir(Long cpf);
}
