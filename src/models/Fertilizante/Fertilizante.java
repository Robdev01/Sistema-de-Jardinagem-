package models.Fertilizante;


import models.Produto.Produto;

public class Fertilizante extends Produto {

    private String composicao;
    private String indicacao;

    public Fertilizante(
            String nome,
            double preco,
            int quantidadeEmEstoque,
            String composicao,
            String indicacao
    ) {
        super(nome, preco, quantidadeEmEstoque);
        this.composicao = composicao;
        this.indicacao = indicacao;
    }

    public String getComposicao() {
        return composicao;
    }

    public String getIndicacao() {
        return indicacao;
    }

    @Override
    public String getCategoria() {
        return "Fertilizante";
    }
}
