package com.victor.cliente;

public interface IClienteDao {

    Boolean atualizar(Cliente cliente);

    Cliente buscarPorCpf(Long cpf);

    void excluir(Long cpf);
}
