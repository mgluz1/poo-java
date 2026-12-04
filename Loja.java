import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Loja {
    public static void main(String[] args) {
        List<Produto> catalogo = List.of(
                new ProdutoFisico("Livro impresso", 4000),
                new ProdutoDigital("E-book", 3000)
        );
        Carrinho carrinho = new Carrinho();

        try (Scanner entrada = new Scanner(System.in, StandardCharsets.UTF_8)) {
            while (true) {
                mostrarMenu();
                if (!entrada.hasNextLine()) {
                    return;
                }

                try {
                    switch (Integer.parseInt(entrada.nextLine().trim())) {
                        case 1 -> mostrarCatalogo(catalogo);
                        case 2 -> {
                            mostrarCatalogo(catalogo);
                            System.out.print("Código do produto: ");
                            if (!entrada.hasNextLine()) {
                                return;
                            }
                            int codigo = Integer.parseInt(entrada.nextLine().trim());
                            Produto produto = buscarProduto(catalogo, codigo);
                            carrinho.adicionar(produto);
                            System.out.println("Adicionado: " + produto.getNome());
                        }
                        case 3 -> carrinho.mostrar();
                        case 4 -> {
                            int total = carrinho.finalizar();
                            System.out.println("Pedido finalizado! Total: " + moeda(total));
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

    private static Produto buscarProduto(List<Produto> catalogo, int codigo)
            throws CompraException {
        if (codigo < 1 || codigo > catalogo.size()) {
            throw new CompraException("Produto não encontrado.");
        }
        return catalogo.get(codigo - 1);
    }

    static String moeda(int centavos) {
        return String.format("R$ %d,%02d", centavos / 100, centavos % 100);
    }
}

abstract class Produto {
    private final String nome;
    private final int precoBase;

    Produto(String nome, int precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public String getNome() {
        return nome;
    }

    public int getPrecoBase() {
        return precoBase;
    }

    public abstract int calcularPrecoFinal();
}

class ProdutoFisico extends Produto {
    private static final int FRETE = 1000;

    ProdutoFisico(String nome, int precoBase) {
        super(nome, precoBase);
    }

    @Override
    public int calcularPrecoFinal() {
        return getPrecoBase() + FRETE;
    }
}

interface Descontavel {
    int calcularDesconto();
}

class ProdutoDigital extends Produto implements Descontavel {
    private static final int DESCONTO = 500;

    ProdutoDigital(String nome, int precoBase) {
        super(nome, precoBase);
    }

    @Override
    public int calcularPrecoFinal() {
        return getPrecoBase() - calcularDesconto();
    }

    @Override
    public int calcularDesconto() {
        return DESCONTO;
    }
}

class Carrinho {
    private final List<Produto> produtos = new ArrayList<>();

    public void adicionar(Produto produto) {
        produtos.add(produto);
    }

    public void mostrar() {
        if (produtos.isEmpty()) {
            System.out.println("O carrinho está vazio.");
            return;
        }

        for (Produto produto : produtos) {
            System.out.println(produto.getNome() + " — " + Loja.moeda(produto.calcularPrecoFinal()));
        }
        System.out.println("Total: " + Loja.moeda(calcularTotal()));
    }

    private int calcularTotal() {
        int total = 0;
        for (Produto produto : produtos) {
            total += produto.calcularPrecoFinal();
        }
        return total;
    }

    public int finalizar() throws CompraException {
        if (produtos.isEmpty()) {
            throw new CompraException("Adicione um produto antes de finalizar.");
        }

        int total = calcularTotal();
        produtos.clear();
        return total;
    }
}

class CompraException extends Exception {
    CompraException(String mensagem) {
        super(mensagem);
    }
}
