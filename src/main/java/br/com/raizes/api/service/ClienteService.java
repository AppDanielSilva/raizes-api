package br.com.raizes.api.service;

import br.com.raizes.api.entity.Cliente;
import br.com.raizes.api.util.JsonUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ClienteService {

    private final List<Cliente> clientes = new ArrayList<>();
    private Long proximoId = 1L;

    public ClienteService() {

        Cliente[] dados = JsonUtil.carregar("clientes.json", Cliente[].class);

        if (dados != null) {
            clientes.addAll(Arrays.asList(dados));

            if (!clientes.isEmpty()) {

                long maiorId = 0L;

                for (Cliente cliente : clientes) {
                    if (cliente.getId() != null && cliente.getId() > maiorId) {
                        maiorId = cliente.getId();
                    }
                }

                proximoId = maiorId + 1;
            }
        }
    }

    public List<Cliente> listarTodos() {
        return clientes;
    }

    public Cliente buscarPorId(Long id) {
        return clientes.stream()
                .filter(cliente -> cliente.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Cliente salvar(Cliente cliente) {

        cliente.setId(proximoId++);
        clientes.add(cliente);

        JsonUtil.salvar("clientes.json", clientes);

        return cliente;
    }

    public Cliente atualizar(Long id, Cliente clienteAtualizado) {

        Cliente cliente = buscarPorId(id);

        if (cliente == null) {
            return null;
        }

        cliente.setNome(clienteAtualizado.getNome());
        cliente.setCpf(clienteAtualizado.getCpf());
        cliente.setEmail(clienteAtualizado.getEmail());
        cliente.setTelefone(clienteAtualizado.getTelefone());
        cliente.setPontosFidelidade(clienteAtualizado.getPontosFidelidade());

        JsonUtil.salvar("clientes.json", clientes);

        return cliente;
    }

    public boolean excluir(Long id) {

        Cliente cliente = buscarPorId(id);

        if (cliente == null) {
            return false;
        }

        clientes.remove(cliente);

        JsonUtil.salvar("clientes.json", clientes);

        return true;
    }
}