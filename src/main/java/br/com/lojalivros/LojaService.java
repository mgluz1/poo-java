package br.com.lojalivros;

import java.util.List;

class LojaService {
    private final List<Produto> catalogo = List.of(
            new ProdutoFisico("Livro impresso", 4000),
            new ProdutoDigital("E-book", 3000)
    );
    private final Carrinho carrinho = new Carrinho();

    public List<Produto> listarCatalogo() {
        return catalogo;
    }

    public Produto adicionarAoCarrinho(int codigo) throws CompraException {
        if (codigo < 1 || codigo > catalogo.size()) {
            throw new CompraException("Produto não encontrado.");
        }

        Produto produto = catalogo.get(codigo - 1);
        carrinho.adicionar(produto);
        return produto;
    }

    public List<Produto> listarProdutosCarrinho() {
        return carrinho.listarProdutos();
    }

    public int calcularTotalCarrinho() {
        return carrinho.calcularTotal();
    }

    public Pedido finalizarPedido() throws CompraException {
        return carrinho.finalizar();
    }
}
