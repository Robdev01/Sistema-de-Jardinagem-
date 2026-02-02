package models;

public class PlantaMedicinal extends Planta{
    public PlantaMedicinal(String nome, String ambiente, int regasPorSemana){
        super(nome, ambiente, regasPorSemana);
    }

    @Override
    public String getTipo() {
        return "Medicinal";
    }
}
