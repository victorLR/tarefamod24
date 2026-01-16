package com.victor.cliente;

import java.util.HashMap;
import java.util.Map;

public class ClienteDao implements IClienteDao {

    private Map<Long, Cliente> banco = new HashMap<>();

    @Override
    public Boolean atualizar(Cliente cliente) {
        banco.put(cliente.getCpf(), cliente);
        return true;
    }

    @Override
    public Cliente buscarPorCpf(Long cpf) {
        return banco.get(cpf);
    }

    @Override
    public void excluir(Long cpf) {
        banco.remove(cpf);
    }
}
