package models.Ferramenta;

import models.Produto.Produto;

public class Ferramenta extends Produto {

    private String material;
    private String finalidade;

    public Ferramenta(
            String nome,
            double preco,
            int quantidadeEmEstoque,
            String material,
            String finalidade
    ) {
        super(nome, preco, quantidadeEmEstoque);
        this.material = material;
        this.finalidade = finalidade;
    }

    public String getMaterial() {
        return material;
    }

    public String getFinalidade() {
        return finalidade;
    }

    @Override
    public String getCategoria() {
        return "Ferramenta";
    }
}
