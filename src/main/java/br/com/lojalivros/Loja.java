package br.com.lojalivros;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class Loja {
    public static void main(String[] args) {
        LojaService loja = new LojaService();

        try (Scanner entrada = new Scanner(System.in, StandardCharsets.UTF_8)) {
            while (true) {
                mostrarMenu();
                if (!entrada.hasNextLine()) {
                    return;
                }

                try {
                    switch (Integer.parseInt(entrada.nextLine().trim())) {
                        case 1 -> mostrarCatalogo(loja.listarCatalogo());
                        case 2 -> {
                            mostrarCatalogo(loja.listarCatalogo());
                            System.out.print("Código do produto: ");
                            if (!entrada.hasNextLine()) {
                                return;
                            }
                            int codigo = Integer.parseInt(entrada.nextLine().trim());
                            Produto produto = loja.adicionarAoCarrinho(codigo);
                            System.out.println("Adicionado: " + produto.getNome());
                        }
                        case 3 -> mostrarCarrinho(loja);
                        case 4 -> {
                            Pedido pedido = loja.finalizarPedido();
                            System.out.println("Pedido finalizado! Total: " + moeda(pedido.calcularTotal()));
                        }
                        case 0 -> {
                            System.out.println("Até logo!");
                            return;
                        }
                        default -> System.out.println("Opção inválida.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Digite um número inteiro.");
                } catch (CompraException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Loja de Livros ===");
        System.out.println("1. Ver catálogo");
        System.out.println("2. Adicionar produto");
        System.out.println("3. Ver carrinho");
        System.out.println("4. Finalizar pedido");
        System.out.println("0. Sair");
        System.out.print("Opção: ");
    }

    private static void mostrarCatalogo(List<Produto> catalogo) {
        for (int i = 0; i < catalogo.size(); i++) {
            Produto produto = catalogo.get(i);
            System.out.printf("%d. %s | Base: %s | Final: %s%n",
                    i + 1, produto.getNome(), moeda(produto.getPrecoBase()),
                    moeda(produto.calcularPrecoFinal()));
        }
    }

    private static void mostrarCarrinho(LojaService loja) {
        List<Produto> produtos = loja.listarProdutosCarrinho();
        if (produtos.isEmpty()) {
            System.out.println("O carrinho está vazio.");
            return;
        }

        for (Produto produto : produtos) {
            System.out.println(produto.getNome() + " — " + moeda(produto.calcularPrecoFinal()));
        }
        System.out.println("Total: " + moeda(loja.calcularTotalCarrinho()));
    }

    private static String moeda(int centavos) {
        return String.format("R$ %d,%02d", centavos / 100, centavos % 100);
    }
}
