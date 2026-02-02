package models.Planta;

public class PlantaMedicinal extends Planta {

    public PlantaMedicinal(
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
        return "Medicinal";
    }
}
