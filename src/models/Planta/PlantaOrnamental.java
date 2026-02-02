package models.Planta;

public class PlantaOrnamental extends Planta {

    public PlantaOrnamental(
            String nome,
            double preco,
            int quantidadeEmEstoque,
            String ambienteIdeal,
            int regasPorSemana
    ) {
        super(nome, preco, quantidadeEmEstoque, ambienteIdeal, regasPorSemana);
    }

    @Override
    public String getTipoPlanta() {
        return "Ornamental";
    }
}
