package com.victor.contrato;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContratoServiceTest {

    private IContratoService contratoService;

    @BeforeEach
    void setUp() {
        IContratoDao contratoDao = new ContratoDao();
        contratoService = new ContratoService(contratoDao);
    }

    @Test
    void deveAtualizarContrato() {
        Contrato contrato = new Contrato(1L, "Contrato de teste");
        Boolean resultado = contratoService.atualizar(contrato);
        assertTrue(resultado);
    }


    @Test
    void deveBuscarContratoPorNumero() {
        Contrato contrato = new Contrato(1L, "Contrato de teste");
        contratoService.atualizar(contrato);


        Contrato contratoEncontrado = contratoService.buscarPorNumero(1L);

        assertNotNull(contratoEncontrado);
    }

    @Test
    void deveExcluirContrato() {
        Contrato contrato = new Contrato(1L, "Contrato de teste");
        contratoService.atualizar(contrato);


        contratoService.excluir(1L);

        Contrato contratoExcluido = contratoService.buscarPorNumero(1L);

        assertNull(contratoExcluido);
    }
}
