package com.victor.cliente;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ClienteServiceTest {

    private IClienteService clienteService;

    @BeforeEach
    void setUp() {
        IClienteDao clienteDao = new ClienteDao();
        clienteService = new ClienteService(clienteDao);
    }

    @Test
    void deveAtualizarCliente() {
        Cliente cliente = new Cliente(12345678901L, "Victor");
        Boolean resultado = clienteService.atualizar(cliente);
        assertTrue(resultado);
    }


    @Test
    void deveBuscarClientePorCpf() {
        Cliente cliente = new Cliente(12345678901L, "Victor");
        clienteService.atualizar(cliente);


        Cliente clienteEncontrado = clienteService.buscarPorCpf(12345678901L);

        assertNotNull(clienteEncontrado);
    }

    @Test
    void deveExcluirCliente() {
        Cliente cliente = new Cliente(12345678901L, "Victor");
        clienteService.atualizar(cliente);

        clienteService.excluir(12345678901L);

        Cliente clienteExcluido = clienteService.buscarPorCpf(12345678901L);

        assertNull(clienteExcluido);
    }


}
