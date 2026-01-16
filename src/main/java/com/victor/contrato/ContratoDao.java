package com.victor.contrato;

import java.util.HashMap;
import java.util.Map;

public class ContratoDao implements IContratoDao {

    private Map<Long, Contrato> banco = new HashMap<>();

    @Override
    public Boolean atualizar(Contrato contrato) {
        banco.put(contrato.getNumero(), contrato);
        return true;
    }

    @Override
    public Contrato buscarPorNumero(Long numero) {
        return banco.get(numero);
    }

    @Override
    public void excluir(Long numero) {
        banco.remove(numero);
    }
}

