package br.com.raizes.api.service;

import br.com.raizes.api.entity.Produto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProdutoService {

    private final List<Produto> produtos = new ArrayList<>();
    private Long proximoId = 1L;

    public List<Produto> listarTodos() {
        return produtos;
    }

    public Produto buscarPorId(Long id) {
        return produtos.stream()
                .filter(produto -> produto.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Produto salvar(Produto produto) {

        produto.setId(proximoId++);
        produtos.add(produto);

        return produto;
    }

    public Produto atualizar(Long id, Produto produtoAtualizado) {

        Produto produto = buscarPorId(id);

        if (produto == null) {
            return null;
        }

        produto.setNome(produtoAtualizado.getNome());
        produto.setPreco(produtoAtualizado.getPreco());
        produto.setEstoque(produtoAtualizado.getEstoque());

        return produto;
    }

    public boolean excluir(Long id) {

        Produto produto = buscarPorId(id);

        if (produto == null) {
            return false;
        }

        produtos.remove(produto);

        return true;
    }
}