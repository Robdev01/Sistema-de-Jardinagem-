package interfaces;

import models.Produto.Produto;

public interface Estocavel {

    void adicionarEstoque(Produto produto, int quantidade);

    void removerEstoque(Produto produto, int quantidade);
}
