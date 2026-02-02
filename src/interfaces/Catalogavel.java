package interfaces;

import models.Produto.Produto;
import java.util.List;

public interface Catalogavel {

    void adicionar(Produto produto);

    Produto buscarPorNome(String nome);

    List<Produto> listarTodos();
}
