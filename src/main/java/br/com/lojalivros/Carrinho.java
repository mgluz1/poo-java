package br.com.lojalivros;

import java.util.ArrayList;
import java.util.List;

class Carrinho {
    private final List<Produto> produtos = new ArrayList<>();

    public void adicionar(Produto produto) {
        produtos.add(produto);
    }

    public List<Produto> listarProdutos() {
        return List.copyOf(produtos);
    }

    public int calcularTotal() {
        int total = 0;
        for (Produto produto : produtos) {
            // Cada tipo aplica sua própria regra de preço.
            total += produto.calcularPrecoFinal();
        }
        return total;
    }

    public Pedido finalizar() throws CompraException {
        if (produtos.isEmpty()) {
            throw new CompraException("Adicione um produto antes de finalizar.");
        }

        List<ItemPedido> itens = new ArrayList<>();
        for (Produto produto : produtos) {
            itens.add(new ItemPedido(produto.getNome(), produto.calcularPrecoFinal()));
        }
        Pedido pedido = new Pedido(itens);
        produtos.clear();
        return pedido;
    }
}
