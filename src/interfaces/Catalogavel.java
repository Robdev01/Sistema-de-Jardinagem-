package interfaces;

import models.Planta;

public interface Catalogavel {

    void adicionarPlanta(Planta planta);
    Planta buscarPorNome(String nome);
    void listarPlantas();
}
