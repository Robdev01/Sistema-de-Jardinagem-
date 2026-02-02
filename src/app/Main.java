package app;

import models.Planta.PlantaMedicinal;
import models.Planta.PlantaOrnamental;
import models.Ferramenta.Ferramenta;
import models.Vaso.Vaso;
import models.Produto.Produto;
import service.CatalogoProdutosService;
import service.EstoqueService;
import util.Mensagens;

import java.util.Scanner;

public class Main {

    private static final CatalogoProdutosService catalogoService =
            new CatalogoProdutosService();

    private static final EstoqueService estoqueService =
            new EstoqueService();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            Mensagens.menuPrincipal();
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> cadastrarProduto(sc);
                case 2 -> listarProdutos();
                case 3 -> buscarProduto(sc);
                case 4 -> adicionarEstoque(sc);
                case 5 -> removerEstoque(sc);
                case 0 -> Mensagens.encerrando();
                default -> Mensagens.dadosInvalidos();
            }

        } while (opcao != 0);

        sc.close();
    }

    // ================= AÇÕES =================

    private static void cadastrarProduto(Scanner sc) {

        Mensagens.menuTipoProduto();
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Preço: ");
        double preco = sc.nextDouble();

        System.out.print("Quantidade em estoque: ");
        int estoque = sc.nextInt();
        sc.nextLine();

        Produto produto = null;

        switch (tipo) {
            case 1 -> {
                System.out.print("Ambiente ideal: ");
                String ambiente = sc.nextLine();

                System.out.print("Regas por semana: ");
                int regas = sc.nextInt();
                sc.nextLine();

                produto = new PlantaOrnamental(nome, preco, estoque, ambiente, regas);
            }
            case 2 -> {
                System.out.print("Ambiente ideal: ");
                String ambiente = sc.nextLine();

                System.out.print("Regas por semana: ");
                int regas = sc.nextInt();
                sc.nextLine();

                produto = new PlantaMedicinal(nome, preco, estoque, ambiente, regas);
            }
            case 3 -> {
                System.out.print("Material: ");
                String material = sc.nextLine();

                System.out.print("Finalidade: ");
                String finalidade = sc.nextLine();

                produto = new Ferramenta(nome, preco, estoque, material, finalidade);
            }
            case 4 -> {
                System.out.print("Material: ");
                String material = sc.nextLine();

                System.out.print("Tamanho: ");
                String tamanho = sc.nextLine();

                produto = new Vaso(nome, preco, estoque, material, tamanho);
            }
            default -> {
                Mensagens.dadosInvalidos();
                return;
            }
        }

        catalogoService.adicionar(produto);
        Mensagens.produtoCadastrado();
    }

    private static void listarProdutos() {

        if (catalogoService.listarTodos().isEmpty()) {
            Mensagens.nenhumProduto();
            return;
        }

        System.out.println("\n📋 PRODUTOS CADASTRADOS:");
        catalogoService.listarTodos().forEach(produto ->
                System.out.println(
                        "- " + produto.getNome() +
                                " | Estoque: " + produto.getQuantidadeEmEstoque()
                )
        );
    }

    private static void buscarProduto(Scanner sc) {

        System.out.print("Nome do produto: ");
        String nome = sc.nextLine();

        Produto produto = catalogoService.buscarPorNome(nome);

        if (produto == null) {
            Mensagens.produtoNaoEncontrado();
            return;
        }

        System.out.println("\n🔎 PRODUTO ENCONTRADO:");
        System.out.println("Nome: " + produto.getNome());
        System.out.println("Preço: R$ " + produto.getPreco());
        System.out.println("Estoque: " + produto.getQuantidadeEmEstoque());
    }

    private static void adicionarEstoque(Scanner sc) {

        System.out.print("Nome do produto: ");
        String nome = sc.nextLine();

        Produto produto = catalogoService.buscarPorNome(nome);

        if (produto == null) {
            Mensagens.produtoNaoEncontrado();
            return;
        }

        System.out.print("Quantidade a adicionar: ");
        int quantidade = sc.nextInt();
        sc.nextLine();

        estoqueService.adicionarEstoque(produto, quantidade);
        Mensagens.estoqueAtualizado();
    }

    private static void removerEstoque(Scanner sc) {

        System.out.print("Nome do produto: ");
        String nome = sc.nextLine();

        Produto produto = catalogoService.buscarPorNome(nome);

        if (produto == null) {
            Mensagens.produtoNaoEncontrado();
            return;
        }

        System.out.print("Quantidade a remover: ");
        int quantidade = sc.nextInt();
        sc.nextLine();

        estoqueService.removerEstoque(produto, quantidade);
    }
}
