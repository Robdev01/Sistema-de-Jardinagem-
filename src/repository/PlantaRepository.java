package repository;

import models.Planta.Planta;

import java.util.ArrayList;
import java.util.List;

public class PlantaRepository {

    private final List<Planta> plantas = new ArrayList<>();

    public void salvar(Planta planta) {
        plantas.add(planta);
    }

    public Planta buscarPorNome(String nome) {
        for (Planta p : plantas) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }

    public List<Planta> listarTodas() {
        return plantas;
    }
}
