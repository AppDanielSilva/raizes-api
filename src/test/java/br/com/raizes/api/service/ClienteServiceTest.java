package br.com.raizes.api.service;

import br.com.raizes.api.entity.Cliente;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ClienteServiceTest {

    @Test
    void deveSalvarCliente() {

        ClienteService service = new ClienteService();

        Cliente cliente = new Cliente();
        cliente.setNome("Daniel");

        Cliente salvo = service.salvar(cliente);

        assertNotNull(salvo);
        assertEquals("Daniel", salvo.getNome());
    }

    @Test
    void deveBuscarClientePorId() {

        ClienteService service = new ClienteService();

        Cliente cliente = new Cliente();
        cliente.setNome("Maria");

        service.salvar(cliente);

        Cliente encontrado = service.buscarPorId(1L);

        assertNotNull(encontrado);
        assertEquals("Maria", encontrado.getNome());
    }
}