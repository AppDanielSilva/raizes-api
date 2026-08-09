package br.com.raizes.api.service;

import br.com.raizes.api.entity.Pedido;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    private final List<Pedido> pedidos = new ArrayList<>();
    private Long proximoId = 1L;

    public List<Pedido> listarTodos() {
        return pedidos;
    }

    public Pedido buscarPorId(Long id) {
        return pedidos.stream()
                .filter(pedido -> pedido.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Pedido salvar(Pedido pedido) {

        pedido.setId(proximoId++);
        pedidos.add(pedido);

        return pedido;
    }

    public Pedido atualizar(Long id, Pedido pedidoAtualizado) {

        Pedido pedido = buscarPorId(id);

        if (pedido == null) {
            return null;
        }

        pedido.setClienteId(pedidoAtualizado.getClienteId());
        pedido.setProdutoId(pedidoAtualizado.getProdutoId());
        pedido.setQuantidade(pedidoAtualizado.getQuantidade());
        pedido.setValorTotal(pedidoAtualizado.getValorTotal());

        return pedido;
    }

    public boolean excluir(Long id) {

        Pedido pedido = buscarPorId(id);

        if (pedido == null) {
            return false;
        }

        pedidos.remove(pedido);

        return true;
    }
}