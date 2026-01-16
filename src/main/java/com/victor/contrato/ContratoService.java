package com.victor.contrato;

public class ContratoService implements IContratoService {

    private IContratoDao contratoDao;

    public ContratoService(IContratoDao contratoDao) {
        this.contratoDao = contratoDao;
    }

    @Override
    public Boolean atualizar(Contrato contrato) {
        return contratoDao.atualizar(contrato);
    }

    @Override
    public Contrato buscarPorNumero(Long numero) {
        return contratoDao.buscarPorNumero(numero);
    }

    @Override
    public void excluir(Long numero) {
        contratoDao.excluir(numero);
    }
}

