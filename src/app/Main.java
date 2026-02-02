package app;

import models.Planta.Planta;
import models.Planta.PlantaMedicinal;
import models.Planta.PlantaOrnamental;
import service.CatalogoPlantasService;
import util.Mensagens;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CatalogoPlantasService service = new CatalogoPlantasService();
        int opcao;

        do {
            Mensagens.menu();
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> cadastrarPlanta(sc, service);
                case 2 -> buscarPlanta(sc, service);
                case 3 -> service.listarPlantas();
                case 4 -> System.out.println("Encerrando aplicação...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 4);

        sc.close();
    }

    private static void cadastrarPlanta(Scanner sc, CatalogoPlantasService service) {

        System.out.print("Nome da planta: ");
        String nome = sc.nextLine();

        System.out.print("Ambiente ideal (Sol / Sombra / Meia sombra): ");
        String ambiente = sc.nextLine();

        System.out.print("Regas por semana: ");
        int regas = sc.nextInt();
        sc.nextLine();

        System.out.print("Tipo (1-Ornamental | 2-Medicinal): ");
        int tipo = sc.nextInt();
        sc.nextLine();

        Planta planta = (tipo == 2)
                ? new PlantaMedicinal(nome, ambiente, regas)
                : new PlantaOrnamental(nome, ambiente, regas);

        service.adicionarPlanta(planta);
    }

    private static void buscarPlanta(Scanner sc, CatalogoPlantasService service) {

        System.out.print("Nome da planta: ");
        String nome = sc.nextLine();

        Planta planta = service.buscarPorNome(nome);

        if (planta == null) {
            System.out.println("❌ Planta não encontrada.");
        } else {
            planta.exibirInformacoes();
        }
    }
}
