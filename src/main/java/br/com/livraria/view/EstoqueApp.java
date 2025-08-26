package br.com.livraria.view;

import br.com.livraria.controller.ProdutoController;
import br.com.livraria.model.Produto;
import br.com.livraria.util.FileUtils;

import java.util.Scanner;

public class EstoqueApp {
    private static final String ARQUIVO = "produtos.csv";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProdutoController controller = new ProdutoController(100);

        // carregar produtos
        FileUtils.carregarProdutos(ARQUIVO, controller.getProdutos());

        int opcao;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Listar produtos");
            System.out.println("2. Buscar por ID");
            System.out.println("3. Cadastrar novo");
            System.out.println("4. Atualizar quantidade");
            System.out.println("5. Relatório de baixo estoque");
            System.out.println("6. Salvar e sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> controller.listarProdutos();
                case 2 -> {
                    System.out.print("ID: ");
                    int idBusca = sc.nextInt();
                    Produto p = controller.buscarPorId(idBusca);
                    System.out.println(p != null ? p : "Produto não encontrado");
                }
                case 3 -> {
                    System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Nome: "); String nome = sc.nextLine();
                    System.out.print("Preço: "); double preco = sc.nextDouble();
                    System.out.print("Quantidade: "); int qtd = sc.nextInt();
                    System.out.print("Estoque mínimo: "); int min = sc.nextInt();
                    Produto novo = new Produto(id, nome, preco, qtd, min);
                    controller.adicionarProduto(novo);
                }
                case 4 -> {
                    System.out.print("ID: "); int id = sc.nextInt();
                    System.out.print("Entrada (+) ou saída (-): "); int delta = sc.nextInt();
                    controller.atualizarQuantidade(id, delta);
                }
                case 5 -> controller.relatorioBaixoEstoque();
                case 6 -> FileUtils.salvarProdutos(ARQUIVO, controller.getProdutos());
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 6);

        System.out.println("Sistema finalizado!");
    }
}
