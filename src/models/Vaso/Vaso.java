package models.Vaso;

import models.Produto.Produto;

public class Vaso extends Produto {

    private String material;
    private String tamanho;

    public Vaso(
            String nome,
            double preco,
            int quantidadeEmEstoque,
            String material,
            String tamanho
    ) {
        super(nome, preco, quantidadeEmEstoque);
        this.material = material;
        this.tamanho = tamanho;
    }

    public String getMaterial() {
        return material;
    }

    public String getTamanho() {
        return tamanho;
    }

    @Override
    public String getCategoria() {
        return "Vaso";
    }
}
