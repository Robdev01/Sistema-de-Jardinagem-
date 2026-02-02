package service;


import interfaces.Estocavel;
import models.Produto.Produto;

public class EstoqueService implements Estocavel {

    @Override
    public void adicionarEstoque(Produto produto, int quantidade) {

        if (produto == null || quantidade <= 0) {
            System.out.println("❌ Dados inválidos.");
            return;
        }

        produto.aumentarQuantidade(quantidade);
        System.out.println("📦 Estoque atualizado com sucesso.");
    }

    @Override
    public void removerEstoque(Produto produto, int quantidade) {

        if (produto == null || quantidade <= 0) {
            System.out.println("❌ Dados inválidos.");
            return;
        }

        if (produto.getQuantidadeEmEstoque() < quantidade) {
            System.out.println("❌ Estoque insuficiente.");
            return;
        }

        produto.diminuirQuantidade(quantidade);
        System.out.println("📉 Estoque atualizado com sucesso.");
    }
}
