package service;

import interfaces.Catalogavel;
import models.Produto.Produto;
import repository.ProdutoRepository;

import java.util.List;

public class CatalogoProdutosService implements Catalogavel {

    private final ProdutoRepository repository = new ProdutoRepository();

    @Override
    public void adicionar(Produto produto) {
        if (produto == null) {
            System.out.println("❌ Produto inválido.");
            return;
        }

        repository.salvar(produto);
        System.out.println("✅ Produto adicionado ao catálogo.");
    }

    @Override
    public Produto buscarPorNome(String nome) {
        if (nome == null || nome.isBlank()) {
            return null;
        }

        return repository.buscarPorNome(nome);
    }

    @Override
    public List<Produto> listarTodos() {
        return repository.listarTodos();
    }
}
