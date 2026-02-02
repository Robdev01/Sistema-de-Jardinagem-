package models;

public abstract class Planta {

    private String nome;
    private  String ambiente;
    private int regasPorSemana;


    protected Planta(String nome, String ambiente, int regasPorSemana) {
        this.nome = nome;
        this.ambiente = ambiente;
        this.regasPorSemana = regasPorSemana;
    }

    public String getNome(){
        return nome;
    }

    public String getAmbiente(){
        return ambiente;
    }

    public int getRegasPorSemana(){
        return  regasPorSemana;
    }

    public abstract String getTipo();

    public void exibirInformacoes(){
        System.out.println("Planta: " + nome);
        System.out.println("Tipo: " + getTipo());
        System.out.println("Ambiente idela: " + ambiente);
        System.out.println("Regas por semana: " + regasPorSemana);
    }
}
