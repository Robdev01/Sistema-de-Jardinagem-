package util;

public class Mensagens {

    // ================= MENU PRINCIPAL =================

    public static void menuPrincipal() {
        System.out.println("\n🏡 CASA DE JARDINAGEM");
        System.out.println("1 - Cadastrar produto");
        System.out.println("2 - Listar produtos");
        System.out.println("3 - Buscar produto");
        System.out.println("4 - Adicionar estoque");
        System.out.println("5 - Remover estoque");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }

    // ================= MENU TIPO PRODUTO =================

    public static void menuTipoProduto() {
        System.out.println("\nTipo de produto:");
        System.out.println("1 - Planta Ornamental");
        System.out.println("2 - Planta Medicinal");
        System.out.println("3 - Ferramenta");
        System.out.println("4 - Vaso");
        System.out.print("Escolha: ");
    }

    // ================= MENSAGENS PADRÃO =================

    public static void produtoCadastrado() {
        System.out.println("✅ Produto cadastrado com sucesso.");
    }

    public static void produtoNaoEncontrado() {
        System.out.println("❌ Produto não encontrado.");
    }

    public static void dadosInvalidos() {
        System.out.println("❌ Dados inválidos.");
    }

    public static void estoqueAtualizado() {
        System.out.println("📦 Estoque atualizado com sucesso.");
    }

    public static void estoqueInsuficiente() {
        System.out.println("❌ Estoque insuficiente.");
    }

    public static void nenhumProduto() {
        System.out.println("Nenhum produto cadastrado.");
    }

    public static void encerrando() {
        System.out.println("Encerrando sistema...");
    }
}
