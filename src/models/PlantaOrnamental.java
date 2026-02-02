package models;

public class PlantaOrnamental extends Planta{
    public PlantaOrnamental(String nome, String ambiente, int regasPorSemana){
        super(nome, ambiente, regasPorSemana);
    }

    @Override
    public String getTipo() {
        return "Ornamental";
    }

}
