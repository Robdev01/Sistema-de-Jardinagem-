package service;

import interfaces.Catalogavel;
import models.Planta.Planta;
import repository.PlantaRepository;

public class CatalogoPlantasService implements Catalogavel {

    private final PlantaRepository repository = new PlantaRepository();

    @Override
    public void adicionarPlanta(Planta planta) {
        repository.salvar(planta);
        System.out.println("✅ Planta cadastrada com sucesso!");
    }

    @Override
    public Planta buscarPorNome(String nome) {
        return repository.buscarPorNome(nome);
    }

    @Override
    public void listarPlantas() {
        if (repository.listarTodas().isEmpty()) {
            System.out.println("Nenhuma planta cadastrada.");
            return;
        }

        repository.listarTodas().forEach(planta ->
                System.out.println(
                        "- " + planta.getNome() +
                                " (" + planta.getTipo() + ")"
                )
        );

    }

}
