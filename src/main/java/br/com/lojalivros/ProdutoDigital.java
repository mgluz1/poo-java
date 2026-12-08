package br.com.lojalivros;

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
