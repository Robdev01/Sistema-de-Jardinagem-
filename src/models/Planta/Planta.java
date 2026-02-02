package models.Planta;

import models.Produto.Produto;

public abstract class Planta extends Produto {

    private String ambienteIdeal;
    private int regasPorSemana;


   protected Planta(String nome, double preco, int quantidadeEmEstoque, String ambienteIdeal, int regasPorSemana){
       super(nome, preco, quantidadeEmEstoque);
       this.ambienteIdeal = ambienteIdeal;
       this.regasPorSemana = regasPorSemana;
   }

    public String getAmbienteIdeal(){
        return ambienteIdeal;
    }

    public int getRegasPorSemana(){
        return  regasPorSemana;
    }

    @Override
    public String getCategoria() {
        return "Planta";
    }

    public abstract String getTipoPlanta();
}
