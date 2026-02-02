package models.Produto;

public abstract class Produto {
    private String nome;
    private double preco;
    protected int quantidadeEmEstoque;

    protected  Produto(String nome, double preco, int quantidadeEmEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public String getNome() {
        return nome;
    }
    public double getPreco(){
        return preco;
    }
    public int getQuantidadeEmEstoque(){
        return quantidadeEmEstoque;
    }
    public void aumentarQuantidade(int quantidade) {
        this.quantidadeEmEstoque += quantidade;
    }

   public void diminuirQuantidade(int quantidade) {
        this.quantidadeEmEstoque -= quantidade;
    }

    public abstract String getCategoria();

}
